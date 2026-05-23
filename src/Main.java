import application.service.TablaEfectividad;
import domain.model.*;
import domain.ports.IGameStateRepository;
import domain.ports.IPokemonRepository;
import infrastructure.firebase.FirebaseAdapter;
import infrastructure.pokeapi.PokeApiAdapter;
import ui.swing.VentanaExplorarMapa;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        IPokemonRepository repo = new PokeApiAdapter();

        Pokemon pikachu  = repo.findById(25);
        Pokemon squirtle = repo.findById(7);

        ArrayList<Pokemon> equipoAsh = new ArrayList<>();
        equipoAsh.add(pikachu);
        Jugador ash = new Jugador(1, 1, "Ash", 0, 1000, equipoAsh);

        Pocion pocion = new Pocion(20);
        ash.getMochila().agregarItem(pocion, 5);
        ash.getMochila().agregarItem(new Antidoto(), 2);
        ash.getMochila().agregarItem(new BayaZitrus(), 1);
        ash.getMochila().agregarItem(new Ataquex(), 3);

        ArrayList<Pokemon> equipoGary = new ArrayList<>();
        equipoGary.add(squirtle);
        Enemigo gary = new Enemigo(2, "Gary", 10, 30.5, "¡No tienes oportunidad!", equipoGary);

        VentanaExplorarMapa ventanaMapa = new VentanaExplorarMapa(ash, gary, TablaEfectividad.getMatriz());
        ventanaMapa.setVisible(true);

        IGameStateRepository firebase = new FirebaseAdapter();


        firebase.guardarPartida(ash);
        System.out.println("Partida guardada!");


        if (firebase.existePartida("1")) {
            System.out.println("Partida encontrada en Firebase!");
        }

    }
}
