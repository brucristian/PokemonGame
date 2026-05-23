package ui.swing;

import domain.model.Pokemon;

import javax.swing.*;
import java.awt.*;

public class panelBatalla extends JPanel {
    private Image imgFondo;
    private Pokemon pJugador, pEnemigo;
    private Image spriteJugadorEsfuerzo, spriteEnemigoFrente;
    private VentanaBatalla ventana;

    public panelBatalla() {
        setLayout(null);
        try {
            imgFondo = new ImageIcon(getClass().getResource("/res/ui/fondo.png")).getImage();
            spriteJugadorEsfuerzo = new ImageIcon(getClass().getResource("/res/pokemon/back/pikachubatalla.png")).getImage();
            spriteEnemigoFrente = new ImageIcon(getClass().getResource("/res/pokemon/front/gastly.png")).getImage();
        } catch (Exception e) {
            System.out.println("Error cargando imágenes iniciales: " + e.getMessage());
        }
    }

    public void setVentana(VentanaBatalla ventana) {
        this.ventana = ventana;
    }

    private Image loadImage(String folder, String... names) {
        for (String name : names) {
            String[] variaciones = {
                    name,
                    name.replace(".png", "batalla.png"),
                    name.replace(".png", ".pnf"),
                    name.replace(".gif", "batalla.png"),
            };
            for (String variacion : variaciones) {
                String path = "/res/" + folder + "/" + variacion;
                java.net.URL url = getClass().getResource(path);
                if (url != null) {
                    return new ImageIcon(url).getImage();
                }
            }
        }
        return null;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Fondo
        if (imgFondo != null) {
            g2.drawImage(imgFondo, 0, 0, getWidth(), getHeight(), this);
        }

        // 2. Plataforma enemigo (detrás del sprite enemigo)
        dibujarPlataforma(g2, 470, 250, 180, 25);

        // 3. Sprite enemigo (encima de su plataforma)
        if (spriteEnemigoFrente != null) {
            g2.drawImage(spriteEnemigoFrente, 490, 150, 140, 140, this);
        }

        // 4. Plataforma jugador (detrás del sprite jugador)
        dibujarPlataforma(g2, 55, 380, 240, 32);

        // 5. Sprite jugador (encima de su plataforma)
        if (spriteJugadorEsfuerzo != null) {
            g2.drawImage(spriteJugadorEsfuerzo, 60, 210, 220, 220, this);
        }

        // 6. Cajas de stats encima de todo
        if (ventana != null) {
            ventana.dibujarCajaEnemigo(g2, ventana.getVidaMaxEnemigo());
            ventana.dibujarCajaJugador(g2, ventana.getVidaMaxJugador());
        }
    }

    private void dibujarPlataforma(Graphics2D g2, int x, int y, int w, int h) {
        // Sombra
        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillOval(x + 4, y + 4, w, h);
        // Base oscura
        g2.setColor(new Color(60, 120, 50));
        g2.fillOval(x, y, w, h);
        // Capa clara
        g2.setColor(new Color(100, 180, 80));
        g2.fillOval(x + 4, y + 2, w - 8, h - 6);
        // Brillo
        g2.setColor(new Color(160, 220, 120, 120));
        g2.fillOval(x + 20, y + 4, w / 3, h / 4);
    }

    public void setPokemonPaint(Pokemon jugador, Pokemon enemigo) {
        this.pJugador = jugador;
        this.pEnemigo = enemigo;

        if (jugador != null) {
            String name = jugador.getNombre().toLowerCase();
            Image img = loadImage("pokemon/back", name + ".png", name + ".gif");
            this.spriteJugadorEsfuerzo = (img != null) ? img
                    : loadImage("pokemon/back", "pikachubatalla.png");
        }

        if (enemigo != null) {
            String name = enemigo.getNombre().toLowerCase().split(" ")[0];
            Image img = loadImage("pokemon/front", name + ".png", name + ".gif");
            this.spriteEnemigoFrente = (img != null) ? img
                    : loadImage("pokemon/front", "gastly.png");
        }

        SwingUtilities.invokeLater(() -> {
            revalidate();
            repaint();
        });
    }
}