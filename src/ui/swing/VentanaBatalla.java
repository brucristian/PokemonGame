package ui.swing;

import javax.swing.*;
import java.awt.*;

public class VentanaBatalla extends JFrame {

    private panelBatalla areaGrafica;
    private JTextArea logTexto;
    private JButton btnAtacar, btnMochila, btnPokemon, btnHuir;

    private int vidaJugador = 0, vidaEnemigo = 0;
    private int vidaMaxJugador = 100, vidaMaxEnemigo = 100;
    private String nombreJugador = "Pikachu";
    private String nombreEnemigo = "Rival";
    private int nivelJugador = 42, nivelEnemigo = 17;

    public VentanaBatalla() {
        setTitle("Pokémon Delta Edition");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        areaGrafica = new panelBatalla();
        areaGrafica.setLayout(null);
        add(areaGrafica, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new GridLayout(1, 2)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(248, 248, 200));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(160, 160, 100));
                g2.setStroke(new BasicStroke(2));
                g2.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
            }
        };
        panelInferior.setPreferredSize(new Dimension(800, 160));
        panelInferior.setOpaque(false);

        JPanel panelTexto = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(248, 248, 200));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(8, 8, getWidth() - 16, getHeight() - 16, 12, 12);
                g2.setColor(new Color(100, 100, 60));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(8, 8, getWidth() - 16, getHeight() - 16, 12, 12);
            }
        };
        panelTexto.setOpaque(false);
        panelTexto.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 8));

        logTexto = new JTextArea();
        logTexto.setBackground(Color.WHITE);
        logTexto.setForeground(new Color(40, 40, 40));
        logTexto.setEditable(false);
        logTexto.setFont(new Font("Monospaced", Font.BOLD, 15));
        logTexto.setOpaque(false);
        logTexto.setBorder(null);
        logTexto.setMargin(new Insets(4, 4, 4, 4));
        logTexto.setLineWrap(true);
        logTexto.setWrapStyleWord(true);
        panelTexto.add(logTexto, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 8, 8)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(248, 248, 200));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelBotones.setOpaque(false);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 12));

        btnAtacar  = crearBotonDS("LUCHAR",  new Color(255, 100, 120));
        btnMochila = crearBotonDS("MOCHILA", new Color(210, 160, 80));
        btnPokemon = crearBotonDS("POKÉMON", new Color(100, 200, 120));
        btnHuir    = crearBotonDS("HUIR",    new Color(100, 180, 230));

        panelBotones.add(btnAtacar);
        panelBotones.add(btnMochila);
        panelBotones.add(btnPokemon);
        panelBotones.add(btnHuir);

        panelInferior.add(panelTexto);
        panelInferior.add(panelBotones);
        add(panelInferior, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    }

    private JButton crearBotonDS(String texto, Color color) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color base = getModel().isPressed() ? color.darker() :
                        getModel().isRollover() ? color.brighter() : color;

                g2.setColor(base.darker().darker());
                g2.fillRoundRect(3, 5, getWidth() - 4, getHeight() - 4, 20, 20);
                g2.setColor(base);
                g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 6, 20, 20);
                g2.setColor(new Color(255, 255, 255, 80));
                g2.fillRoundRect(6, 4, getWidth() - 12, (getHeight() - 8) / 2, 14, 14);

                g2.setFont(new Font("Dialog", Font.BOLD, 15));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2 - 2;
                g2.setColor(base.darker().darker());
                g2.drawString(getText(), x + 1, y + 1);
                g2.setColor(Color.WHITE);
                g2.drawString(getText(), x, y);
                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {}
        };
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFont(new Font("Dialog", Font.BOLD, 15));
        return btn;
    }

    public void dibujarCajaEnemigo(Graphics2D g2, int maxVida) {
        dibujarCajaStats(g2, 30, 40, 240, 68, nombreEnemigo, nivelEnemigo, vidaMaxEnemigo, maxVida, false);
    }

    public void dibujarCajaJugador(Graphics2D g2, int maxVida) {
        dibujarCajaStats(g2, 410, 280, 300, 80, nombreJugador, nivelJugador, vidaMaxEnemigo, maxVida, true);
    }

    private void dibujarCajaStats(Graphics2D g2, int x, int y, int w, int h,
                                  String nombre, int nivel, int vida, int maxVida,
                                  boolean mostrarNumeros) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(240, 240, 200));
        g2.fillRoundRect(x, y, w, h, 14, 14);
        g2.setColor(new Color(80, 80, 40));
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(x, y, w, h, 14, 14);

        g2.setFont(new Font("Dialog", Font.BOLD, 14));
        g2.setColor(new Color(30, 30, 30));
        g2.drawString(nombre.toUpperCase(), x + 10, y + 20);

        g2.setFont(new Font("Dialog", Font.BOLD, 12));
        g2.setColor(new Color(60, 60, 60));
        g2.drawString("Lv." + nivel, x + w - 50, y + 20);

        g2.setFont(new Font("Dialog", Font.BOLD, 11));
        g2.setColor(new Color(200, 120, 0));
        g2.drawString("HP", x + 10, y + 40);

        int barX = x + 30, barY = y + 32, barW = w - 50, barH = 10;
        g2.setColor(new Color(80, 40, 0));
        g2.fillRoundRect(barX, barY, barW, barH, 6, 6);

        double pct = maxVida > 0 ? (double) vida / maxVida : 0;
        if (pct < 0) pct = 0;
        int fillW = (int) (barW * pct);
        Color colorBarra = pct > 0.5 ? new Color(88, 208, 128)
                : pct > 0.2 ? new Color(248, 208, 80)
                : new Color(208, 80, 80);
        g2.setColor(colorBarra);
        if (fillW > 0) g2.fillRoundRect(barX, barY, fillW, barH, 6, 6);
        g2.setColor(new Color(40, 20, 0));
        g2.setStroke(new BasicStroke(1));
        g2.drawRoundRect(barX, barY, barW, barH, 6, 6);

        if (mostrarNumeros) {
            g2.setFont(new Font("Monospaced", Font.BOLD, 13));
            g2.setColor(new Color(30, 30, 30));
            String texto = Math.max(0, vida) + "/" + maxVida;
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(texto, x + w - fm.stringWidth(texto) - 8, y + h - 10);
        }
    }

    public void setNombreJugador(String nombre) {
        this.nombreJugador = nombre;
        if (logTexto != null) logTexto.setText("¿Qué hará " + nombre + "?\n");
        if (areaGrafica != null) areaGrafica.repaint();
    }

    public void setNombreEnemigo(String nombre) {
        this.nombreEnemigo = nombre;
        if (areaGrafica != null) areaGrafica.repaint();
    }

    public void setNivelJugador(int nivel) { this.nivelJugador = nivel; }
    public void setNivelEnemigo(int nivel) { this.nivelEnemigo = nivel; }

    public void actualizarBarras(int vidaJ, int vidaE) {
        this.vidaJugador = vidaJ;
        this.vidaEnemigo = vidaE;
        if (areaGrafica != null) areaGrafica.repaint();
    }

    public void setVidaMaxJugador(int v) {
        this.vidaMaxJugador = v;
        this.vidaJugador = v;
    }

    public void setVidaMaxEnemigo(int v) {
        this.vidaMaxEnemigo = v;
        this.vidaEnemigo = v;
    }

    public int getVidaMaxJugador() { return vidaMaxJugador; }
    public int getVidaMaxEnemigo() { return vidaMaxEnemigo; }

    public void escribirMensaje(String msg) {
        logTexto.append(msg + "\n");
        logTexto.setCaretPosition(logTexto.getDocument().getLength());
    }

    public void limpiarMensajes() { logTexto.setText(""); }

    public JButton getBtnAtacar()      { return btnAtacar; }
    public JButton getBtnMochila()     { return btnMochila; }
    public JButton getBtnPokemon()     { return btnPokemon; }
    public JButton getBtnHuir()        { return btnHuir; }
    public panelBatalla getEscenario() { return areaGrafica; }
}