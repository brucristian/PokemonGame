package domain.ports;

import domain.model.Jugador;

public interface IGameStateRepository {
    void guardarPartida(Jugador jugador);
    Jugador cargarPartida(String jugadorId);
    boolean existePartida(String jugadorId);
    void eliminarPartida(String jugadorId);
}
