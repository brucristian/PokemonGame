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
    private VentanaBatalla vista;

    public Batalla(Jugador jugador, Enemigo enemigo, int turno, double[][] EFECTIVIDAD, VentanaBatalla vista) {
        this.jugador = jugador;
        this.enemigo = enemigo;
        this.turno = turno;
        this.EFECTIVIDAD = EFECTIVIDAD;
        this.vista = vista;

        vista.setNombreJugador(jugador.getEquipo().get(0).getNombre());
        vista.setNombreEnemigo(enemigo.getEquipo().get(0).getNombre());

        actualizarGraficos();
        configurarBotones();

        vista.escribirMensaje("¡Comienza la batalla contra " + enemigo.getNombre() + "!");
    }

    private void configurarBotones() {
        vista.getBtnAtacar().addActionListener(e -> mostrarMenuAtaques());
        vista.getBtnMochila().addActionListener(e -> mostrarMenuMochila());
        vista.getBtnPokemon().addActionListener(e -> mostrarMenuPokemon());
        vista.getBtnHuir().addActionListener(e -> {
            vista.escribirMensaje("¡Escapaste de la batalla!");
            new Timer(1500, ex -> {
                ((Timer) ex.getSource()).stop();
                vista.dispose();
            }).start();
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

    private void mostrarMenuPokemon() {
        VentanaSeleccionPokemon ventanaSeleccion = new VentanaSeleccionPokemon(vista, jugador.getEquipo());
        Pokemon nuevoPokemon = ventanaSeleccion.mostrar();
        if (nuevoPokemon != null) {
            Pokemon actual = jugador.getEquipo().get(0);
            if (nuevoPokemon.getId() == actual.getId() ||
                    nuevoPokemon.getNombre().equals(actual.getNombre())) {
                JOptionPane.showMessageDialog(vista, "¡" + nuevoPokemon.getNombre() + " ya está en combate!");
                return;
            }
            if (nuevoPokemon.getEstadisticas().getHpMax() <= 0) {
                JOptionPane.showMessageDialog(vista, "¡" + nuevoPokemon.getNombre() + " no puede luchar!");
                return;
            }
            perform_switch(nuevoPokemon);
        }
    }

    private void perform_switch(Pokemon nuevoPokemon) {
        Pokemon actual = jugador.getEquipo().get(0);
        int indexNuevo = jugador.getEquipo().indexOf(nuevoPokemon);

        vista.escribirMensaje("¡Regresa " + actual.getNombre() + "!");
        vista.escribirMensaje("¡Ve " + nuevoPokemon.getNombre() + "!");

        // Intercambio real: el anterior va al lugar del nuevo, el nuevo va al índice 0
        if (indexNuevo != -1) {
            jugador.getEquipo().set(indexNuevo, actual);
            jugador.getEquipo().set(0, nuevoPokemon);
        }

        vista.setNombreJugador(nuevoPokemon.getNombre());
        actualizarGraficos();

        if (!estaTerminada()) {
            Timer timerEnemigo = new Timer(1500, e -> ejecutarTurnoEnemigo());
            timerEnemigo.setRepeats(false);
            timerEnemigo.start();
        } else {
            verificarEstadoFinal();
        }
    }

    private void ejecutarTurnoJugador(Movimiento mov) {
        Pokemon pJ = jugador.getEquipo().get(0);
        Pokemon pE = enemigo.getEquipo().get(0);

        procesarAccion(mov, pJ, pE);

        if (!estaTerminada()) {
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

        Movimiento mov = pE.getMovimientos().get(0);

        vista.escribirMensaje("\n--- Turno de " + enemigo.getNombre() + " ---");
        procesarAccion(mov, pE, pJ);

        if (estaTerminada()) {
            verificarEstadoFinal();
        }
    }

    private void procesarAccion(Movimiento mov, Pokemon atacante, Pokemon objetivo) {
        vista.escribirMensaje(atacante.getNombre() + " usó " + mov.getNombre() + "!");

        int nivel = atacante.getNivel();
        int ataque = mov.esFisico() ? atacante.getEstadisticas().getAtaque()
                : atacante.getEstadisticas().getAtaqueEspecial();
        int defensa = mov.esFisico() ? Math.max(1, objetivo.getEstadisticas().getDefensa())
                : Math.max(1, objetivo.getEstadisticas().getDefensaEspecial());

        double mult = TablaEfectividad.obtenerMultiplicador(mov.getTipo(), objetivo.getTipo());
        double stab = (mov.getTipo() == atacante.getTipo()) ? 1.5 : 1.0;

        double paso1 = (2.0 * nivel) / 5.0 + 2.0;
        double paso2 = (paso1 * mov.getPotencia() * ((double) ataque / defensa)) / 50.0;
        int danioBase = (int) ((paso2 + 2.0) * stab);

        int danio = (int) (danioBase * mult);
        danio = Math.max(1, danio);

        int vidaActual = objetivo.getEstadisticas().getHpMax();
        objetivo.getEstadisticas().setHpMax(Math.max(0, vidaActual - danio));

        if (mult > 1.0)
            vista.escribirMensaje("¡Es súper efectivo!");
        else if (mult < 1.0 && mult > 0.0)
            vista.escribirMensaje("No es muy efectivo...");
        else if (mult == 0.0)
            vista.escribirMensaje("No afectó a " + objetivo.getNombre() + "...");

        actualizarGraficos();

        if (objetivo.getEstadisticas().getHpMax() <= 0) {
            vista.escribirMensaje("¡" + objetivo.getNombre() + " se ha debilitado!");
        }
    }

    private void actualizarGraficos() {
        vista.getEscenario().setPokemonPaint(
                jugador.getEquipo().get(0),
                enemigo.getEquipo().get(0));

        vista.actualizarBarras(
                jugador.getEquipo().get(0).getEstadisticas().getHpMax(),
                enemigo.getEquipo().get(0).getEstadisticas().getHpMax());

        vista.getEscenario().repaint();
    }

    private void mostrarMenuMochila() {
        Map<Items, Integer> inv = jugador.getMochila().getInventario();
        if (inv.isEmpty()) {
            vista.escribirMensaje("¡La mochila está vacía!");
            return;
        }

        VistaMochila dialogMochila = new VistaMochila(vista, inv);
        dialogMochila.setVisible(true);

        Items itemSeleccionado = dialogMochila.getItemSeleccionado();

        if (itemSeleccionado != null) {
            jugador.getMochila().usarItem(itemSeleccionado, jugador.getEquipo().get(0));
            vista.escribirMensaje("Has usado " + itemSeleccionado.getNombre());
            actualizarGraficos();

            if (!estaTerminada()) {
                Timer timerEnemigo = new Timer(1500, e -> ejecutarTurnoEnemigo());
                timerEnemigo.setRepeats(false);
                timerEnemigo.start();
            } else {
                verificarEstadoFinal();
            }
        }
    }

    private boolean estaTerminada() {
        return jugador.getEquipo().get(0).getEstadisticas().getHpMax() <= 0 ||
                enemigo.getEquipo().get(0).getEstadisticas().getHpMax() <= 0;
    }

    private void verificarEstadoFinal() {
        vista.getBtnAtacar().setEnabled(false);
        vista.getBtnMochila().setEnabled(false);
        vista.getBtnHuir().setEnabled(false);
        vista.getBtnPokemon().setEnabled(false);

        String mensajeEmergente;
        if (enemigo.getEquipo().get(0).getEstadisticas().getHpMax() <= 0) {
            vista.escribirMensaje("¡Victoria! " + enemigo.getNombre() + " ha sido derrotado.");
            mensajeEmergente = "¡Has ganado la batalla!\nDerrotaste al entrenador " + enemigo.getNombre() + ".";
        } else {
            vista.escribirMensaje("Has perdido... " + jugador.getNombre() + " se quedó sin Pokémon.");
            mensajeEmergente = "¡Has perdido!\nTodos tus Pokémon se han debilitado.";
        }

        JOptionPane.showMessageDialog(vista, mensajeEmergente, "Fin de la Batalla", JOptionPane.INFORMATION_MESSAGE);
        vista.dispose();
    }
}
