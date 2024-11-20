package GUI;

import Control.ProveedoresControl;
import Control.SubirProductosControl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class SubirProduccion extends JFrame {
    private JComboBox<String> empresaComboBox;
    private JTextField productoField, precioField, stockField;
    private JPanel panelCentral;
    private JComboBox<String> productoComboBox;
    private ProveedoresControl proveedoresControl;

    public SubirProduccion() {
        setTitle("Subir Producción");
        setSize(1080, 720);
        proveedoresControl = new ProveedoresControl();
        componentes();
        this.setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setJMenuBar(Menu.createMenuBar(this)); // Añadir el menú
    }

    public void componentes() {
        panelCentral = new JPanel();
        panelCentral.setLayout(new GridBagLayout());
        panelCentral.setBackground(new java.awt.Color(255, 224, 230));
        GridBagConstraints c = new GridBagConstraints();

        JLabel text1 = new JLabel("Aquí puedes editar el stock de los productos", JLabel.CENTER);
        text1.setFont(new java.awt.Font("Verdana", 0, 18));

        JLabel infoLabel = new JLabel("Nota: Las columnas de stock es editable", JLabel.CENTER);
        infoLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));

        JLabel productoTipoLabel = new JLabel("Producto:", JLabel.CENTER);
        productoTipoLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));

        productoComboBox = new JComboBox<>(new String[]{"Producto existente", "Producto nuevo"});
        productoComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (productoComboBox.getSelectedItem().equals("Producto existente")) {
                    SubirProductosControl.buscarProductoExistente(panelCentral);
                } else {
                    agregarProductoNuevo(panelCentral);
                }
            }
        });

        c.insets = new Insets(10, 10, 10, 10);
        c.anchor = GridBagConstraints.WEST; // Alinea los componentes a la izquierda
        c.gridx = 0;
        c.gridy = 0;
        panelCentral.add(text1, c);

        c.gridy = 1;
        panelCentral.add(infoLabel, c);

        c.gridy = 2;
        panelCentral.add(productoTipoLabel, c);

        c.gridx = 1;
        panelCentral.add(productoComboBox, c);

        this.add(panelCentral);
    }

    private void agregarProductoNuevo(JPanel panel) {
        panel.removeAll();

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        c.gridy = 0;

        JLabel empresaLabel = new JLabel("Empresa:");
        empresaLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        panel.add(empresaLabel, c);

        c.gridx = 1;
        empresaComboBox = new JComboBox<>();
        cargarEmpresasYProveedoresEnComboBox();
        panel.add(empresaComboBox, c);

        c.gridx = 0;
        c.gridy = 1;
        JLabel productoLabel = new JLabel("Producto:");
        productoLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        panel.add(productoLabel, c);

        c.gridx = 1;
        productoField = new JTextField(20);
        panel.add(productoField, c);

        c.gridx = 0;
        c.gridy = 2;
        JLabel precioLabel = new JLabel("Precio:");
        precioLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        panel.add(precioLabel, c);

        c.gridx = 1;
        precioField = new JTextField(20);
        panel.add(precioField, c);

        c.gridx = 0;
        c.gridy = 3;
        JLabel stockLabel = new JLabel("Stock:");
        stockLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        panel.add(stockLabel, c);

        c.gridx = 1;
        stockField = new JTextField(20);
        panel.add(stockField, c);

        JButton agregarButton = new JButton("Agregar Producto");
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SubirProductosControl.agregarProducto(empresaComboBox, productoField, precioField, stockField, panelCentral);
            }
        });
        panel.add(agregarButton, c);

        panel.revalidate();
        panel.repaint();
    }

    private void cargarEmpresasYProveedoresEnComboBox() {
        empresaComboBox.removeAllItems();
        for (String empresa : SubirProductosControl.obtenerEmpresasExistentes()) {
            empresaComboBox.addItem(empresa);
        }
        for (Map.Entry<String, Integer> proveedor : proveedoresControl.getProveedores().entrySet()) {
            empresaComboBox.addItem(proveedor.getKey());
        }
    }

    /*public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SubirProduccion());
    }*/
}
