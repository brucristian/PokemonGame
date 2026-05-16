package model;

public class BayaZitrus extends Items{

    public BayaZitrus(){
        super("BayaZitrus", "Cura 10 HP y quita los problemas de estado. ");

    }
    @Override 
    public void aplicarEfecto(Pokemon objetivo){
        int vidaActual = objetivo.getEstadisticas().getHpMax();
        int vidaMaxima = objetivo.getPuntosSaludMax();
        
        objetivo.getEstadisticas().setHpMax(Math.min(vidaMaxima, vidaActual + 10));
        objetivo.setEstado(String.valueOf(Estado.Saludable)); // Baya Zitrus tambien cura estados
    }

}