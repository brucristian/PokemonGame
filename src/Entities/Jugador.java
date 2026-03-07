package Entities;

import model.Pokemon;
import  model.*;

import java.util.ArrayList;

public class Jugador  extends  Entidad
{

    private int nivel;
    private String nombre;
    private double experiencia;
    private int puntos;
    private ArrayList<Pokemon> equipo;
    private Mochila mochila;

    public Jugador(int id, int nivel, String nombre, double experiencia, int puntos, ArrayList<Pokemon> equipo) {

        super(id, nombre);

        this.nivel = nivel;
        this.nombre = nombre;
        this.experiencia = experiencia;
        this.puntos = puntos;
        this.equipo = equipo;
        this.mochila = new Mochila();
    }

    public Mochila getMochila() {
        return mochila;
    }

    public void ganarExperiencia(double cantidad) {
        // TODO: Implement logic
    }

    public void usarHabilidad() {
        // TODO: Implement logic
    }

    public void actualizar() {
        // TODO: Implement logic
    }

    public void renderizar() {
        // TODO: Implement logic
    }

    public boolean capturar(Pokemon p) {
        return false;
    }

    public void cambiarPokemon(int indice ) {
        // TODO: Implement logic
    }

    public String getNombre() {
        return nombre;
    }

    public  ArrayList<Pokemon> getEquipo() {
        return equipo;
    }
}