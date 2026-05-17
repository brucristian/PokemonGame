package view;

import Entities.Enemigo;
import Entities.Jugador;
import controller.Batalla;
import controller.tipoPokemon;
import model.Estado;
import model.Movimiento;
import model.Pokemon;
import model.Stats;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.ArrayList;

public class VentanaExplorarMapa extends JFrame {

    private MapaPanel panelMapa;

    // Variables para conectar con la batalla
    private Jugador jugador;
    private Enemigo jefeGary;
    private double[][] tablaEfectividad;
    private boolean eventoGaryCompletado = false;

    public VentanaExplorarMapa(Jugador jugador, Enemigo jefeGary, double[][] tablaEfectividad) {
        this.jugador = jugador;
        this.jefeGary = jefeGary;
        this.tablaEfectividad = tablaEfectividad;

        setTitle("Explorando el Mapa");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        panelMapa = new MapaPanel();
        add(panelMapa);
    }

    public void iniciarBatalla(Enemigo enemigoBatalla) {
        // Pausar el mapa y limpiar teclas presionadas
        panelMapa.timer.stop();
        panelMapa.arribaPresionado = false;
        panelMapa.abajoPresionado = false;
        panelMapa.izquierdaPresionado = false;
        panelMapa.derechaPresionado = false;
        this.setVisible(false);

        // Crear la batalla
        VentanaBatalla ventanaBatalla = new VentanaBatalla();
        ventanaBatalla.setLocationRelativeTo(null);

        // Evitamos que al cerrar la batalla con la "X" se cierre el juego
        ventanaBatalla.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        new Batalla(jugador, enemigoBatalla, 1, tablaEfectividad, ventanaBatalla);
        ventanaBatalla.setVisible(true);

        // Escuchar cuándo se cierra la ventana de batalla para volver al mapa
        ventanaBatalla.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                // Volver a mostrar el mapa y reactivar el movimiento
                VentanaExplorarMapa.this.setVisible(true);
                panelMapa.timer.start();
                panelMapa.requestFocusInWindow();
            }
        });
    }

    private Enemigo generarPokemonSalvaje() {
        // Crear Stats para Rattata
        Stats statsRattata = new Stats(100, 56, 35, 25, 35, 72);

         // Crear Pokémon salvaje
        Pokemon salvaje = new Pokemon(
                19,                          // id
                "Rattata Salvaje",           // nombre
                3,                           // nivel
                0.0,                         // experienciaActual
                100,                         // puntosSaludMax
                tipoPokemon.NORMAL,          // tipoPokemon
                Estado.NORMAL.getNombre(),   // estado (String)
                statsRattata,                // Estadisticas
                Estado.NORMAL,               // estadoActual
                20                          // precision
        );

       // Crear movimiento Placaje
        Movimiento placaje = new Movimiento(
                "Placaje",                   // nombre
                tipoPokemon.NORMAL,          // tipo
                40,                          // poder
                100,                         // precision
                35,                          // pp
                "FISICO"                     // categoria
        );
        salvaje.getMovimientos().add(placaje);

        ArrayList<Pokemon> equipo = new ArrayList<>();
        equipo.add(salvaje);
        return new Enemigo(999, "Pokémon Salvaje", 5, 10.0, "¡Un Pokémon salvaje apareció!", equipo);
    }

    private class MapaPanel extends JPanel implements ActionListener {

        private BufferedImage mapaFondo;
        private BufferedImage mapaColisiones;

        private Image spriteAbajo;
        private Image spriteArriba;
        private Image spriteDerecha;
        private Image spriteIzquierda;
        private Image spriteActual;

        private int jugadorX = 500;
        private int jugadorY = 500;
        private int velocidad = 4;

        private boolean arribaPresionado, abajoPresionado, izquierdaPresionado, derechaPresionado;
        private boolean modoFantasma = false; // Tecla Shift

        private Timer timer;

        public MapaPanel() {
            setFocusable(true);
            requestFocusInWindow();

            cargarImagenes();

            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int key = e.getKeyCode();
                    if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
                        arribaPresionado = true;
                        spriteActual = spriteArriba;
                    }
                    if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
                        abajoPresionado = true;
                        spriteActual = spriteAbajo;
                    }
                    if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
                        izquierdaPresionado = true;
                        spriteActual = spriteIzquierda;
                    }
                    if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
                        derechaPresionado = true;
                        spriteActual = spriteDerecha;
                    }
                    if (key == KeyEvent.VK_SHIFT) {
                        modoFantasma = true;
                    }

                    // EVENTO C: Tecla ENTER para forzar una batalla contra el Jefe
                    if (key == KeyEvent.VK_ENTER) {
                        iniciarBatalla(jefeGary);
                    }
                }

                @Override
                public void keyReleased(KeyEvent e) {
                    int key = e.getKeyCode();
                    if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) arribaPresionado = false;
                    if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) abajoPresionado = false;
                    if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) izquierdaPresionado = false;
                    if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) derechaPresionado = false;
                    if (key == KeyEvent.VK_SHIFT) modoFantasma = false;
                }
            });

            // 60 FPS
            timer = new Timer(16, this);
            timer.start();
        }

        private void cargarImagenes() {
            try {
                URL urlMapa = getClass().getResource("/res/map/mapa.png");
                URL urlColisiones = getClass().getResource("/res/map/mapadecolisiones.png");

                if (urlMapa != null) mapaFondo = ImageIO.read(urlMapa);
                if (urlColisiones != null) mapaColisiones = ImageIO.read(urlColisiones);

                URL urlFrente = getClass().getResource("/res/character/personajedefrente.png");
                URL urlAbajo = getClass().getResource("/res/character/personajecaminandohaciaabajo.png");
                URL urlArriba = getClass().getResource("/res/character/personajecaminandohaciaarriba.png");
                URL urlDerecha = getClass().getResource("/res/character/personahacialaderecha.png");

                // Tamaño del personaje
                int tamanoSprite = 40;

                if (urlFrente != null) spriteAbajo = new ImageIcon(urlFrente).getImage().getScaledInstance(tamanoSprite, tamanoSprite, Image.SCALE_SMOOTH);
                if (urlAbajo != null) spriteAbajo = new ImageIcon(urlAbajo).getImage().getScaledInstance(tamanoSprite, tamanoSprite, Image.SCALE_SMOOTH);
                if (urlArriba != null) spriteArriba = new ImageIcon(urlArriba).getImage().getScaledInstance(tamanoSprite, tamanoSprite, Image.SCALE_SMOOTH);

                if (urlDerecha != null) {
                    Image imgDerecha = new ImageIcon(urlDerecha).getImage();
                    spriteDerecha = imgDerecha.getScaledInstance(tamanoSprite, tamanoSprite, Image.SCALE_SMOOTH);

                    BufferedImage bIzquierda = new BufferedImage(tamanoSprite, tamanoSprite, BufferedImage.TYPE_INT_ARGB);
                    Graphics2D g = bIzquierda.createGraphics();
                    g.drawImage(spriteDerecha, tamanoSprite, 0, -tamanoSprite, tamanoSprite, null);
                    g.dispose();
                    spriteIzquierda = bIzquierda;
                }

                spriteActual = spriteAbajo;

            } catch (Exception e) {
                System.out.println("Error cargando imágenes: " + e.getMessage());
            }
        }

        private boolean sePuedeCaminar(int x, int y) {
            if (mapaColisiones == null) return true;

            if (x < 0 || y < 0 || x >= mapaColisiones.getWidth() || y >= mapaColisiones.getHeight()) {
                return false;
            }

            int color = mapaColisiones.getRGB(x, y);
            int r = (color >> 16) & 0xFF;
            int g = (color >> 8) & 0xFF;
            int b = color & 0xFF;

            if (r < 100 && g < 100 && b < 100) {
                return false;
            }
            return true;
        }

        @Override
        public void actionPerformed(ActionEvent e) {

            int nuevoX = jugadorX;
            int nuevoY = jugadorY;

            boolean seEstaMoviendo = arribaPresionado || abajoPresionado || izquierdaPresionado || derechaPresionado;

            if (arribaPresionado) nuevoY -= velocidad;
            if (abajoPresionado) nuevoY += velocidad;
            if (izquierdaPresionado) nuevoX -= velocidad;
            if (derechaPresionado) nuevoX += velocidad;

            int piesOffset = 20;

            if (nuevoX < 0) nuevoX = 0;
            if (nuevoY < 0) nuevoY = 0;
            if (mapaFondo != null) {
                if (nuevoX > mapaFondo.getWidth()) nuevoX = mapaFondo.getWidth();
                if (nuevoY > mapaFondo.getHeight()) nuevoY = mapaFondo.getHeight();
            }

            // Si el modo fantasma está activado, ignora colisiones
            if (modoFantasma) {
                jugadorX = nuevoX;
                jugadorY = nuevoY;
            } else {
                if (sePuedeCaminar(nuevoX, nuevoY + piesOffset)) {
                    jugadorX = nuevoX;
                    jugadorY = nuevoY;
                } else {
                    if (sePuedeCaminar(nuevoX, jugadorY + piesOffset)) {
                        jugadorX = nuevoX;
                    }
                    if (sePuedeCaminar(jugadorX, nuevoY + piesOffset)) {
                        jugadorY = nuevoY;
                    }
                }
            }

            // --- LÓGICA DE BATALLAS ---
            if (seEstaMoviendo) {
                // EVENTO A: Encuentro aleatorio al caminar (0.5% de probabilidad por cada "tick" de movimiento)
                // Esto simula la hierba alta
                if (Math.random() < 0.005) {
                    iniciarBatalla(generarPokemonSalvaje());
                    return; // Detenemos la actualización para no seguir moviéndonos
                }

                // EVENTO B: Zona del jefe Gary (Si pasas por una coordenada X,Y específica)
                // Por ejemplo, cerca de X: 600, Y: 400.
                if (!eventoGaryCompletado) {
                    if (jugadorX > 580 && jugadorX < 620 && jugadorY > 380 && jugadorY < 420) {
                        eventoGaryCompletado = true; // Solo saltará una vez
                        iniciarBatalla(jefeGary);
                        return;
                    }
                }
            }

            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (mapaFondo == null) return;

            // 1. CALCULAMOS EL DESPLAZAMIENTO (Cámara)
            int camX = getWidth() / 2 - jugadorX;
            int camY = getHeight() / 2 - jugadorY;

            // --- AÑADE ESTO: LÍMITES DE CÁMARA (Para no ver blanco) ---
            if (camX > 0) camX = 0;
            if (camY > 0) camY = 0;

            int maxDesplX = getWidth() - mapaFondo.getWidth();
            int maxDesplY = getHeight() - mapaFondo.getHeight();

            if (camX < maxDesplX) camX = maxDesplX;
            if (camY < maxDesplY) camY = maxDesplY;
            // ---------------------------------------------------------

            // 2. DIBUJAMOS EL MAPA
            g.drawImage(mapaFondo, camX, camY, this);

            // 3. DIBUJAMOS AL PERSONAJE (Cambiamos centroX por posición relativa)
            // Esto hace que el personaje se vea aunque la cámara se detenga
            int personajeEnPantallaX = jugadorX + camX - 20;
            int personajeEnPantallaY = jugadorY + camY - 20;

            if (spriteActual != null) {
                g.drawImage(spriteActual, personajeEnPantallaX, personajeEnPantallaY, this);
            } else {
                g.setColor(Color.RED);
                g.fillRect(personajeEnPantallaX, personajeEnPantallaY, 30, 30);
            }
        }
    }
}
