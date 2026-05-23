package ui.swing;

import domain.model.Pokemon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VentanaSeleccionPokemon extends JDialog {

    private List<Pokemon> equipo;
    private Pokemon pokemonSeleccionado;
    private JList<Pokemon> jlistPokemons;
    private JButton btnCancelar;
    private Map<String, Image> cacheImagenesSeleccion = new HashMap<>();

    public VentanaSeleccionPokemon(JFrame parent, List<Pokemon> equipo) {
        super(parent, "POKÉMON - Equipo", true);
        this.equipo = equipo;
        this.pokemonSeleccionado = null;

        setSize(380, 500);
        setLocationRelativeTo(parent);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(64, 64, 72)); // Fondo oscuro estilo DS

        // Panel inferior (Botón Cancelar y texto)
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(new Color(48, 56, 72));
        panelInferior.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(80, 96, 120), 2),
                new EmptyBorder(5, 10, 5, 10)
        ));

        JLabel lblElegir = new JLabel("Choose a Pokémon.");
        lblElegir.setFont(new Font("Monospaced", Font.BOLD, 14));
        lblElegir.setForeground(Color.WHITE);
        panelInferior.add(lblElegir, BorderLayout.WEST);

        btnCancelar = new JButton("CANCEL");
        btnCancelar.setFont(new Font("Dialog", Font.BOLD, 14));
        btnCancelar.setBackground(new Color(24, 96, 216)); // Azul
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.WHITE, 2, true),
                new EmptyBorder(5, 15, 5, 15)
        ));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCancelar.addActionListener(e -> {
            pokemonSeleccionado = null;
            dispose();
        });

        panelInferior.add(btnCancelar, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);

        // Lista
        DefaultListModel<Pokemon> listModel = new DefaultListModel<>();
        for (Pokemon p : equipo) {
            listModel.addElement(p);
        }

        jlistPokemons = new JList<>(listModel);
        jlistPokemons.setCellRenderer(new PokemonCellRenderer());
        jlistPokemons.setBackground(new Color(64, 64, 72));
        jlistPokemons.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Al hacer clic, seleccionamos y cerramos
        jlistPokemons.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                pokemonSeleccionado = jlistPokemons.getSelectedValue();
                if (pokemonSeleccionado != null) {
                    dispose();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(jlistPokemons);
        scrollPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        scrollPane.setBackground(new Color(64, 64, 72));
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(0,0)); // Ocultar scrollbar
        add(scrollPane, BorderLayout.CENTER);
    }

    public Pokemon mostrar() {
        setVisible(true);
        return pokemonSeleccionado;
    }

    private Image loadImageSeleccion(String nombre) {
        String base = nombre.toLowerCase();
        if (cacheImagenesSeleccion.containsKey(base)) {
            return cacheImagenesSeleccion.get(base);
        }
        
        String[] variaciones = {
            base + "seleccion.png",
            base + "seleccio.png",
            base + ".png",
            base + ".gif"
        };
        
        for (String var : variaciones) {
            URL url = getClass().getResource("/res/pokemon/icon/" + var);
            if (url != null) {
                Image img = new ImageIcon(url).getImage();
                cacheImagenesSeleccion.put(base, img);
                return img;
            }
        }
        
        cacheImagenesSeleccion.put(base, null);
        return null;
    }

    // ListCellRenderer interno
    class PokemonCellRenderer extends JPanel implements ListCellRenderer<Pokemon> {
        
        public PokemonCellRenderer() {
            setLayout(null);
            setPreferredSize(new Dimension(340, 65));
            setOpaque(false);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Pokemon> list, Pokemon p, int index, boolean isSelected, boolean cellHasFocus) {
            removeAll(); // Limpiar componentes dibujados previamente

            Color colorFondo = isSelected ? new Color(112, 192, 224) : new Color(88, 136, 192);
            Color colorBorde = isSelected ? new Color(248, 112, 48) : new Color(40, 64, 96); // Naranja o Azul oscuro
            int grosorBorde = isSelected ? 3 : 2;

            // Panel de fondo que simula la tarjeta
            JPanel tarjeta = new JPanel(null) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    // Fondo
                    g2.setColor(colorFondo);
                    g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
                    
                    // Borde
                    g2.setColor(colorBorde);
                    g2.setStroke(new BasicStroke(grosorBorde));
                    g2.drawRoundRect(grosorBorde/2, grosorBorde/2, getWidth()-grosorBorde-1, getHeight()-grosorBorde-1, 15, 15);

                    Image spriteSel = loadImageSeleccion(p.getNombre());
                    if (spriteSel != null) {
                        g2.drawImage(spriteSel, 10, 8, 40, 40, this);
                    } else {
                        // Pokeball Icon
                        g2.setStroke(new BasicStroke(1));
                        g2.setColor(Color.WHITE);
                        g2.fillOval(15, 15, 24, 24);
                        g2.setColor(Color.RED);
                        g2.fillArc(15, 15, 24, 24, 0, 180);
                        g2.setColor(Color.BLACK);
                        g2.drawOval(15, 15, 24, 24);
                        g2.drawLine(15, 27, 39, 27);
                        g2.setColor(Color.WHITE);
                        g2.fillOval(24, 24, 6, 6);
                        g2.setColor(Color.BLACK);
                        g2.drawOval(24, 24, 6, 6);
                    }
                }
            };
            tarjeta.setBounds(5, 5, 340, 55);
            tarjeta.setOpaque(false);

            // Textos
            JLabel nombre = new JLabel(p.getNombre().toUpperCase());
            nombre.setFont(new Font("Monospaced", Font.BOLD, 16));
            nombre.setForeground(Color.WHITE);
            nombre.setBounds(60, 10, 100, 20);
            tarjeta.add(nombre);

            JLabel nivel = new JLabel("Lv." + p.getNivel());
            nivel.setFont(new Font("Monospaced", Font.BOLD, 12));
            nivel.setForeground(Color.WHITE);
            nivel.setBounds(15, 40, 60, 15);
            tarjeta.add(nivel);

            int hpMax = p.getPuntosSaludMax();
            int hpActual = p.getEstadisticas().getHpMax(); 

            JLabel textoHP = new JLabel("HP");
            textoHP.setFont(new Font("SansSerif", Font.BOLD, 10));
            textoHP.setForeground(new Color(248, 160, 48));
            textoHP.setBounds(180, 15, 20, 15);
            tarjeta.add(textoHP);

            // Barra de vida
            JPanel barraCaja = new JPanel(null);
            barraCaja.setBounds(200, 18, 120, 8);
            barraCaja.setBackground(Color.DARK_GRAY);
            barraCaja.setBorder(new LineBorder(Color.BLACK, 1));
            
            double porcentaje = (double) hpActual / hpMax;
            int anchoBarra = (int) (porcentaje * 118);
            if(anchoBarra < 0) anchoBarra = 0;

            JPanel barraRelleno = new JPanel();
            barraRelleno.setBounds(1, 1, anchoBarra, 6);
            if (porcentaje > 0.5) {
                barraRelleno.setBackground(new Color(88, 208, 128)); // Verde
            } else if (porcentaje > 0.2) {
                barraRelleno.setBackground(new Color(248, 208, 80)); // Amarillo
            } else {
                barraRelleno.setBackground(new Color(208, 80, 80)); // Rojo
            }
            barraCaja.add(barraRelleno);
            tarjeta.add(barraCaja);

            JLabel fracciones = new JLabel(hpActual + "/" + hpMax);
            fracciones.setFont(new Font("Monospaced", Font.BOLD, 14));
            fracciones.setForeground(Color.WHITE);
            fracciones.setBounds(240, 30, 80, 20);
            tarjeta.add(fracciones);

            add(tarjeta);

            return this;
        }
    }
}