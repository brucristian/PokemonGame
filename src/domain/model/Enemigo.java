package domain.model;



import java.util.ArrayList;

public class Enemigo extends Entidad {
    private int danoBase;
    private double rangoAlerta;
    private String tipoIA;
    private ArrayList<Pokemon> equipo;

    public Enemigo(int id, String nombre, int danoBase, double rangoAlerta, String tipoIA, ArrayList<Pokemon> equipo) {
        super(id, nombre);
        this.danoBase = danoBase;
        this.rangoAlerta = rangoAlerta;
        this.tipoIA = tipoIA;
        this.equipo = equipo;
    }

    public int getDanoBase() {
        return this.danoBase;
    }

    public void setDanoBase(int danoBase) {
        this.danoBase = danoBase;
    }

    public double getRangoAlerta() {
        return this.rangoAlerta;
    }

    public void setRangoAlerta(double rangoAlerta) {
        this.rangoAlerta = rangoAlerta;
    }

    public String getTipoIA() {
        return this.tipoIA;
    }

    public void setTipoIA(String tipoIA) {
        this.tipoIA = tipoIA;
    }

    public boolean detectarJugador(Jugador p) {
        return false;
    }

    public void atacar(Jugador p) {
    }

    public void actualizar() {
    }

    public void renderizar() {
    }

    public Movimiento decidirAtaque(Pokemon objetivo) {
        return null;
    }

    public ArrayList<Pokemon> getEquipo() {
        return this.equipo;
    }

    public static Enemigo generarPokemonSalvaje() {
        ListaPokemon lista = new ListaPokemon();


        int indiceAleatorio = (int)(Math.random() * lista.getCantidad());
        Pokemon base = lista.getPokemon(indiceAleatorio);

        ArrayList<Movimiento> movs = new ArrayList<>();
        for (Movimiento m : base.getMovimientos()) {
            movs.add(m.clonar());
        }

        Stats stats = new Stats(
                base.getEstadisticas().getHpMax(),
                base.getEstadisticas().getAtaque(),
                base.getEstadisticas().getDefensa(),
                base.getEstadisticas().getAtaqueEspecial(),
                base.getEstadisticas().getDefensaEspecial(),
                base.getEstadisticas().getVelocidad()
        );

        Pokemon salvaje = new Pokemon(
                base.getId(),
                base.getNombre(),
                base.getNivel(),
                0.0,
                stats.getHpMax(),
                base.getTipo(),
                Estado.NORMAL.getNombre(),
                stats,
                Estado.NORMAL,
                100
        );

        for (Movimiento m : movs) {
            salvaje.aprenderMovimiento(m);
        }

        ArrayList<Pokemon> equipo = new ArrayList<>();
        equipo.add(salvaje);

        return new Enemigo(0, "Salvaje", 10, 0.0, "SALVAJE", equipo);
    }
}
