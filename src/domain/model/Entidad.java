package domain.model;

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
        
    }

    public void renderizar() {
        
    }

    public void morir() {
        
    }

    public void Actualizar() {
        
    }

    public int getVida() {
        return 0;
    }

    public int getId() {
        return id;
    }

    public void setVida(int vida) {
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

