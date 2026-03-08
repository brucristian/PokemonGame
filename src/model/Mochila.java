package model;
import Entities.Jugador;

import java.util.*;

public class Mochila {

    private Map<Items, Integer> inventario;

    public Mochila() {
        this.inventario = new HashMap<>();
    }

    public Map<Items, Integer> getInventario() {
        return inventario;
    }

    public void agregarItem(Items item, int cantidad) {
        inventario.put(item, inventario.getOrDefault(item, 0) + cantidad);
    }

    public void usarItem(Items item, Pokemon objetivo) {
        if (inventario.containsKey(item) && inventario.get(item) > 0) {
            item.usar(objetivo);
            inventario.put(item, inventario.get(item) - 1);
            if (inventario.get(item) <= 0) {
                inventario.remove(item);
            }
            System.out.println("Usaste " + item.getNombre() + " en " + objetivo.getNombre());
        } else {
            System.out.println("¡No te quedan " + item.getNombre() + "!");
        }
    }






}