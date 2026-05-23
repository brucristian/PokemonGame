package infrastructure.pokeapi;

import application.service.tipoPokemon;
import domain.model.*;
import domain.ports.IPokemonRepository;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class PokeApiAdapter implements IPokemonRepository {

    private static final String BASE_URL = "https://pokeapi.co/api/v2";
    private final HttpClient client;

    public PokeApiAdapter() {
        this.client = HttpClient.newHttpClient();
    }

    // ── IPokemonRepository ────────────────────────────────────────────────────

    @Override
    public Pokemon findById(int id) {
        String json = get(BASE_URL + "/pokemon/" + id);
        if (json == null) return null;
        return mapearPokemon(new JSONObject(json));
    }

    @Override
    public List<Pokemon> findAll() {
        List<Pokemon> lista = new ArrayList<>();
        String json = get(BASE_URL + "/pokemon?limit=20");
        if (json == null) return lista;

        JSONArray resultados = new JSONObject(json).getJSONArray("results");
        for (int i = 0; i < resultados.length(); i++) {
            String url     = resultados.getJSONObject(i).getString("url");
            String detalle = get(url);
            if (detalle != null) {
                lista.add(mapearPokemon(new JSONObject(detalle)));
            }
        }
        return lista;
    }

    @Override
    public List<Pokemon> findByTipo(String tipo) {
        List<Pokemon> lista = new ArrayList<>();

        String tipoApi = mapearTipoAIngles(tipo);
        String json    = get(BASE_URL + "/type/" + tipoApi);
        if (json == null) return lista;

        JSONArray pokemonsDelTipo = new JSONObject(json).getJSONArray("pokemon");

        int limite = Math.min(20, pokemonsDelTipo.length());
        for (int i = 0; i < limite; i++) {
            String url     = pokemonsDelTipo.getJSONObject(i)
                    .getJSONObject("pokemon")
                    .getString("url");
            String detalle = get(url);
            if (detalle != null) {
                lista.add(mapearPokemon(new JSONObject(detalle)));
            }
        }
        return lista;
    }

    // ── Mapeo JSON → tus clases de dominio ───────────────────────────────────

    private Pokemon mapearPokemon(JSONObject json) {
        int    id     = json.getInt("id");
        String nombre = capitalizar(json.getString("name"));
        int    nivel  = 50;

        Stats stats = mapearStats(json.getJSONArray("stats"));

        tipoPokemon tipo = mapearTipo(
                json.getJSONArray("types")
                        .getJSONObject(0)
                        .getJSONObject("type")
                        .getString("name")
        );

        Pokemon pokemon = new Pokemon(
                id,
                nombre,
                nivel,
                0.0,
                stats.getHpMax(),
                tipo,
                "normal",
                stats,
                Estado.NORMAL,
                100
        );

        List<Movimiento> movimientos = mapearMovimientos(json.getJSONArray("moves"));
        for (Movimiento mov : movimientos) {
            pokemon.aprenderMovimiento(mov);
        }

        return pokemon;
    }

    private Stats mapearStats(JSONArray statsJson) {
        int hp = 0, atk = 0, def = 0, spa = 0, spd = 0, spe = 0;

        for (int i = 0; i < statsJson.length(); i++) {
            JSONObject s    = statsJson.getJSONObject(i);
            int        base = s.getInt("base_stat");
            String     name = s.getJSONObject("stat").getString("name");

            switch (name) {
                case "hp":              hp  = base; break;
                case "attack":          atk = base; break;
                case "defense":         def = base; break;
                case "special-attack":  spa = base; break;
                case "special-defense": spd = base; break;
                case "speed":           spe = base; break;
            }
        }
        return new Stats(hp, atk, def, spa, spd, spe);
    }

    private List<Movimiento> mapearMovimientos(JSONArray movesJson) {
        List<Movimiento> movimientos = new ArrayList<>();
        int limite = Math.min(4, movesJson.length());

        for (int i = 0; i < limite; i++) {
            String nombreMov = movesJson.getJSONObject(i)
                    .getJSONObject("move")
                    .getString("name");

            String detalle = get(BASE_URL + "/move/" + nombreMov);
            if (detalle != null) {
                movimientos.add(mapearMovimiento(new JSONObject(detalle)));
            }
        }
        return movimientos;
    }

    private Movimiento mapearMovimiento(JSONObject json) {
        String nombre    = capitalizar(json.getString("name").replace("-", " "));
        int    poder     = json.isNull("power")    ? 0   : json.getInt("power");
        int    precision = json.isNull("accuracy") ? 100 : json.getInt("accuracy");
        int    pp        = json.isNull("pp")       ? 10  : json.getInt("pp");

        tipoPokemon tipo      = mapearTipo(json.getJSONObject("type").getString("name"));
        String      categoria = mapearCategoria(json.getJSONObject("damage_class").getString("name"));

        return new Movimiento(nombre, tipo, poder, precision, pp, categoria);
    }

    // ── Mapeo tipos PokeAPI (inglés) → tu enum tipoPokemon (español) ─────────

    private tipoPokemon mapearTipo(String tipoApi) {
        switch (tipoApi.toLowerCase()) {
            case "normal":   return tipoPokemon.NORMAL;
            case "fire":     return tipoPokemon.FUEGO;
            case "water":    return tipoPokemon.AGUA;
            case "grass":    return tipoPokemon.PLANTA;
            case "electric": return tipoPokemon.ELECTRICO;
            case "psychic":  return tipoPokemon.PSIQUICO;
            case "fighting": return tipoPokemon.LUCHA;
            case "poison":   return tipoPokemon.VENENO;
            case "ground":   return tipoPokemon.TIERRA;
            case "flying":   return tipoPokemon.VOLADOR;
            case "ice":      return tipoPokemon.HIELO;
            case "bug":      return tipoPokemon.BICHO;
            case "rock":     return tipoPokemon.ROCA;
            case "ghost":    return tipoPokemon.FANTASMA;
            case "dragon":   return tipoPokemon.DRAGON;
            case "dark":     return tipoPokemon.SINIESTRO;
            case "steel":    return tipoPokemon.ACERO;
            case "fairy":    return tipoPokemon.HADA;
            default:         return tipoPokemon.NORMAL;
        }
    }

    private String mapearTipoAIngles(String tipoEspanol) {
        switch (tipoEspanol.toUpperCase()) {
            case "FUEGO":     return "fire";
            case "AGUA":      return "water";
            case "PLANTA":    return "grass";
            case "ELECTRICO": return "electric";
            case "PSIQUICO":  return "psychic";
            case "LUCHA":     return "fighting";
            case "VENENO":    return "poison";
            case "TIERRA":    return "ground";
            case "VOLADOR":   return "flying";
            case "HIELO":     return "ice";
            case "BICHO":     return "bug";
            case "ROCA":      return "rock";
            case "FANTASMA":  return "ghost";
            case "DRAGON":    return "dragon";
            case "SINIESTRO": return "dark";
            case "ACERO":     return "steel";
            case "HADA":      return "fairy";
            default:          return "normal";
        }
    }

    private String mapearCategoria(String categoriaApi) {
        switch (categoriaApi.toLowerCase()) {
            case "physical": return "FISICO";
            case "special":  return "ESPECIAL";
            case "status":   return "ESTADO";
            default:         return "FISICO";
        }
    }

    // ── HTTP GET ──────────────────────────────────────────────────────────────

    private String get(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() == 200) return response.body();

            System.out.println("PokeAPI error " + response.statusCode() + " para: " + url);
            return null;

        } catch (IOException | InterruptedException e) {
            System.out.println("PokeAPI conexion fallida: " + e.getMessage());
            return null;
        }
    }

    // ── Utilidades ────────────────────────────────────────────────────────────

    private String capitalizar(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
    }
}