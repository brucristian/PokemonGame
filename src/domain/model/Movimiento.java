package domain.model;

import application.service.tipoPokemon;
import java.io.Serializable;

public class Movimiento implements Serializable {
    private String nombre;
    private tipoPokemon tipo;
    private int poder;
    private int precision;
    private int pp;
    private int ppMax;
    private String categoria; // "FISICO", "ESPECIAL", "ESTADO"
    private int prioridad;
    private String efecto; // Descripción del efecto especial
    private double probabilidadEfecto;
    private int duracionEfecto; // Duración en turnos del efecto
    private String objetivo; // "UNICO", "TODOS", "PROPIO", "ALIADOS"
    private boolean esMovimientoZ; // Si es movimiento Z
    private int curacion; // Cantidad de vida que cura (si es movimiento de curación)

    // Constructor completo (usado por MovimientosPredefinidos)
    public Movimiento(String nombre, tipoPokemon tipo, int poder, int precision, int pp,
                      String categoria, int prioridad, String efecto, double probabilidadEfecto,
                      int duracionEfecto, String objetivo, boolean esMovimientoZ, int curacion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.poder = poder;
        this.precision = precision;
        this.pp = pp;
        this.ppMax = pp;
        this.categoria = categoria;
        this.prioridad = prioridad;
        this.efecto = efecto;
        this.probabilidadEfecto = probabilidadEfecto;
        this.duracionEfecto = duracionEfecto;
        this.objetivo = objetivo;
        this.esMovimientoZ = esMovimientoZ;
        this.curacion = curacion;
    }

    // Constructor básico
    public Movimiento(String nombre, tipoPokemon tipo, int poder, int precision, int pp, String categoria) {
        this(nombre, tipo, poder, precision, pp, categoria, 0, null, 0, 0, "UNICO", false, 0);
    }

    // Constructor con prioridad (para Ataque Rápido, etc.)
    public Movimiento(String nombre, tipoPokemon tipo, int poder, int precision, int pp,
                      String categoria, int prioridad, String efecto, double probabilidadEfecto) {
        this(nombre, tipo, poder, precision, pp, categoria, prioridad, efecto, probabilidadEfecto, 0, "UNICO", false, 0);
    }

    // Getters
    public String getNombre() { return nombre; }
    public tipoPokemon getTipo() { return tipo; }
    public int getPoder() { return poder; }
    public int getPotencia() { return poder; } // Para compatibilidad
    public int getPrecision() { return precision; }
    public int getPp() { return pp; }
    public int getPpMax() { return ppMax; }
    public String getCategoria() { return categoria; }
    public int getPrioridad() { return prioridad; }
    public String getEfecto() { return efecto; }
    public double getProbabilidadEfecto() { return probabilidadEfecto; }
    public int getDuracionEfecto() { return duracionEfecto; }
    public String getObjetivo() { return objetivo; }
    public boolean isEsMovimientoZ() { return esMovimientoZ; }
    public int getCuracion() { return curacion; }

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTipo(tipoPokemon tipo) { this.tipo = tipo; }
    public void setPoder(int poder) { this.poder = poder; }
    public void setPrecision(int precision) { this.precision = precision; }
    public void setPp(int pp) { this.pp = Math.min(pp, ppMax); }
    public void setPpMax(int ppMax) { this.ppMax = ppMax; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setPrioridad(int prioridad) { this.prioridad = prioridad; }
    public void setEfecto(String efecto) { this.efecto = efecto; }
    public void setProbabilidadEfecto(double probabilidadEfecto) { this.probabilidadEfecto = probabilidadEfecto; }
    public void setDuracionEfecto(int duracionEfecto) { this.duracionEfecto = duracionEfecto; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }
    public void setEsMovimientoZ(boolean esMovimientoZ) { this.esMovimientoZ = esMovimientoZ; }
    public void setCuracion(int curacion) { this.curacion = curacion; }

    // Métodos útiles
    public void usarPp() {
        if (pp > 0) pp--;
    }

    public void restaurarPp() {
        pp = ppMax;
    }

    public void restaurarPp(int cantidad) {
        pp = Math.min(pp + cantidad, ppMax);
    }

    public boolean tienePp() {
        return pp > 0;
    }

    public boolean esEspecial() {
        return categoria.equals("ESPECIAL");
    }

    public boolean esFisico() {
        return categoria.equals("FISICO");
    }

    public boolean esEstado() {
        return categoria.equals("ESTADO");
    }

    public boolean esCuracion() {
        return curacion > 0;
    }

    public double getPorcentajePrecision() {
        return precision / 100.0;
    }

    public boolean aplicaEfecto() {
        if (efecto == null || probabilidadEfecto <= 0) return false;
        return Math.random() * 100 < probabilidadEfecto;
    }

    public boolean acierta() {
        if (precision >= 100) return true;
        return Math.random() * 100 < precision;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) | Pot:%d Prec:%d PP:%d/%d | %s",
                nombre, tipo.getNombre(), poder, precision, pp, ppMax, categoria);
    }

    // Método para clonar un movimiento
    public Movimiento clonar() {
        return new Movimiento(nombre, tipo, poder, precision, ppMax, categoria,
                prioridad, efecto, probabilidadEfecto, duracionEfecto,
                objetivo, esMovimientoZ, curacion);
    }
}