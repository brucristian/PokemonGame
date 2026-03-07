package model;


public class Pocion extends Items {
    private int puntosCuracion;

    public Pocion(int puntosCuracion) {

        super("Poción Estándar", "Cura " + puntosCuracion + " HP");
        this.puntosCuracion = puntosCuracion;
    }

    @Override
    public void aplicarEfecto(Pokemon objetivo) {
        int vidaActual = objetivo.getEstadisticas().getHpMax();
        objetivo.getEstadisticas().setHpMax(vidaActual + puntosCuracion);
        System.out.println(objetivo.getNombre() + " recuperó " + puntosCuracion + " HP.");
    }
}