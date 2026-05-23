package application.service;

import application.service.tipoPokemon;

public class TablaEfectividad {

    // El orden de las filas/columnas sigue estrictamente tu enum:
    // NORMAL, FUEGO, AGUA, PLANTA, ELECTRICO, PSIQUICO, LUCHA, VENENO, TIERRA,
    // VOLADOR, HIELO, BICHO, ROCA, FANTASMA, DRAGON, SINIESTRO, ACERO, HADA
    private static final double[][] MATRIZ = {
            // NOR  FUE  AGU  PLA  ELE  PSI  LUC  VEN  TIE  VOL  HIE  BIC  ROC  FAN  DRA  SIN  ACE  HAD
            { 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 0.5, 0.0, 1.0, 1.0, 0.5, 1.0 }, // NORMAL
            { 1.0, 0.5, 0.5, 2.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 2.0, 2.0, 0.5, 1.0, 0.5, 1.0, 2.0, 1.0 }, // FUEGO
            { 1.0, 2.0, 0.5, 0.5, 1.0, 1.0, 1.0, 1.0, 2.0, 1.0, 1.0, 1.0, 2.0, 1.0, 0.5, 1.0, 1.0, 1.0 }, // AGUA
            { 1.0, 0.5, 2.0, 0.5, 1.0, 1.0, 1.0, 0.5, 2.0, 0.5, 1.0, 0.5, 2.0, 1.0, 0.5, 1.0, 0.5, 1.0 }, // PLANTA
            { 1.0, 1.0, 2.0, 0.5, 0.5, 1.0, 1.0, 1.0, 0.0, 2.0, 1.0, 1.0, 1.0, 1.0, 0.5, 1.0, 1.0, 1.0 }, // ELEC
            { 1.0, 1.0, 1.0, 1.0, 1.0, 0.5, 2.0, 2.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 0.0, 0.5, 1.0 }, // PSIQ
            { 2.0, 1.0, 1.0, 1.0, 1.0, 0.5, 1.0, 0.5, 1.0, 0.5, 2.0, 0.5, 2.0, 0.0, 1.0, 2.0, 2.0, 0.5 }, // LUCHA
            { 1.0, 1.0, 1.0, 2.0, 1.0, 1.0, 1.0, 0.5, 0.5, 1.0, 1.0, 1.0, 0.5, 0.5, 1.0, 1.0, 0.0, 2.0 }, // VENENO
            { 1.0, 2.0, 1.0, 0.5, 2.0, 1.0, 1.0, 2.0, 1.0, 0.0, 1.0, 0.5, 2.0, 1.0, 1.0, 1.0, 2.0, 1.0 }, // TIERRA
            { 1.0, 1.0, 1.0, 2.0, 0.5, 1.0, 2.0, 1.0, 1.0, 1.0, 1.0, 2.0, 0.5, 1.0, 1.0, 1.0, 0.5, 1.0 }, // VOLAD
            { 1.0, 0.5, 0.5, 2.0, 1.0, 1.0, 1.0, 1.0, 2.0, 2.0, 0.5, 1.0, 1.0, 1.0, 2.0, 1.0, 0.5, 1.0 }, // HIELO
            { 1.0, 0.5, 1.0, 2.0, 1.0, 2.0, 0.5, 0.5, 1.0, 0.5, 1.0, 1.0, 1.0, 0.5, 1.0, 2.0, 0.5, 0.5 }, // BICHO
            { 1.0, 2.0, 1.0, 1.0, 1.0, 1.0, 0.5, 1.0, 0.5, 2.0, 2.0, 2.0, 1.0, 1.0, 1.0, 1.0, 0.5, 1.0 }, // ROCA
            { 0.0, 1.0, 1.0, 1.0, 1.0, 2.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 2.0, 1.0, 0.5, 1.0, 1.0 }, // FANT
            { 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 2.0, 1.0, 0.5, 0.0 }, // DRAG
            { 1.0, 1.0, 1.0, 1.0, 1.0, 2.0, 0.5, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 2.0, 1.0, 0.5, 1.0, 0.5 }, // SINI
            { 1.0, 0.5, 0.5, 1.0, 0.5, 1.0, 1.0, 1.0, 1.0, 1.0, 2.0, 1.0, 2.0, 1.0, 1.0, 1.0, 0.5, 2.0 }, // ACER
            { 1.0, 0.5, 1.0, 1.0, 1.0, 1.0, 2.0, 0.5, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 2.0, 2.0, 0.5, 1.0 }  // HADA
    };

    // Cambiado a static para poder llamarlo sin instanciar la clase si lo prefieres
    public static double obtenerMultiplicador(tipoPokemon atacante, tipoPokemon defensor) {
        return MATRIZ[atacante.ordinal()][defensor.ordinal()];
    }
    public static double[][] getMatriz() {

        return MATRIZ;

    }

}