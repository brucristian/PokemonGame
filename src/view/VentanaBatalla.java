package view;

import Entities.Enemigo;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class VentanaBatalla extends JFrame {

    private panelBatalla areaGrafica;
    private JTextArea logTexto;
    private JButton btnAtacar, btnMochila, btnPokemon, btnHuir;

    private JProgressBar barraVidaJugador;
    private JProgressBar barraVidaEnemigo;

    private JLabel lblNombreJugador;
    private JLabel lblNombreEnemigo;

    // Variable para almacenar la ventana de selección
    private VentanaSeleccionPokemon ventanaSeleccion;

    public VentanaBatalla() {
        setTitle("Pokémon Delta Edition");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        areaGrafica = new panelBatalla();
        areaGrafica.setLayout(null);
        add(areaGrafica, BorderLayout.CENTER);

        // Barras de vida
        barraVidaJugador = new JProgressBar(0, 100);
        barraVidaEnemigo = new JProgressBar(0, 100);

        barraVidaJugador.setValue(89);
        barraVidaEnemigo.setValue(100);
        barraVidaJugador.setForeground(new Color(50, 205, 50));
        barraVidaEnemigo.setForeground(new Color(50, 205, 50));
        barraVidaJugador.setBackground(Color.DARK_GRAY);
        barraVidaEnemigo.setBackground(Color.DARK_GRAY);
        barraVidaJugador.setStringPainted(true);
        barraVidaEnemigo.setStringPainted(true);

        Font barraFont = new Font("Dialog", Font.BOLD, 12);
        barraVidaJugador.setFont(barraFont);
        barraVidaEnemigo.setFont(barraFont);

        barraVidaEnemigo.setBounds(520, 60, 180, 22);
        barraVidaJugador.setBounds(110, 360, 180, 22);

        lblNombreJugador = new JLabel("Pikachu  Lv42");
        lblNombreEnemigo = new JLabel("Rival  Lv42");
        lblNombreJugador.setFont(new Font("Dialog", Font.BOLD, 14));
        lblNombreEnemigo.setFont(new Font("Dialog", Font.BOLD, 14));
        lblNombreJugador.setForeground(Color.BLACK);
        lblNombreEnemigo.setForeground(Color.BLACK);

        lblNombreJugador.setBounds(110, 335, 150, 25);
        lblNombreEnemigo.setBounds(520, 35, 150, 25);

        areaGrafica.add(lblNombreEnemigo);
        areaGrafica.add(lblNombreJugador);
        areaGrafica.add(barraVidaEnemigo);
        areaGrafica.add(barraVidaJugador);

        // Panel inferior estilo 98.webp
        JPanel panelInferior = new JPanel(new GridLayout(1, 2));
        panelInferior.setPreferredSize(new Dimension(800, 150));
        panelInferior.setBackground(new Color(224, 224, 224));
        panelInferior.setBorder(new LineBorder(Color.BLACK, 2));

        // MITAD IZQUIERDA: Cuadro de texto
        JPanel panelTexto = new JPanel(new BorderLayout());
        panelTexto.setBackground(new Color(224, 224, 224));
        panelTexto.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 5));

        logTexto = new JTextArea();
        logTexto.setBackground(Color.WHITE);
        logTexto.setForeground(Color.BLACK);
        logTexto.setEditable(false);
        logTexto.setFont(new Font("Monospaced", Font.BOLD, 14));
        logTexto.setBorder(new LineBorder(Color.BLACK, 2));
        logTexto.setText("¿Qué hará Pikachu?\n");
        logTexto.setMargin(new Insets(10, 10, 10, 10));

        panelTexto.add(logTexto, BorderLayout.CENTER);

        // MITAD DERECHA: Botones 2x2
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 10, 10));
        panelBotones.setBackground(new Color(224, 224, 224));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 10));

        btnAtacar = new JButton("ATACAR");
        btnMochila = new JButton("MOCHILA");
        btnPokemon = new JButton("POKÉMON");
        btnHuir = new JButton("HUIR");

        Font buttonFont = new Font("Dialog", Font.BOLD, 16);
        Color btnBg = new Color(224, 224, 224);

        for (JButton btn : new JButton[]{btnAtacar, btnMochila, btnPokemon, btnHuir}) {
            btn.setFont(buttonFont);
            btn.setBackground(btnBg);
            btn.setForeground(Color.BLACK);
            btn.setFocusPainted(false);
            btn.setBorder(new LineBorder(Color.BLACK, 2));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        panelBotones.add(btnAtacar);
        panelBotones.add(btnMochila);
        panelBotones.add(btnPokemon);
        panelBotones.add(btnHuir);

        panelInferior.add(panelTexto);
        panelInferior.add(panelBotones);

        add(panelInferior, BorderLayout.SOUTH);

        // ========== EVENTO DEL BOTÓN POKÉMON ==========
        // El listener ahora se asigna desde el controlador Batalla.java

        setLocationRelativeTo(null);
    }

    public void escribirMensaje(String msg) {
        logTexto.append(msg + "\n");
        logTexto.setCaretPosition(logTexto.getDocument().getLength());
    }

    public void limpiarMensajes() {
        logTexto.setText("");
    }

    public void setNombreEnemigo(String nombre) {
        lblNombreEnemigo.setText(nombre + "  Lv42");
    }

    public void setNombreJugador(String nombre) {
        lblNombreJugador.setText(nombre);
    }

    public JButton getBtnAtacar() { return btnAtacar; }
    public JButton getBtnMochila() { return btnMochila; }
    public JButton getBtnPokemon() { return btnPokemon; }
    public JButton getBtnHuir() { return btnHuir; }

    public panelBatalla getEscenario() {
        return areaGrafica;
    }

    public void actualizarBarras(int vidaJugador, int vidaEnemigo) {
        barraVidaJugador.setValue(vidaJugador);
        barraVidaEnemigo.setValue(vidaEnemigo);

        actualizarColorBarra(barraVidaJugador, vidaJugador);
        actualizarColorBarra(barraVidaEnemigo, vidaEnemigo);

        barraVidaJugador.setString(vidaJugador + "/100");
        barraVidaEnemigo.setString(vidaEnemigo + "/100");
    }

    private void actualizarColorBarra(JProgressBar barra, int vida) {
        if (vida <= 20) {
            barra.setForeground(Color.RED);
        } else if (vida <= 50) {
            barra.setForeground(Color.ORANGE);
        } else {
            barra.setForeground(new Color(50, 205, 50));
        }
    }
}