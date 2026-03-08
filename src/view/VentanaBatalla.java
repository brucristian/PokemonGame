package view;

import javax.swing.*;
import java.awt.*;

public class VentanaBatalla extends JFrame {

    private panelBatalla areaGrafica;
    private JTextArea logTexto;
    private JButton btnAtacar, btnMochila, btnHuir;


    private JProgressBar barraVidaJugador;
    private JProgressBar barraVidaEnemigo;

    public VentanaBatalla() {
        setTitle("Pokémon Delta Edition");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- GRÁFICOS (EL CAMPO DE BATALLA) ---
        areaGrafica = new panelBatalla();
        // Le damos un layout nulo o absoluto para posicionar las barras encima del fondo
        areaGrafica.setLayout(null);
        add(areaGrafica, BorderLayout.CENTER);

        // --- BARRAS DE VIDA (Posicionadas sobre el fondo) ---
        // Las creamos con rango 0 a 100
        barraVidaJugador = new JProgressBar(0, 100);
        barraVidaEnemigo = new JProgressBar(0, 100);

        // Estilo de las barras
        barraVidaJugador.setValue(100);
        barraVidaEnemigo.setValue(100);
        barraVidaJugador.setForeground(Color.GREEN);
        barraVidaEnemigo.setForeground(Color.GREEN);
        barraVidaJugador.setStringPainted(true);
        barraVidaEnemigo.setStringPainted(true);

        // Las ubicamos manualmente para que coincidan con tu fondo PNG
        // (Ajusta estos números según dónde estén los rectángulos de tu imagen)
        barraVidaEnemigo.setBounds(500, 50, 150, 20); // Arriba a la derecha (Enemigo)
        barraVidaJugador.setBounds(100, 300, 150, 20); // Abajo a la izquierda (Jugador)

        areaGrafica.add(barraVidaEnemigo);
        areaGrafica.add(barraVidaJugador);

        // --- PANEL INFERIOR (CONTROLES) ---
        JPanel panelInferior = new JPanel(new GridLayout(1, 2));
        panelInferior.setPreferredSize(new Dimension(800, 150));

        logTexto = new JTextArea();
        logTexto.setBackground(Color.BLACK);
        logTexto.setForeground(Color.WHITE);
        logTexto.setEditable(false);
        logTexto.setFont(new Font("Monospaced", Font.BOLD, 14));
        panelInferior.add(new JScrollPane(logTexto));

        JPanel panelBotones = new JPanel(new GridLayout(2, 2));
        btnAtacar = new JButton("ATACAR");
        btnMochila = new JButton("MOCHILA");
        btnHuir = new JButton("HUIR");

        panelBotones.add(btnAtacar);
        panelBotones.add(btnMochila);
        panelBotones.add(btnHuir);
        panelInferior.add(panelBotones);

        add(panelInferior, BorderLayout.SOUTH);
    }

    public void escribirMensaje(String msg) {
        logTexto.append("> " + msg + "\n");
    }

    // --- GETTERS ---
    public JButton getBtnAtacar() { return btnAtacar; }
    public JButton getBtnMochila() { return btnMochila; }
    public JButton getBtnHuir() { return btnHuir; }

    // CORRECCIÓN: Devolvemos areaGrafica que es la que NO es null
    public panelBatalla getEscenario() {
        return areaGrafica;
    }

    public void actualizarBarras(int vidaJugador, int vidaEnemigo) {
        barraVidaJugador.setValue(vidaJugador);
        barraVidaEnemigo.setValue(vidaEnemigo);

        // Lógica de colores según la salud
        actualizarColorBarra(barraVidaJugador, vidaJugador);
        actualizarColorBarra(barraVidaEnemigo, vidaEnemigo);
    }

    private void actualizarColorBarra(JProgressBar barra, int vida) {
        if (vida <= 20) {
            barra.setForeground(Color.RED);
        } else if (vida <= 50) {
            barra.setForeground(Color.YELLOW);
        } else {
            barra.setForeground(Color.GREEN);
        }
    }
}