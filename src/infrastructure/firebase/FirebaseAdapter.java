package infrastructure.firebase;

import domain.model.Jugador;
import application.service.tipoPokemon;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import domain.model.*;
import domain.ports.IGameStateRepository;

import java.io.InputStream;
import java.util.*;
import java.util.concurrent.ExecutionException;

public class FirebaseAdapter implements IGameStateRepository {

    private static final String PROJECT_ID  = "pokemongame-b320d";
    private static final String CREDENCIALES = "/res/json/serviceAccount.json";
    private static final String COLECCION   = "jugadores";

    private final Firestore db;

    public FirebaseAdapter() {
        this.db = inicializar();
    }

    private Firestore inicializar() {
        try {
            // Solo inicializa una vez aunque se llame varias veces
            if (FirebaseApp.getApps().isEmpty()) {
                InputStream serviceAccount = getClass().getResourceAsStream(CREDENCIALES);
                if (serviceAccount == null) {
                    throw new RuntimeException("No se encontró serviceAccount.json en: " + CREDENCIALES);
                }

                FirebaseOptions options = FirebaseOptions.builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                        .setProjectId(PROJECT_ID)
                        .build();

                FirebaseApp.initializeApp(options);
            }
            return FirestoreClient.getFirestore();

        } catch (Exception e) {
            throw new RuntimeException("Error inicializando Firebase: " + e.getMessage(), e);
        }
    }

    // ── IGameStateRepository ──────────────────────────────────────────────────

    @Override
    public void guardarPartida(Jugador jugador) {
        try {
            Map<String, Object> data = serializarJugador(jugador);
            db.collection(COLECCION)
                    .document(String.valueOf(jugador.getId()))
                    .set(data)
                    .get(); // .get() bloquea hasta que Firebase confirma

            System.out.println("Partida guardada para: " + jugador.getNombre());

        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Error guardando partida: " + e.getMessage());
        }
    }

    @Override
    public Jugador cargarPartida(String jugadorId) {
        try {
            DocumentSnapshot doc = db.collection(COLECCION)
                    .document(jugadorId)
                    .get()
                    .get();

            if (!doc.exists()) {
                System.out.println("No existe partida para id: " + jugadorId);
                return null;
            }

            return deserializarJugador(doc);

        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Error cargando partida: " + e.getMessage());
            return null;
        }
    }

    @Override
    public boolean existePartida(String jugadorId) {
        try {
            DocumentSnapshot doc = db.collection(COLECCION)
                    .document(jugadorId)
                    .get()
                    .get();
            return doc.exists();

        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Error verificando partida: " + e.getMessage());
            return false;
        }
    }

    @Override
    public void eliminarPartida(String jugadorId) {
        try {
            db.collection(COLECCION)
                    .document(jugadorId)
                    .delete()
                    .get();

            System.out.println("Partida eliminada para id: " + jugadorId);

        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Error eliminando partida: " + e.getMessage());
        }
    }

    // ── Serialización Jugador → Map (para Firestore) ──────────────────────────

    private Map<String, Object> serializarJugador(Jugador jugador) {
        Map<String, Object> data = new HashMap<>();
        data.put("id",          jugador.getId());
        data.put("nombre",      jugador.getNombre());

        // Equipo de Pokemon
        List<Map<String, Object>> equipoData = new ArrayList<>();
        for (Pokemon p : jugador.getEquipo()) {
            equipoData.add(serializarPokemon(p));
        }
        data.put("equipo", equipoData);

        // Mochila
        data.put("mochila", serializarMochila(jugador.getMochila()));

        return data;
    }

    private Map<String, Object> serializarPokemon(Pokemon p) {
        Map<String, Object> data = new HashMap<>();
        data.put("id",              p.getId());
        data.put("nombre",          p.getNombre());
        data.put("nivel",           p.getNivel());
        data.put("experiencia",     p.getExperienciaActual());
        data.put("tipo",            p.getTipo().name());
        data.put("estado",          p.getEstado());
        data.put("precision",       p.getPrecision());
        data.put("hpMax",           p.getEstadisticas().getHpMax());
        data.put("ataque",          p.getEstadisticas().getAtaque());
        data.put("defensa",         p.getEstadisticas().getDefensa());
        data.put("ataqueEspecial",  p.getEstadisticas().getAtaqueEspecial());
        data.put("defensaEspecial", p.getEstadisticas().getDefensaEspecial());
        data.put("velocidad",       p.getEstadisticas().getVelocidad());

        // Movimientos
        List<Map<String, Object>> movs = new ArrayList<>();
        for (Movimiento mov : p.getMovimientos()) {
            movs.add(serializarMovimiento(mov));
        }
        data.put("movimientos", movs);

        return data;
    }

