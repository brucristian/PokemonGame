package controller;

import Entities.Enemigo;
import Entities.Jugador;
import model.Items;
import model.Movimiento;
import model.Pokemon;
import view.*;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Batalla {
    private Jugador jugador;
    private Enemigo enemigo;
    private int turno;
    private double[][] EFECTIVIDAD;
    private VentanaBatalla vista; // Nuestra conexión con la interfaz

    public Batalla(Jugador jugador, Enemigo enemigo, int turno, double[][] EFECTIVIDAD, VentanaBatalla vista) {
        this.jugador = jugador;
        this.enemigo = enemigo;
        this.turno = turno;
        this.EFECTIVIDAD = EFECTIVIDAD;
        this.vista = vista;

        // Al iniciar, pasamos los pokémon al fondo para que se dibujen
        actualizarGraficos();
        configurarBotones();

        vista.escribirMensaje("¡Comienza la batalla contra " + enemigo.getNombre() + "!");
    }

    private void configurarBotones() {
        // Configuramos qué pasa cuando el usuario hace clic
        vista.getBtnAtacar().addActionListener(e -> mostrarMenuAtaques());
        vista.getBtnMochila().addActionListener(e -> mostrarMenuMochila());
        vista.getBtnHuir().addActionListener(e -> {
            vista.escribirMensaje("¡Escapaste de la batalla!");
            new Timer(1500, ex -> System.exit(0)).start();
        });
    }

    private void mostrarMenuAtaques() {
        Pokemon pJ = jugador.getEquipo().get(0);
        String[] opciones = new String[pJ.getMovimientos().size()];

        for (int i = 0; i < pJ.getMovimientos().size(); i++) {
            opciones[i] = pJ.getMovimientos().get(i).getNombre();
        }

        int seleccion = JOptionPane.showOptionDialog(vista, "Elige un ataque:", "ATAQUES",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);

        if (seleccion != -1) {
            ejecutarTurnoJugador(pJ.getMovimientos().get(seleccion));
        }
    }

    private void ejecutarTurnoJugador(Movimiento mov) {
        Pokemon pJ = jugador.getEquipo().get(0);
        Pokemon pE = enemigo.getEquipo().get(0);

        procesarAccion(mov, pJ, pE);

        if (!estaTerminada()) {
            // Pausa de 1.5 segundos antes de que el enemigo responda
            Timer timerEnemigo = new Timer(1500, e -> ejecutarTurnoEnemigo());
            timerEnemigo.setRepeats(false);
            timerEnemigo.start();
        } else {
            verificarEstadoFinal();
        }
    }

    private void ejecutarTurnoEnemigo() {
        Pokemon pE = enemigo.getEquipo().get(0);
        Pokemon pJ = jugador.getEquipo().get(0);

        // IA simple: usa su primer ataque
        Movimiento mov = pE.getMovimientos().get(0);

        vista.escribirMensaje("\n--- Turno de " + enemigo.getNombre() + " ---");
        procesarAccion(mov, pE, pJ);

        if (estaTerminada()) {
            verificarEstadoFinal();
        }
    }

    private void procesarAccion(Movimiento mov, Pokemon atacante, Pokemon objetivo) {
        vista.escribirMensaje(atacante.getNombre() + " usó " + mov.getNombre() + "!");

        double mult = TablaEfectividad.obtenerMultiplicador(mov.getTipo(), objetivo.getTipo());
        int danio = (int) (mov.getPotencia() * mult);

        int vidaActual = objetivo.getEstadisticas().getHpMax();
        objetivo.getEstadisticas().setHpMax(Math.max(0, vidaActual - danio));

        if (mult > 1) vista.escribirMensaje("¡Es súper efectivo!");

        actualizarGraficos(); // Redibujamos todo tras el golpe
    }

    private void actualizarGraficos() {

        vista.getEscenario().setPokemonPaint(
                jugador.getEquipo().get(0),
                enemigo.getEquipo().get(0)
        );


        vista.actualizarBarras(
                jugador.getEquipo().get(0).getEstadisticas().getHpMax(),
                enemigo.getEquipo().get(0).getEstadisticas().getHpMax()
        );

        vista.getEscenario().repaint();
    }

    private void mostrarMenuMochila() {
        Map<Items, Integer> inv = jugador.getMochila().getInventario();
        if (inv.isEmpty()) {
            vista.escribirMensaje("¡La mochila está vacía!");
            return;
        }

        List<Items> lista = new ArrayList<>(inv.keySet());
        String[] nombres = lista.stream().map(i -> i.getNombre() + " x" + inv.get(i)).toArray(String[]::new);

        String seleccion = (String) JOptionPane.showInputDialog(vista, "Usa un objeto:", "MOCHILA",
                JOptionPane.PLAIN_MESSAGE, null, nombres, nombres[0]);

        if (seleccion != null) {
            // Lógica para encontrar el ítem y usarlo
            int index = -1;
            for(int i=0; i<nombres.length; i++) if(nombres[i].equals(seleccion)) index = i;

            jugador.getMochila().usarItem(lista.get(index), jugador.getEquipo().get(0));
            vista.escribirMensaje("Has usado " + lista.get(index).getNombre());
            actualizarGraficos();
        }
    }

    private boolean estaTerminada() {
        return jugador.getEquipo().get(0).getEstadisticas().getHpMax() <= 0 ||
                enemigo.getEquipo().get(0).getEstadisticas().getHpMax() <= 0;
    }

    private void verificarEstadoFinal() {
        if (enemigo.getEquipo().get(0).getEstadisticas().getHpMax() <= 0) {
            vista.escribirMensaje("¡Victoria! " + enemigo.getNombre() + " ha sido derrotado.");
        } else {
            vista.escribirMensaje("Has perdido... Ash se desmayó.");
        }
    }
}