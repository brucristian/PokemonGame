package Entities;

import model.Entidad;
import model.Movimiento;
import model.Pokemon;

import java.util.ArrayList;

public class Enemigo extends Entidad
{
    private int danoBase;
    private double rangoAlerta;
    private String tipoIA;
    private ArrayList<Pokemon> equipo;

    public Enemigo(int id,String nombre,int danoBase, double rangoAlerta, String tipoIA, ArrayList<Pokemon> equipo) {
        super(id, nombre);
        this.danoBase = danoBase;
        this.rangoAlerta = rangoAlerta;
        this.tipoIA = tipoIA;
        this.equipo = equipo;
    }

    public int getDanoBase() {
        return danoBase;
    }

    public void setDanoBase(int danoBase) {
        this.danoBase = danoBase;
    }

    public double getRangoAlerta() {
        return rangoAlerta;
    }

    public void setRangoAlerta(double rangoAlerta) {
        this.rangoAlerta = rangoAlerta;
    }

    public String getTipoIA() {
        return tipoIA;
    }

    public void setTipoIA(String tipoIA) {
        this.tipoIA = tipoIA;
    }

    public boolean detectarJugador(Jugador p) {
        return false;
    }

    public void atacar(Jugador p) {
        // TODO: Implement logic
    }

    public void actualizar() {
        // TODO: Implement logic
    }

    public void renderizar() {
        // TODO: Implement logic
    }

    public Movimiento decidirAtaque(Pokemon objetivo) {
        return null;
    }

    public String getNombre() {
        return this.nombre;
    }

    public ArrayList<Pokemon> getEquipo() {
        return this.equipo;
    }
}
