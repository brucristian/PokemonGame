package domain.usecases;


import domain.model.Movimiento;
import domain.model.Pokemon;

public interface IBattleUseCase {
    int calcularDanio(Pokemon atacante, Pokemon defensor, Movimiento movimiento);
    boolean aplicarMovimiento(Pokemon atacante, Pokemon defensor, Movimiento movimiento);
    Pokemon determinarGanador(Pokemon a, Pokemon b);
}