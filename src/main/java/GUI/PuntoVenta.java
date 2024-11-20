package GUI;
import Control.BusquedaMControl;
import Control.Inventario;
import Control.PuntoVControl;
import Control.Total;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PuntoVenta extends JFrame {
    private JComboBox<String> opcionesBusqueda;
    private JPanel productosPanel;
    private JTextArea totalTextArea;
    private List<String> productos;
    private Total total;
    private Inventario inventario;
    private PuntoVControl puntoVControl;
    private LocalDateTime fechaCompra;

    public PuntoVenta() {
        productos = new ArrayList<>();
        total = new Total(0.0);
        inventario = new Inventario();
        totalTextArea = new JTextArea("Total: $0.0"); // Inicializa totalTextArea
        puntoVControl = new PuntoVControl(this, inventario, total, productos, null, totalTextArea);

        setTitle("Punto de Venta");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setJMenuBar(Menu.createMenuBar(this));
        this.setVisible(true);

        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new GridLayout(7, 1, 5, 5));
        panelIzquierdo.setPreferredSize(new Dimension(350, getHeight()));
        panelIzquierdo.setBackground(new java.awt.Color(255, 224, 230));

        opcionesBusqueda = new JComboBox<>(new String[] { "Manual", "Automática" });
        panelIzquierdo.add(new JLabel("Opciones de Búsqueda:"));
        panelIzquierdo.add(opcionesBusqueda);

        JButton buscarButton = new JButton("Buscar Producto");
        panelIzquierdo.add(buscarButton);
        buscarButton.addActionListener(e -> {
            if (opcionesBusqueda.getSelectedItem().equals("Manual")) {
                BusquedaMControl busquedaMControl = new BusquedaMControl(this);
                busquedaMControl.buscarProductoManual(productos, total, PuntoVenta.this);
                actualizarTotal();
            } else {
                puntoVControl.buscarProductoAutomatico();
                actualizarTotal();
            }
        });

        opcionesBusqueda.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                buscarButton.setEnabled(!opcionesBusqueda.getSelectedItem().equals("Automática"));
            }
        });

        JButton limpiarButton = new JButton("Limpiar");
        panelIzquierdo.add(limpiarButton);
        limpiarButton.addActionListener(e -> limpiarProductos());

        add(panelIzquierdo, BorderLayout.WEST);

        productosPanel = new JPanel();
        productosPanel.setLayout(new BoxLayout(productosPanel, BoxLayout.Y_AXIS));
        add(new JScrollPane(productosPanel), BorderLayout.CENTER);

        totalTextArea = new JTextArea("Total: $0.0");
        totalTextArea.setEditable(false);
        totalTextArea.setFont(new java.awt.Font("Verdana", java.awt.Font.PLAIN, 24));
        add(new JScrollPane(totalTextArea), BorderLayout.NORTH);

        JButton confirmarCompraButton = new JButton("Confirmar Compra");
        confirmarCompraButton.addActionListener(e -> confirmarCompra());
        confirmarCompraButton.setPreferredSize(new Dimension(200, 50));
        add(confirmarCompraButton, BorderLayout.SOUTH);
    }

    private void limpiarProductos() {
        productosPanel.removeAll();
        productos.clear();
        total.setValue(0.0);
        actualizarTotal();
        productosPanel.revalidate();
        productosPanel.repaint();
    }

    public void agregarProducto(String empresa, String producto, double precio) {
        JPanel productoPanel = new JPanel();
        productoPanel.setLayout(new BorderLayout());

        JLabel productoLabel = new JLabel(empresa + " - " + producto + " - $" + precio);
        productoPanel.add(productoLabel, BorderLayout.CENTER);

        // Añadir icono de basura redimensionado al botón
        ImageIcon iconoBasura = new ImageIcon(getClass().getResource("/trash.png"));
        Image imagen = iconoBasura.getImage();
        Image imagenEscalada = imagen.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        iconoBasura = new ImageIcon(imagenEscalada);

        JButton quitarButton = new JButton(iconoBasura);
        quitarButton.addActionListener(e -> quitarProducto(productoPanel, producto, precio));
        productoPanel.add(quitarButton, BorderLayout.EAST);

        productosPanel.add(productoPanel);
        productos.add(empresa + " - " + producto + " - $" + precio); 
        total.setValue(total.getValue() + precio);
        actualizarTotal();

        productosPanel.revalidate();
        productosPanel.repaint();
    }

    private void quitarProducto(JPanel productoPanel, String producto, double precio) {
        productosPanel.remove(productoPanel);
        productos.remove(producto);
        total.setValue(total.getValue() - precio);
        actualizarTotal();

        productosPanel.revalidate();
        productosPanel.repaint();
    }

    public void actualizarTotal() {
        totalTextArea.setText("Total: $" + total.getValue());
    }

    public void confirmarCompra() {
        fechaCompra = LocalDateTime.now();
        puntoVControl.confirmarCompra();
        limpiarProductos();
        JOptionPane.showMessageDialog(this, "Compra confirmada y ticket generado.");
    }

    /*public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PuntoVenta());
    }*/
}
