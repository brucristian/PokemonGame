package domain.usecases;

import application.service.TablaEfectividad;
import application.service.tipoPokemon;
import domain.model.Movimiento;
import domain.model.Pokemon;

public class BattleUseCase {

    private final TablaEfectividad tabla;

    public BattleUseCase(TablaEfectividad tabla) {
        this.tabla = tabla;
    }

    public int calcularDanio(Movimiento mov, Pokemon atacante, Pokemon objetivo) {
        int nivel   = atacante.getNivel();
        int ataque  = mov.esFisico()
                ? atacante.getEstadisticas().getAtaque()
                : atacante.getEstadisticas().getAtaqueEspecial();
        int defensa = mov.esFisico()
                ? Math.max(1, objetivo.getEstadisticas().getDefensa())
                : Math.max(1, objetivo.getEstadisticas().getDefensaEspecial());

        double mult = tabla.obtenerMultiplicador(mov.getTipo(), objetivo.getTipo());
        double stab = (mov.getTipo() == atacante.getTipo()) ? 1.5 : 1.0;

        double paso1    = (2.0 * nivel) / 5.0 + 2.0;
        double paso2    = (paso1 * mov.getPotencia() * ((double) ataque / defensa)) / 50.0;
        int    danioBase = (int) ((paso2 + 2.0) * stab);
        return Math.max(1, (int) (danioBase * mult));
    }

    public void aplicarDanio(Movimiento mov, Pokemon atacante, Pokemon objetivo) {
        int danio      = calcularDanio(mov, atacante, objetivo);
        int vidaActual = objetivo.getEstadisticas().getHpActual();
        objetivo.getEstadisticas().setHpActual(Math.max(0, vidaActual - danio));
    }

    public double obtenerMultiplicador(Movimiento mov, Pokemon objetivo) {
        return tabla.obtenerMultiplicador(mov.getTipo(), objetivo.getTipo());
    }

    public boolean batallaTerminada(Pokemon pJ, Pokemon pE) {
        return pJ.getEstadisticas().getHpActual() <= 0
                || pE.getEstadisticas().getHpActual() <= 0;
    }
}