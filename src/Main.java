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

        // 2. CREACIÓN DE POKÉMON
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

        // Añadir objetos a la mochila del jugador
        Pocion pocion = new Pocion(20); // Cura 20 HP
        ash.getMochila().agregarItem(pocion, 5); // Le damos 5 pociones

        Antidoto anti = new Antidoto();

        BayaZitrus baya = new BayaZitrus();

        Ataquex ata = new Ataquex();

        ash.getMochila().agregarItem(anti, 2);
        ash.getMochila().agregarItem(baya, 1);
        ash.getMochila().agregarItem(ata, 3);

        ArrayList<Pokemon> equipoGary = new ArrayList<>();
        equipoGary.add(squirtle);
        Enemigo gary = new Enemigo(2, "Gary", 10, 30.5, "¡No tienes oportunidad!", equipoGary);

        // 4. INICIALIZAR LA VISTA (La ventana y el fondo)
        VentanaBatalla ventana = new VentanaBatalla();

        // 5. MATRIZ DE EFECTIVIDAD
        double[][] tabla = TablaEfectividad.getMatriz();

        // 6. LANZAR EL CONTROLADOR
        new Batalla(ash, gary, 1, tabla, ventana);
        

        // 7. MOSTRAR EL JUEGO
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null); // Centra la ventana en la pantalla
    }
}