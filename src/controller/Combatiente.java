package controller;

import model.Movimiento;
import model.Pokemon;

public interface Combatiente {

    void calcularDanio(Combatiente rival);
    boolean estaDebilitado();
    void atacar(Movimiento mov, Pokemon objetivo);
}
