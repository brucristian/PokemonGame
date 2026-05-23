//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package domain.model;


import java.util.ArrayList;

public class Jugador extends Entidad {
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
        return this.mochila;
    }

    public void ganarExperiencia(double cantidad) {
    }

    public void usarHabilidad() {
    }

    public void actualizar() {
    }

    public void renderizar() {
    }

    public boolean capturar(Pokemon p) {
        return false;
    }

    public void cambiarPokemon(int indice) {
    }

    public String getNombre() {
        return this.nombre;
    }

    public ArrayList<Pokemon> getEquipo() {
        return this.equipo;
    }
}
