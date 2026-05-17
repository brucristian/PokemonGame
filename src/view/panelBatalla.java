package view;

import controller.tipoPokemon;
import model.Pokemon;
import javax.swing.*;
import java.awt.*;

public class panelBatalla extends JPanel {
    private Image imgFondo;
    private Pokemon pJugador, pEnemigo;
    private Image spriteJugadorEsfuerzo, spriteEnemigoFrente;

    public panelBatalla() {
        setLayout(null);
        try {
            imgFondo = new ImageIcon(getClass().getResource("/res/ui/fondo.png")).getImage();
            spriteJugadorEsfuerzo = new ImageIcon(getClass().getResource("/res/pokemon/back/pikachu.png")).getImage();
            spriteEnemigoFrente = new ImageIcon(getClass().getResource("/res/pokemon/front/gastly.png")).getImage();
        } catch (Exception e) {
            System.out.println("Error cargando imágenes iniciales: " + e.getMessage());
        }
    }

    private Image loadImage(String folder, String... names) {
        for (String name : names) {
            String[] posiblesRutas = {
                    "/res/" + folder + "/" + name,
                    "/" + folder + "/" + name
            };

            for (String path : posiblesRutas) {
                java.net.URL url = getClass().getResource(path);
                if (url != null) {
                    System.out.println(" Cargado: " + path);
                    return new ImageIcon(url).getImage();
                }
            }
        }
        System.out.println(" No se encontró ninguna imagen en " + folder + " para los nombres dados.");
        return null;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imgFondo != null) g.drawImage(imgFondo, 0, 0, getWidth(), getHeight(), this);

        if (spriteEnemigoFrente != null) {
            g.drawImage(spriteEnemigoFrente, 480, 150, 150, 150, this);
        }

        if (spriteJugadorEsfuerzo != null) {
            g.drawImage(spriteJugadorEsfuerzo, 100, 250, 220, 220, this);
        }
    }

    public void setPokemonPaint(Pokemon jugador, Pokemon enemigo) {
        this.pJugador = jugador;
        this.pEnemigo = enemigo;

        if (jugador != null) {
            String name = jugador.getNombre().toLowerCase();
            Image img = loadImage();
            // Si no encuentra el sprite usa uno por defecto en vez de quedarse con el anterior
            this.spriteJugadorEsfuerzo = (img != null) ? img
                    : loadImage("pokemon/back", "pikachu.png");
        }

        if (enemigo != null) {
            String name = enemigo.getNombre().toLowerCase();
            Image img = loadImage("pokemon/front", name + ".png", name + ".gif");
            this.spriteEnemigoFrente = (img != null) ? img
                    : loadImage("pokemon/front", "gastly.png");
        }

        // Forzar repaint en el hilo de Swing
        SwingUtilities.invokeLater(this::repaint);
    }
}