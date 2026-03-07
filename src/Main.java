import model.*;
import Entities.*;
import logic.*;
import java.util.ArrayList;

import static logic.TablaEfectividad.obtenerMultiplicador;

public class Main {
    public static void main(String[] args) {
        // 1. CREACIÓN DE MOVIMIENTOS (8 parámetros según tu código)
        // nombre, potencia, precision, ppActual, ppMax, tipo, elemento, probabilidad
        Movimiento impactoTrueno = new Movimiento("Impactrueno", 40, 100.0, 20, 20,
                tipoPokemon.ELECTRICO, tipoPokemon.ELECTRICO, 0.1);

        Movimiento burbuja = new Movimiento("Burbuja", 40, 100.0, 30, 30,
                tipoPokemon.AGUA, tipoPokemon.AGUA, 0.1);

        // 2. CREACIÓN DE POKÉMON CON SUS STATS
        Stats statsPika = new Stats(100, 55, 40, 90, 30, 30);
        Pokemon pikachu = new Pokemon(1, "Pikachu", 5, 3.4, 100, tipoPokemon.ELECTRICO,
                "Normal", statsPika, null, 100);
        pikachu.getMovimientos().add(impactoTrueno);

        Stats statsSquirtle = new Stats(110, 48, 65, 43, 30, 40);
        Pokemon squirtle = new Pokemon(2, "Squirtle", 5, 3.4, 110, tipoPokemon.AGUA,
                "Normal", statsSquirtle, null, 100);
        squirtle.getMovimientos().add(burbuja);

        // 3. ENTRENADORES (Con sus equipos listos para que no den null)
        ArrayList<Pokemon> equipoAsh = new ArrayList<>();
        equipoAsh.add(pikachu);
        Jugador ash = new Jugador(1, 1, "Ash", 0.0, 0, equipoAsh);

        ArrayList<Pokemon> equipoGary = new ArrayList<>();
        equipoGary.add(squirtle);
        Enemigo gary = new Enemigo(2, "Gary", 10, 5.0, "Agresiva", equipoGary);
        double[][] matrizCompleta = TablaEfectividad.getMatriz();
        // 4. INICIAR LA BATALLA
        System.out.println("=== TODO LISTO PARA EL DUELO ===");

        Batalla combate = new Batalla(ash, gary, 1 , "climaOAtributo" , matrizCompleta);
        combate.iniciar();
    }
}