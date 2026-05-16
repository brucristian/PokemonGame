package view;

import model.Items;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.Map;

public class VistaMochila extends JDialog {

    private Items itemSeleccionado = null;
    private JList<ItemEntry> listaItems;
    private DefaultListModel<ItemEntry> listModel;
    
    private JLabel lblIconoSeleccionado;
    private JTextArea txtDescripcion;

    // Clase auxiliar para guardar el item y su cantidad
    private static class ItemEntry {
        Items item;
        int cantidad;

        public ItemEntry(Items item, int cantidad) {
            this.item = item;
            this.cantidad = cantidad;
        }
    }

    public VistaMochila(JFrame parent, Map<Items, Integer> inventario) {
        super(parent, "Mochila", true); // Modal dialog
        setSize(500, 360);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        // Panel Principal (Fondo)
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Fondo Azul al estilo GBA
                g.setColor(new Color(64, 144, 208));
                g.fillRect(0, 0, getWidth(), getHeight());
                
                // Fondo de la lista (Amarillento claro)
                g.setColor(new Color(248, 248, 216));
                g.fillRoundRect(220, 20, 250, 220, 15, 15);
                
                // Fondo de la descripcion (Blanco)
                g.setColor(Color.WHITE);
                g.fillRoundRect(20, 260, 450, 50, 10, 10);
            }
        };
        mainPanel.setLayout(null);
        setContentPane(mainPanel);

        // --- IMAGEN DE LA MOCHILA ---
        JLabel lblMochila = new JLabel();
        lblMochila.setBounds(20, 20, 180, 180);
        lblMochila.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            URL urlMochila = getClass().getResource("/res/mochila.png");
            if (urlMochila != null) {
                ImageIcon icon = new ImageIcon(urlMochila);
                Image img = icon.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);
                lblMochila.setIcon(new ImageIcon(img));
            } else {
                lblMochila.setText("[MOCHILA]");
                lblMochila.setForeground(Color.WHITE);
            }
        } catch (Exception e) {
            lblMochila.setText("[MOCHILA]");
        }
        mainPanel.add(lblMochila);

        // --- ÍCONO DEL OBJETO SELECCIONADO ---
        lblIconoSeleccionado = new JLabel();
        lblIconoSeleccionado.setBounds(85, 200, 50, 50); // Debajo de la mochila
        lblIconoSeleccionado.setOpaque(true);
        lblIconoSeleccionado.setBackground(Color.WHITE);
        lblIconoSeleccionado.setHorizontalAlignment(SwingConstants.CENTER);
        lblIconoSeleccionado.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        mainPanel.add(lblIconoSeleccionado);

        // --- LISTA DE OBJETOS ---
        listModel = new DefaultListModel<>();
        for (Map.Entry<Items, Integer> entry : inventario.entrySet()) {
            listModel.addElement(new ItemEntry(entry.getKey(), entry.getValue()));
        }

        listaItems = new JList<>(listModel);
        listaItems.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaItems.setFont(new Font("Monospaced", Font.BOLD, 16));
        listaItems.setOpaque(false);
        listaItems.setBackground(new Color(0, 0, 0, 0)); // Transparente
        listaItems.setCellRenderer(new RetroListRenderer());
        
        JScrollPane scrollPane = new JScrollPane(listaItems);
        scrollPane.setBounds(230, 30, 230, 200);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null); // Sin borde para encajar en el panel dibujado
        mainPanel.add(scrollPane);

        // --- DESCRIPCIÓN ---
        txtDescripcion = new JTextArea("Selecciona un objeto...");
        txtDescripcion.setBounds(30, 265, 430, 40);
        txtDescripcion.setFont(new Font("SansSerif", Font.BOLD, 14));
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setEditable(false);
        txtDescripcion.setOpaque(false);
        txtDescripcion.setForeground(new Color(40, 40, 40));
        mainPanel.add(txtDescripcion);

        // --- BOTONES ---
        JButton btnUsar = new JButton("USAR");
        btnUsar.setBounds(270, 235, 80, 25);
        btnUsar.setFont(new Font("Arial", Font.BOLD, 10));
        
        JButton btnCancelar = new JButton("SALIR");
        btnCancelar.setBounds(360, 235, 80, 25);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 10));
        
        mainPanel.add(btnUsar);
        mainPanel.add(btnCancelar);

        if (inventario.isEmpty()) {
            btnUsar.setEnabled(false);
            txtDescripcion.setText("¡La mochila está vacía!");
        }

        // --- EVENTOS ---
        listaItems.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                actualizarDetallesSeleccion();
            }
        });

        // Seleccionar el primero por defecto si hay
        if (!listModel.isEmpty()) {
            listaItems.setSelectedIndex(0);
        }

        btnUsar.addActionListener(e -> {
            ItemEntry seleccionado = listaItems.getSelectedValue();
            if (seleccionado != null) {
                itemSeleccionado = seleccionado.item;
                dispose();
            }
        });

        btnCancelar.addActionListener(e -> {
            itemSeleccionado = null;
            dispose();
        });
    }
    
    private void actualizarDetallesSeleccion() {
        ItemEntry seleccionado = listaItems.getSelectedValue();
        if (seleccionado != null) {
            // Actualizar descripción
            txtDescripcion.setText(seleccionado.item.getDescripcion());
            
            // Actualizar ícono
            String nombreBase = seleccionado.item.getNombre().toLowerCase().replace(" ", "");
            try {
                URL imgURL = getClass().getResource("/res/" + nombreBase + ".png");
                if (imgURL == null) {
                    imgURL = getClass().getResource("/res/" + nombreBase + ".jpg");
                }
                
                if (imgURL != null) {
                    ImageIcon icon = new ImageIcon(imgURL);
                    Image img = icon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
                    lblIconoSeleccionado.setIcon(new ImageIcon(img));
                } else {
                    lblIconoSeleccionado.setIcon(null);
                }
            } catch (Exception ex) {
                lblIconoSeleccionado.setIcon(null);
            }
        }
    }

    public Items getItemSeleccionado() {
        return itemSeleccionado;
    }

    // Renderizador Retro
    private class RetroListRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            
            JPanel pnlItem = new JPanel(new BorderLayout());
            pnlItem.setOpaque(false);
            
            if (value instanceof ItemEntry) {
                ItemEntry entry = (ItemEntry) value;
                
                String textoFlecha = isSelected ? "▶ " : "  ";
                JLabel lblNombre = new JLabel(textoFlecha + entry.item.getNombre());
                JLabel lblCant = new JLabel("x" + String.format("%03d", entry.cantidad) + "  ");
                
                Font font = new Font("Monospaced", Font.BOLD, 14);
                lblNombre.setFont(font);
                lblCant.setFont(font);
                
                if (isSelected) {
                    lblNombre.setForeground(new Color(200, 40, 40)); // Rojo retro
                    lblCant.setForeground(new Color(200, 40, 40));
                } else {
                    lblNombre.setForeground(new Color(40, 40, 40));
                    lblCant.setForeground(new Color(40, 40, 40));
                }
                
                pnlItem.add(lblNombre, BorderLayout.WEST);
                pnlItem.add(lblCant, BorderLayout.EAST);
            }
            
            // Un poco de espacio vertical
            pnlItem.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
            return pnlItem;
        }
    }
}
