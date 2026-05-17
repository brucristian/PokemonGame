import Entities.Enemigo;
import Entities.Jugador;
import controller.Batalla;
import controller.TablaEfectividad;
import model.*;
import controller.tipoPokemon;
import view.VentanaBatalla;
import view.VentanaExplorarMapa;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {



        Stats statsPika = new Stats(100, 55, 40, 50, 50, 90);
        Pokemon pikachu = new Pokemon(25, "Pikachu", 5, 0.0, 100, tipoPokemon.ELECTRICO, "Saludable", statsPika, Estado.QUEMADO, 100);
        pikachu.getMovimientos().add(MovimientosPredefinidos.IMPACTRUENO);

        Stats statsSquirtle = new Stats(100, 48, 65, 50, 64, 43);
        Pokemon squirtle = new Pokemon(7, "Squirtle", 5, 0.0, 100, tipoPokemon.AGUA, "Saludable", statsSquirtle, Estado.PARALIZADO, 100);
        squirtle.getMovimientos().add(MovimientosPredefinidos.HIDROBOMBA);

        ArrayList<Pokemon> equipoAsh = new ArrayList<>();
        ListaPokemon listaGlobal = new ListaPokemon();
        for (int i = 0; i < 6 && i < listaGlobal.getCantidad(); i++) {
            equipoAsh.add(listaGlobal.getPokemon(i));
        }
        Jugador ash = new Jugador(1, 1, "Ash", 0, 1000, equipoAsh);

        Pocion pocion = new Pocion(20); 
        ash.getMochila().agregarItem(pocion, 5); 

        Antidoto anti = new Antidoto();

        BayaZitrus baya = new BayaZitrus();

        Ataquex ata = new Ataquex();

        ash.getMochila().agregarItem(anti, 2);
        ash.getMochila().agregarItem(baya, 1);
        ash.getMochila().agregarItem(ata, 3);

        ArrayList<Pokemon> equipoGary = new ArrayList<>();
        equipoGary.add(squirtle);
        Enemigo gary = new Enemigo(2, "Gary", 10, 30.5, "¡No tienes oportunidad!", equipoGary);

        VentanaExplorarMapa ventanaMapa = new VentanaExplorarMapa(ash, gary, TablaEfectividad.getMatriz());
        ventanaMapa.setVisible(true);

        // VentanaBatalla ventana = new VentanaBatalla();
        // double[][] tabla = TablaEfectividad.getMatriz();
        // new Batalla(ash, gary, 1, tabla, ventana);
        // ventana.setVisible(true);
        // ventana.setLocationRelativeTo(null);
    }
}