    private Map<String, Object> serializarMovimiento(Movimiento mov) {
        Map<String, Object> data = new HashMap<>();
        data.put("nombre",    mov.getNombre());
        data.put("tipo",      mov.getTipo().name());
        data.put("poder",     mov.getPoder());
        data.put("precision", mov.getPrecision());
        data.put("pp",        mov.getPp());
        data.put("ppMax",     mov.getPpMax());
        data.put("categoria", mov.getCategoria());
        return data;
    }

    private Map<String, Object> serializarMochila(Mochila mochila) {
        Map<String, Object> data = new HashMap<>();
        for (Map.Entry<Items, Integer> entry : mochila.getInventario().entrySet()) {
            // Usamos el nombre del item como clave
            data.put(entry.getKey().getNombre(), entry.getValue());
        }
        return data;
    }

    // ── Deserialización Map (Firestore) → Jugador ─────────────────────────────

    @SuppressWarnings("unchecked")
    private Jugador deserializarJugador(DocumentSnapshot doc) {
        int    id     = Objects.requireNonNull(doc.getLong("id")).intValue();
        String nombre = doc.getString("nombre");

        // Equipo
        List<Map<String, Object>> equipoData =
                (List<Map<String, Object>>) doc.get("equipo");

        ArrayList<Pokemon> equipo = new ArrayList<>();
        if (equipoData != null) {
            for (Map<String, Object> pData : equipoData) {
                equipo.add(deserializarPokemon(pData));
            }
        }

        Jugador jugador = new Jugador(id, 1, nombre, 0.0, 0, equipo);

        // Mochila — solo restauramos cantidades, los items se reconstruyen por nombre
        Map<String, Object> mochilaData = (Map<String, Object>) doc.get("mochila");
        if (mochilaData != null) {
            deserializarMochila(mochilaData, jugador.getMochila());
        }

        return jugador;
    }

    @SuppressWarnings("unchecked")
    private Pokemon deserializarPokemon(Map<String, Object> data) {
        int    id         = ((Long) data.get("id")).intValue();
        String nombre     = (String) data.get("nombre");
        int    nivel      = ((Long) data.get("nivel")).intValue();
        double exp        = (Double) data.get("experiencia");
        int    hpMax      = ((Long) data.get("hpMax")).intValue();
        int    atk        = ((Long) data.get("ataque")).intValue();
        int    def        = ((Long) data.get("defensa")).intValue();
        int    spa        = ((Long) data.get("ataqueEspecial")).intValue();
        int    spd        = ((Long) data.get("defensaEspecial")).intValue();
        int    spe        = ((Long) data.get("velocidad")).intValue();
        int    precision  = ((Long) data.get("precision")).intValue();
        String estadoStr  = (String) data.get("estado");
        tipoPokemon tipo  = tipoPokemon.valueOf((String) data.get("tipo"));

        Stats stats = new Stats(hpMax, atk, def, spa, spd, spe);

        Pokemon pokemon = new Pokemon(
                id, nombre, nivel, exp, hpMax,
                tipo, estadoStr, stats, Estado.NORMAL, precision
        );

        // Movimientos
        List<Map<String, Object>> movsData =
                (List<Map<String, Object>>) data.get("movimientos");
        if (movsData != null) {
            for (Map<String, Object> mData : movsData) {
                pokemon.aprenderMovimiento(deserializarMovimiento(mData));
            }
        }

        return pokemon;
    }

    private Movimiento deserializarMovimiento(Map<String, Object> data) {
        String      nombre    = (String) data.get("nombre");
        tipoPokemon tipo      = tipoPokemon.valueOf((String) data.get("tipo"));
        int         poder     = ((Long) data.get("poder")).intValue();
        int         precision = ((Long) data.get("precision")).intValue();
        int         ppMax     = ((Long) data.get("ppMax")).intValue();
        String      categoria = (String) data.get("categoria");

        return new Movimiento(nombre, tipo, poder, precision, ppMax, categoria);
    }

    private void deserializarMochila(Map<String, Object> data, Mochila mochila) {
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            int cantidad = ((Long) entry.getValue()).intValue();
            Items item   = crearItemPorNombre(entry.getKey());
            if (item != null) {
                mochila.agregarItem(item, cantidad);
            }
        }
    }

    // Reconstruye el item concreto a partir de su nombre guardado en Firebase
    private Items crearItemPorNombre(String nombre) {
        switch (nombre.toLowerCase()) {
            case "poción":
            case "pocion": return new Pocion(20);
            case "antídoto":
            case "antidoto": return new Antidoto();
            case "baya zitrus":
            case "bayazitrus": return new BayaZitrus();
            case "ataque x":
            case "ataquex": return new Ataquex();
            default:
                System.out.println("Item desconocido al cargar: " + nombre);
                return null;
        }
    }
}