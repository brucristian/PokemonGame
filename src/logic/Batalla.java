package logic;

import Entities.Enemigo;
import Entities.Jugador;
import model.Movimiento;
import model.Pokemon;

import java.util.Scanner;

public class Batalla
{
    private Jugador jugador;
    private Enemigo enemigo;
    private Scanner teclado;
    private int turno;
    private String newAttr;
    private double[][] EFECTIVIDAD;

    public Batalla(Jugador jugador, Enemigo enemigo, int turno, String newAttr, double[][] EFECTIVIDAD) {

        this.jugador = jugador;
        this.enemigo = enemigo;
        this.turno = turno;
        this.newAttr = newAttr;
        this.EFECTIVIDAD = EFECTIVIDAD;
        this.teclado = new Scanner(System.in);
    }


    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public Enemigo getEnemigo() {
        return enemigo;
    }

    public void setEnemigo(Enemigo enemigo) {
        this.enemigo = enemigo;
    }

    public int getTurno() {
        return turno;
    }

    public void setTurno(int turno) {
        this.turno = turno;
    }

    public String getNewAttr() {
        return newAttr;
    }

    public void setNewAttr(String newAttr) {
        this.newAttr = newAttr;
    }

    public double[][] getEFECTIVIDAD() {
        return EFECTIVIDAD;
    }

    public void setEFECTIVIDAD(double[][] EFECTIVIDAD) {
        this.EFECTIVIDAD = EFECTIVIDAD;
    }

    public int calcularDanio(Pokemon atacante, Pokemon defensor, Movimiento mov) {
        return 0;
    }

    public double verificarEfectividad(tipoPokemon atq, tipoPokemon def) {
        return 0;
    }

    public double calcularMultiplicador(tipoPokemon tipoAtaque, tipoPokemon tipoDefensor) {
        return 0;
    }

    public void seleccionarAccion(String opcion) {
        // TODO: Implement logic
    }

    public boolean procesarHuida() {
        return false;
    }

    public void cambiarPokemonActivo(Pokemon nuevo) {
        // TODO: Implement logic
    }

    public Pokemon verificarOrdenTurno() {
        return null;
    }

    public void aplicarEfectoEstado() {
        // TODO: Implement logic
    }

    public void iniciar() {
        System.out.println("¡Comienza la batalla entre " + jugador.getNombre() + " y " + enemigo.getNombre() + "!");

        while (!estaTerminada()) {

            presentarOpciones();

            if (estaTerminada()) break;


            System.out.println("\n--- Turno de " + enemigo.getNombre() + " ---");
            ejecutarTurnoEnemigo();
        }

        System.out.println("=== LA BATALLA HA TERMINADO ===");
    }

    private void ejecutarTurnoEnemigo() {
        Pokemon pokeEnemigo = enemigo.getEquipo().get(0);
        Pokemon miPoke = jugador.getEquipo().get(0);

        // El enemigo siempre usa su primer ataque (por ahora)
        Movimiento mov = pokeEnemigo.getMovimientos().get(0);
        ejecutarTurno(mov, pokeEnemigo, miPoke);
    }

    private void presentarOpciones() {
        System.out.println("\n¿Qué quieres hacer?");
        System.out.println("1. Atacar");
        System.out.println("2. Mochila");

        int opcion = teclado.nextInt();

        if (opcion == 1) {
            menuAtaque();
        } else if (opcion == 2) {

            System.out.println("Abriendo mochila...");


        }
    }

    private void menuAtaque() {

        Pokemon miPokemon = jugador.getEquipo().get(0);
        Pokemon pokemonEnemigo = enemigo.getEquipo().get(0);

        System.out.println("Elige un movimiento:");
        for (int i = 0; i < miPokemon.getMovimientos().size(); i++) {
            System.out.println((i + 1) + ". " + miPokemon.getMovimientos().get(i).getNombre());
        }

        int seleccion = teclado.nextInt() - 1;
        ejecutarTurno(miPokemon.getMovimientos().get(seleccion), miPokemon, pokemonEnemigo);
    }

    private void ejecutarTurno(Movimiento mov, Pokemon atacante, Pokemon objetivo) {
        // 1. Calcular Efectividad
        double mult = TablaEfectividad.obtenerMultiplicador(mov.getTipo(), objetivo.getTipo());

        // 2. Calcular Daño (Fórmula simplificada de tu UML)
        int danio = (int) (mov.getPotencia() * mult);

        // 3. Aplicar Daño
        int vidaRestante = objetivo.getEstadisticas().getHpMax() - danio;
        objetivo.getEstadisticas().setHpMax(Math.max(0, vidaRestante));

        System.out.println(atacante.getNombre() + " usó " + mov.getNombre());
        if (mult > 1) System.out.println("¡Es súper efectivo!");
        if (mult < 1 && mult > 0) System.out.println("No es muy efectivo...");
        if (mult == 0) System.out.println("No afecta a " + objetivo.getNombre());

        System.out.println("Daño causado: " + danio);
    }

    private boolean estaTerminada() {
        // Verifica si algún equipo se quedó sin vida
        return jugador.getEquipo().get(0).getEstadisticas().getHpMax() <= 0 ||
                enemigo.getEquipo().get(0).getEstadisticas().getHpMax() <= 0;
    }
    
}

