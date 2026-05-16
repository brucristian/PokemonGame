package model;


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
}