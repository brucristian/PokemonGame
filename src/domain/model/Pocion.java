package domain.model;

import java.util.ArrayList;

public class Pocion extends Items {
    private int puntosCuracion;

    public Pocion(int puntosCuracion) {

        super("Pocion", "Cura " + puntosCuracion + " HP");
        this.puntosCuracion = puntosCuracion;
    }

    @Override
    public void aplicarEfecto(Pokemon objetivo) {
        int vidaActual = objetivo.getEstadisticas().getHpMax();
        int vidaMaxima = objetivo.getPuntosSaludMax();
        int nuevaVida = Math.min(vidaMaxima, vidaActual + puntosCuracion);
        
        objetivo.getEstadisticas().setHpMax(nuevaVida);
        System.out.println(objetivo.getNombre() + " recuperó " + puntosCuracion + " HP.");
    }

    public static class Jugador  extends Entidad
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

        public void cambiarPokemon(int indice ) {

        }

        public String getNombre() {
            return nombre;
        }

        public  ArrayList<Pokemon> getEquipo() {
            return equipo;
        }
    }
}
