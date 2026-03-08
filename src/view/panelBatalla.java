// En panelBatalla.java
package view;

import model.Pokemon;
import javax.swing.*;
import java.awt.*;

public class panelBatalla extends JPanel {
    private Image imgFondo;
    private Pokemon pJugador, pEnemigo;
    // Tienes que conseguir estos Sprites (PNG transparentes)
    private Image spriteJugadorEsfuerzo, spriteEnemigoFrente;

    public panelBatalla() {
        // Usa null layout para poner las cosas con coordenadas exactas
        setLayout(null);

        // 1. CARGAR EL FONDO (Asegúrate que esté en tu carpeta res)
        try {
            imgFondo = new ImageIcon(getClass().getResource("/res/fondo.png")).getImage();

            // Ejemplo de carga de sprites (tienes que conseguirlos)
            spriteJugadorEsfuerzo = new ImageIcon(getClass().getResource("/res/pikachu.png")).getImage();
            spriteEnemigoFrente = new ImageIcon(getClass().getResource("/res/squirtle.png")).getImage();

        } catch (Exception e) {
            System.out.println("Error cargando imágenes: " + e.getMessage());
        }
    }



    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 2. DIBUJAR EL FONDO (Cubre todo el panel)
        if (imgFondo != null) {
            g.drawImage(imgFondo, 0, 0, getWidth(), getHeight(), this);
        }

        // 3. DIBUJAR POKÉMON EN COORDENADAS (Basado en la plantilla)

        // Enemigo (Arriba a la derecha, sobre el círculo pequeño)
        if (spriteEnemigoFrente != null) {
            g.drawImage(spriteEnemigoFrente, 480, 180, 120, 120, this);
        }

        // Jugador (Abajo a la izquierda, sobre el pasto grande)
        if (spriteJugadorEsfuerzo != null) {
            // Se dibuja un poco más grande por estar en primer plano
            g.drawImage(spriteJugadorEsfuerzo, 100, 250, 220, 220, this);
        }
    }


    public void setPokemonPaint(Pokemon jugador, Pokemon enemigo) {
        this.pJugador = jugador;
        this.pEnemigo = enemigo;
        this.repaint();
    }
}