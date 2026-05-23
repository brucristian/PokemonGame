package application.service;

import domain.model.*;
import domain.usecases.BattleUseCase;
import ui.swing.VentanaBatalla;
import ui.swing.VentanaSeleccionPokemon;
import ui.swing.VistaMochila;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BatallaController {

    private Jugador jugador;
    private Enemigo enemigo;
    private int turno;
    private VentanaBatalla vista;
    private boolean turnoEnProceso = false;
    private final BattleUseCase battleUseCase;

    public BatallaController(Jugador jugador, Enemigo enemigo, int turno, double[][] tablaEfectividad, VentanaBatalla vista) {
        this.jugador       = jugador;
        this.enemigo       = enemigo;
        this.turno         = turno;
        this.vista         = vista;
        this.battleUseCase = new BattleUseCase(new TablaEfectividad());

        vista.getEscenario().setVentana(vista);
        vista.setVidaMaxJugador(jugador.getEquipo().get(0).getEstadisticas().getHpMax());
        vista.setVidaMaxEnemigo(enemigo.getEquipo().get(0).getEstadisticas().getHpMax());
        vista.setNombreJugador(jugador.getEquipo().get(0).getNombre());
        vista.setNombreEnemigo(enemigo.getEquipo().get(0).getNombre());

        actualizarGraficos();
        configurarBotones();

        vista.limpiarMensajes();
        vista.escribirMensaje("¡Un " + enemigo.getEquipo().get(0).getNombre() + " salvaje apareció!");
    }

    private void configurarBotones() {
        vista.getBtnAtacar().addActionListener(e -> {
            if (!turnoEnProceso) mostrarMenuAtaques();
        });
        vista.getBtnMochila().addActionListener(e -> {
            if (!turnoEnProceso) mostrarMenuMochila();
        });
        vista.getBtnPokemon().addActionListener(e -> {
            if (!turnoEnProceso) mostrarMenuPokemon();
        });
        vista.getBtnHuir().addActionListener(e -> {
            if (!turnoEnProceso) {
                turnoEnProceso = true;
                vista.limpiarMensajes();
                vista.escribirMensaje("¡Escapaste de la batalla!");
                new Timer(1500, ex -> {
                    ((Timer) ex.getSource()).stop();
                    vista.dispose();
                }).start();
            }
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
            if (nuevoPokemon.getEstadisticas().getHpActual() <= 0) {
                JOptionPane.showMessageDialog(vista, "¡" + nuevoPokemon.getNombre() + " no puede luchar!");
                return;
            }
            perform_switch(nuevoPokemon);
        }
    }

    private void perform_switch(Pokemon nuevoPokemon) {
        turnoEnProceso = true;
        Pokemon actual     = jugador.getEquipo().get(0);
        int     indexNuevo = jugador.getEquipo().indexOf(nuevoPokemon);

        if (indexNuevo != -1) {
            jugador.getEquipo().set(indexNuevo, actual);
            jugador.getEquipo().set(0, nuevoPokemon);
        }

        vista.limpiarMensajes();
        vista.escribirMensaje("¡Regresa " + actual.getNombre() + "!");

        Timer t1 = new Timer(1200, e -> {
            vista.escribirMensaje("¡Ve " + nuevoPokemon.getNombre() + "!");
            vista.setNombreJugador(nuevoPokemon.getNombre());
            vista.setVidaMaxJugador(nuevoPokemon.getEstadisticas().getHpMax());
            actualizarGraficos();
        });
        t1.setRepeats(false);
        t1.start();

        Timer t2 = new Timer(2400, e -> {
            if (!battleUseCase.batallaTerminada(
                    jugador.getEquipo().get(0),
                    enemigo.getEquipo().get(0))) {
                ejecutarTurnoEnemigo();
            } else {
                verificarEstadoFinal();
            }
        });
        t2.setRepeats(false);
        t2.start();
    }

    private void ejecutarTurnoJugador(Movimiento mov) {
        turnoEnProceso = true;
        Pokemon pJ = jugador.getEquipo().get(0);
        Pokemon pE = enemigo.getEquipo().get(0);

        vista.limpiarMensajes();

        List<String> mensajes = calcularMensajesAccion(mov, pJ, pE);
        battleUseCase.aplicarDanio(mov, pJ, pE);

        mostrarMensajesEncadenados(mensajes, 900, () -> {
            actualizarGraficos();
            if (!battleUseCase.batallaTerminada(pJ, pE)) {
                Timer t = new Timer(1000, e -> ejecutarTurnoEnemigo());
                t.setRepeats(false);
                t.start();
            } else {
                Timer t = new Timer(800, e -> verificarEstadoFinal());
                t.setRepeats(false);
                t.start();
            }
        });
    }

    private void ejecutarTurnoEnemigo() {
        Pokemon pE     = enemigo.getEquipo().get(0);
        Pokemon pJ     = jugador.getEquipo().get(0);
        Movimiento mov = pE.getMovimientos().get(0);

        List<String> mensajes = calcularMensajesAccion(mov, pE, pJ);
        battleUseCase.aplicarDanio(mov, pE, pJ);

        mostrarMensajesEncadenados(mensajes, 900, () -> {
            actualizarGraficos();
            if (battleUseCase.batallaTerminada(pJ, pE)) {
                Timer t = new Timer(800, e -> verificarEstadoFinal());
                t.setRepeats(false);
                t.start();
            } else {
                turnoEnProceso = false;
                vista.escribirMensaje("¿Qué hará " + jugador.getEquipo().get(0).getNombre() + "?");
            }
        });
    }

    private List<String> calcularMensajesAccion(Movimiento mov, Pokemon atacante, Pokemon objetivo) {
        List<String> mensajes = new ArrayList<>();
        mensajes.add(atacante.getNombre() + " usó " + mov.getNombre() + "!");

        double mult = battleUseCase.obtenerMultiplicador(mov, objetivo);

        if (mult > 1.0)       mensajes.add("¡Es súper efectivo!");
        else if (mult == 0.0) mensajes.add("No afectó a " + objetivo.getNombre() + "...");
        else if (mult < 1.0)  mensajes.add("No es muy efectivo...");

        return mensajes;
    }

    private void mostrarMensajesEncadenados(List<String> mensajes, int delayMs, Runnable alFinalizar) {
        if (mensajes.isEmpty()) {
            alFinalizar.run();
            return;
        }

        vista.escribirMensaje(mensajes.get(0));

        if (mensajes.size() == 1) {
            Timer t = new Timer(delayMs, e -> alFinalizar.run());
            t.setRepeats(false);
            t.start();
            return;
        }

        mostrarSiguienteMensaje(mensajes, 1, delayMs, alFinalizar);
    }

    private void mostrarSiguienteMensaje(List<String> mensajes, int index, int delayMs, Runnable alFinalizar) {
        Timer t = new Timer(delayMs, e -> {
            vista.escribirMensaje(mensajes.get(index));
            if (index + 1 < mensajes.size()) {
                mostrarSiguienteMensaje(mensajes, index + 1, delayMs, alFinalizar);
            } else {
                Timer tf = new Timer(delayMs, ef -> alFinalizar.run());
                tf.setRepeats(false);
                tf.start();
            }
        });
        t.setRepeats(false);
        t.start();
    }

    private void actualizarGraficos() {
        vista.getEscenario().setPokemonPaint(
                jugador.getEquipo().get(0),
                enemigo.getEquipo().get(0));
        vista.actualizarBarras(
                jugador.getEquipo().get(0).getEstadisticas().getHpActual(),
                enemigo.getEquipo().get(0).getEstadisticas().getHpActual());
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
            turnoEnProceso = true;
            jugador.getMochila().usarItem(itemSeleccionado, jugador.getEquipo().get(0));
            vista.limpiarMensajes();
            vista.escribirMensaje("¡Usaste " + itemSeleccionado.getNombre() + "!");
            actualizarGraficos();

            Timer t = new Timer(1200, e -> {
                if (!battleUseCase.batallaTerminada(
                        jugador.getEquipo().get(0),
                        enemigo.getEquipo().get(0))) {
                    ejecutarTurnoEnemigo();
                } else {
                    verificarEstadoFinal();
                }
            });
            t.setRepeats(false);
            t.start();
        }
    }

    private void verificarEstadoFinal() {
        vista.getBtnAtacar().setEnabled(false);
        vista.getBtnMochila().setEnabled(false);
        vista.getBtnHuir().setEnabled(false);
        vista.getBtnPokemon().setEnabled(false);

        String mensajeEmergente;
        if (enemigo.getEquipo().get(0).getEstadisticas().getHpActual() <= 0) {
            vista.escribirMensaje("¡" + enemigo.getEquipo().get(0).getNombre() + " se debilitó!");
            mensajeEmergente = "¡Has ganado la batalla!\nDerrotaste a " + enemigo.getNombre() + ".";
        } else {
            vista.escribirMensaje("¡" + jugador.getEquipo().get(0).getNombre() + " se debilitó!");
            mensajeEmergente = "¡Has perdido!\nTodos tus Pokémon se han debilitado.";
        }

        Timer t = new Timer(1500, e -> {
            JOptionPane.showMessageDialog(vista, mensajeEmergente, "Fin de la Batalla",
                    JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
        });
        t.setRepeats(false);
        t.start();
    }
}