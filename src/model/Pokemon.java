package model;

import logic.Combatiente;
import logic.TablaEfectividad;
import logic.tipoPokemon;

import java.util.ArrayList;

public class Pokemon extends  Entidad  implements Combatiente {

    private int nivel;
    private double experienciaActual;
    private int puntosSaludMax;
    private tipoPokemon tipoPokemon;
    private String estado;
    private Stats Estadisticas;
    private Estado estadoActual;
    private int precision;
    private ArrayList<Movimiento> movimientos;



    public Pokemon(int id, String nombre, int nivel, double experienciaActual,
                   int puntosSaludMax, tipoPokemon tipoPokemon, String estado,
                   Stats estadisticas, Estado estadoActual, int precision) {

        super(id, nombre);

        this.nivel = nivel;
        this.experienciaActual = experienciaActual;
        this.puntosSaludMax = puntosSaludMax;
        this.tipoPokemon = tipoPokemon;
        this.estado = estado;
        this.Estadisticas = estadisticas;
        this.estadoActual = estadoActual;
        this.precision = precision;
        this.movimientos = new ArrayList<>();
    }



    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public double getExperienciaActual() {
        return experienciaActual;
    }

    public void setExperienciaActual(double experienciaActual) {
        this.experienciaActual = experienciaActual;
    }

    public int getPuntosSaludMax() {
        return puntosSaludMax;
    }

    public void setPuntosSaludMax(int puntosSaludMax) {
        this.puntosSaludMax = puntosSaludMax;
    }

    public tipoPokemon getTipoPokemon() {
        return tipoPokemon;
    }

    public void setTipoPokemon(tipoPokemon tipoPokemon) {
        this.tipoPokemon = tipoPokemon;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Stats getEstadisticas() {
        return Estadisticas;
    }

    public void setEstadisticas(Stats estadisticas) {
        Estadisticas = estadisticas;
    }

    public Estado getEstadoActual() {
        return estadoActual;
    }

    public void setEstadoActual(Estado estadoActual) {
        this.estadoActual = estadoActual;
    }

    public int getPrecision() {
        return precision;
    }

    public void setPrecision(int precision) {
        this.precision = precision;
    }

    public void Pokemon(int nivel, double experienciaActual, int puntosSaludMax, tipoPokemon tipoPokemon, String estado) {
        // TODO: Implement logic
    }

    @Override
    public void atacar(Movimiento mov, Pokemon objetivo) {
        System.out.println(this.nombre + " usa " + mov.getNombre() + " contra " + objetivo.getNombre());
        // Aquí puedes meter la lógica de la TablaEfectividad que vimos
    }

    public void evolucionar() {
        // TODO: Implement logic
    }

    public void recibirDanio(int cantidad) {
        int hpActual = this.Estadisticas.getHpMax();
        int nuevaVida = Math.max(0, hpActual - cantidad);

        this.Estadisticas.setHpMax(nuevaVida);

        System.out.printf(this.nombre + "perdio" + cantidad+ "HP de vida restastes.");

        if(estaDebilitado()){
            System.out.println("¡"+ this.nombre + "se ha debilitado");
        }



    }

    public String getNombre() {
        return nombre;
    }

    public void aprenderMovimiento(Movimiento mov) {
        if (movimientos.size() < 4) {
            movimientos.add(mov);
        }
    }

    public ArrayList<Movimiento> getMovimientos() {
        return movimientos; }

    public tipoPokemon getTipo() {
        return getTipoPokemon();
    }

    @Override
    public void calcularDanio(Combatiente rival) {
        Pokemon objetivo = (Pokemon) rival;

        Movimiento mov = this.movimientos.get(0);

        double mult = TablaEfectividad.obtenerMultiplicador(mov.getTipo(), objetivo.getTipo());

        int danioFinal = (int) (mov.getPotencia() * mult);

        objetivo.recibirDanio(danioFinal);
    }

    @Override
    public boolean estaDebilitado() {
        return false;
    }
}
