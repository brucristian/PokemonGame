package application.service;

import domain.model.Movimiento;
import domain.model.Pokemon;

public interface Combatiente {

    void calcularDanio(Combatiente rival);
    boolean estaDebilitado();
    void atacar(Movimiento mov, Pokemon objetivo);
}
