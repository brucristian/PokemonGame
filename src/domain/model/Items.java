package domain.model;

public abstract class Items
{
    private String id;
    private String nombre;
    private String descripcion;
    private int precio;

    public Items(String nombre, String nombre1) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public void usar(Pokemon objetivo) {
        aplicarEfecto(objetivo);
    }

    public abstract void aplicarEfecto(Pokemon objetivo);

}
