package model;

import controller.tipoPokemon;

public class Movimiento
{
    private String nombre;
    private int potencia;
    private double precision;
    private int ppActual;
    private int ppMax;
    private tipoPokemon tipo;
    private tipoPokemon elemento;
    private double probabilidadEfecto;

    public Movimiento(String nombre, int potencia, double precision, int ppActual, int ppMax, tipoPokemon tipo, tipoPokemon elemento, double probabilidadEfecto) {
        this.nombre = nombre;
        this.potencia = potencia;
        this.precision = precision;
        this.ppActual = ppActual;
        this.ppMax = ppMax;
        this.tipo = tipo;
        this.elemento = elemento;
        this.probabilidadEfecto = probabilidadEfecto;
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public double getPrecision() {
        return precision;
    }

    public void setPrecision(double precision) {
        this.precision = precision;
    }

    public int getPpActual() {
        return ppActual;
    }

    public void setPpActual(int ppActual) {
        this.ppActual = ppActual;
    }

    public int getPpMax() {
        return ppMax;
    }

    public void setPpMax(int ppMax) {
        this.ppMax = ppMax;
    }

    public tipoPokemon getTipo() {
        return tipo;
    }

    public void setTipo(tipoPokemon tipo) {
        this.tipo = tipo;
    }

    public tipoPokemon getElemento() {
        return elemento;
    }

    public void setElemento(tipoPokemon elemento) {
        this.elemento = elemento;
    }

    public double getProbabilidadEfecto() {
        return probabilidadEfecto;
    }

    public void setProbabilidadEfecto(double probabilidadEfecto) {
        this.probabilidadEfecto = probabilidadEfecto;
    }
}
