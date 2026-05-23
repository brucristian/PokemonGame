package domain.model;

import java.io.Serializable;

public enum Estado implements Serializable {
    NORMAL("Normal", null, null),
    DORMIDO("Dormido", "El Pokémon está dormido y no puede atacar", 2),
    QUEMADO("Quemado", "El Pokémon sufre daño por quemadura cada turno", null),
    CONGELADO("Congelado", "El Pokémon está congelado y no puede atacar", null),
    PARALIZADO("Paralizado", "El Pokémon está paralizado y puede no poder atacar", null),
    ENVENENADO("Envenenado", "El Pokémon sufre daño por veneno cada turno", null),
    CONFUSO("Confuso", "El Pokémon está confuso y puede golpearse a sí mismo", 2),
    DEBILITADO("Debilitado", "El Pokémon no puede continuar luchando", null),
    INTOXICADO("Intoxicado", "El Pokémon sufre daño creciente por veneno", null),
    ENAMORADO("Enamorado", "El Pokémon está enamorado y puede no atacar", null),
    ATONITO("Atonito", "El Pokémon está atónito y no puede atacar este turno", 1),
    MALDICION("Maldición", "El Pokémon sufre daño por maldición cada turno", null),
    RETOQUE("Retoque", "El Pokémon tiene sus estadísticas cambiadas", null);

    private String nombre;
    private String descripcion;
    private Integer duracionTurnos; // null si es permanente

    Estado(String nombre, String descripcion, Integer duracionTurnos) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracionTurnos = duracionTurnos;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public Integer getDuracionTurnos() { return duracionTurnos; }

    public boolean esPermanente() {
        return duracionTurnos == null;
    }

    public boolean impideAtacar() {
        return this == DORMIDO || this == CONGELADO || this == DEBILITADO || this == ATONITO;
    }

    public boolean causaDanioPorTurno() {
        return this == QUEMADO || this == ENVENENADO || this == INTOXICADO || this == MALDICION;
    }

    public int getDanioPorTurno(int hpMax) {
        switch (this) {
            case QUEMADO:
                return hpMax / 16;
            case ENVENENADO:
                return hpMax / 8;
            case INTOXICADO:
                return hpMax / 6;
            case MALDICION:
                return hpMax / 4;
            default:
                return 0;
        }
    }

    public Estado aplicar() {
        return this;
    }

    public Estado curar() {
        return NORMAL;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
