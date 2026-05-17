package controller;

import java.awt.*;


public enum tipoPokemon {
    NORMAL("Normal", Color.GRAY),
    FUEGO("Fuego", Color.RED),
    AGUA("Agua", Color.BLUE),
    PLANTA("Planta", Color.GREEN),
    ELECTRICO("Eléctrico", Color.YELLOW),
    PSIQUICO("Psíquico", Color.MAGENTA),
    LUCHA("Lucha", Color.ORANGE),
    VENENO("Veneno", new Color(128, 0, 128)),
    TIERRA("Tierra", new Color(139, 69, 19)),
    VOLADOR("Volador", Color.CYAN),
    HIELO("Hielo", new Color(173, 216, 230)),
    BICHO("Bicho", new Color(144, 238, 144)),
    ROCA("Roca", new Color(160, 160, 160)),
    FANTASMA("Fantasma", new Color(75, 0, 130)),
    DRAGON("Dragón", new Color(0, 0, 139)),
    SINIESTRO("Siniestro", Color.BLACK),
    ACERO("Acero", new Color(192, 192, 192)),
    HADA("Hada", Color.PINK);

    private String nombre;
    private Color color;

    tipoPokemon(String nombre, Color color) {
        this.nombre = nombre;
        this.color = color;
    }

    public String getNombre() { return nombre; }
    public Color getColor() { return color; }
}

