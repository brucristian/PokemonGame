package model;

public class  Entidad
{
    protected int id;
    protected String nombre;
    private double posicionX;
    private double posicionY;
    private int vida;
    private double velocidad ;



    public Entidad(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }


    public void moverse(double nuevaX, double nuevaY) {
        // TODO: Implement logic
    }

    public void renderizar() {
        // TODO: Implement logic
    }

    public void morir() {
        // TODO: Implement logic
    }

    public void Actualizar() {
        // TODO: Implement logic
    }

    public int getVida() {
        return 0;
    }

    public void setVida(int vida) {
        // TODO: Implement logic
    }
}
