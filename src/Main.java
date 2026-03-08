import Entities.Enemigo;
import Entities.Jugador;
import controller.Batalla;
import controller.TablaEfectividad;
import model.*;
import controller.tipoPokemon;
import view.VentanaBatalla;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // 1. CONFIGURACIÓN DE ATAQUES
        Movimiento impactrueno = new Movimiento("Impactrueno", 40, 100.0, 20, 20, tipoPokemon.ELECTRICO, tipoPokemon.AGUA, 0.1);
        Movimiento burbuja = new Movimiento("Burbuja", 40, 100.0, 20, 20, tipoPokemon.AGUA, tipoPokemon.ELECTRICO, 0.1);

        // 2. CREACIÓN DE POKÉMON (Asegúrate de que los stats coincidan con tu constructor)
        Stats statsPika = new Stats(100, 55, 40, 50, 50, 90);
        Pokemon pikachu = new Pokemon(25, "Pikachu", 5, 0.0, 100, tipoPokemon.ELECTRICO, "Saludable", statsPika, Estado.Quemado, 100);
        pikachu.getMovimientos().add(impactrueno);

        Stats statsSquirtle = new Stats(100, 48, 65, 50, 64, 43);
        Pokemon squirtle = new Pokemon(7, "Squirtle", 5, 0.0, 100, tipoPokemon.AGUA, "Saludable", statsSquirtle, Estado.Paralizado, 100);
        squirtle.getMovimientos().add(burbuja);

        // 3. PREPARAR EQUIPOS
        ArrayList<Pokemon> equipoAsh = new ArrayList<>();
        equipoAsh.add(pikachu);
        Jugador ash = new Jugador(1, 1, "Ash", 0, 1000, equipoAsh);

        ArrayList<Pokemon> equipoGary = new ArrayList<>();
        equipoGary.add(squirtle);
        Enemigo gary = new Enemigo(2, "Gary", 10, 30.5, "¡No tienes oportunidad!", equipoGary);

        // 4. INICIALIZAR LA VISTA (La ventana y el fondo)
        VentanaBatalla ventana = new VentanaBatalla();

        // 5. MATRIZ DE EFECTIVIDAD (Puedes usar la tuya o una simple de prueba)
        double[][] tabla = TablaEfectividad.getMatriz();

        // 6. LANZAR EL CONTROLADOR (El que une la lógica con la ventana)
        // Aquí es donde ocurre la magia: Batalla recibe a ash, gary y la ventana
        new Batalla(ash, gary, 1, tabla, ventana);

        // 7. MOSTRAR EL JUEGO
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null); // Centra la ventana en la pantalla
    }
}