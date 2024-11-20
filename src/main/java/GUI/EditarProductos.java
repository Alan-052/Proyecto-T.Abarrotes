package GUI;

import Control.EditarProductosControl;
import Control.ProductosImgControl;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class EditarProductos extends JFrame {
    private JTable table;
    private JButton eliminarButton;
    private JButton cambiarImagenButton;
    private JButton buscarButton, editarButton, guardarButton;
    private JTextField productoField;
    private DefaultTableModel model;
    private JLabel imagenLabel;
    private ProductosImgControl productosImgControl;
    private EditarProductosControl editarProductosControl;

    public EditarProductos() {
        setTitle("Editar Productos");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setJMenuBar(Menu.createMenuBar(this)); // Añade el menú
        productosImgControl = new ProductosImgControl();
        editarProductosControl = new EditarProductosControl();

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel label = new JLabel("Ingresa el nombre:");
        label.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        productoField = new JTextField(20);
        buscarButton = new JButton("Buscar");
        buscarButton.setBackground(new java.awt.Color(255, 204, 204));
        editarButton = new JButton("Editar");
        editarButton.setBackground(new java.awt.Color(255, 204, 204));
        guardarButton = new JButton("Guardar cambios");
        guardarButton.setBackground(new java.awt.Color(255, 204, 204));
        guardarButton.setEnabled(false); // Inicialmente desactivado
        cambiarImagenButton = new JButton("Cambiar Imagen");
        cambiarImagenButton.setBackground(new java.awt.Color(255, 204, 204));
        cambiarImagenButton.setEnabled(false);
        eliminarButton = new JButton("Eliminar Producto");
        eliminarButton.setBackground(new java.awt.Color(255, 204, 204));
        eliminarButton.setEnabled(false); // Inicialmente desactivado

        panelSuperior.add(label);
        panelSuperior.add(productoField);
        panelSuperior.add(buscarButton);
        panelSuperior.add(editarButton);
        panelSuperior.add(guardarButton);
        panelSuperior.add(cambiarImagenButton);
        panelSuperior.add(eliminarButton);

        add(panelSuperior, BorderLayout.NORTH);

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabla no editable inicialmente
            }
        };
        model.addColumn("Empresa");
        model.addColumn("Producto");
        model.addColumn("Precio");
        model.addColumn("Stock");
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                boolean isSelected = table.getSelectedRow() != -1;
                eliminarButton.setEnabled(isSelected);
                cambiarImagenButton.setEnabled(isSelected);
            }
        });

        configurarTabla(table);
        add(new JScrollPane(table), BorderLayout.CENTER);

        imagenLabel = new JLabel();
        JPanel panelImagen = new JPanel(new GridBagLayout());
        panelImagen.add(imagenLabel, new GridBagConstraints());
        add(panelImagen, BorderLayout.SOUTH);

        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarProductosControl.buscarProducto(productoField.getText().trim(), model);
            }
        });

        editarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarProducto();
            }
        });

        guardarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarCambios();
            }
        });

        cambiarImagenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarImagen();
            }
        });

        eliminarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarProducto();
            }
        });

        editarProductosControl.cargarTodosLosProductos(model);
        setVisible(true);
    }

    private void editarProducto() {
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return true; // Hacer que la tabla sea editable
            }
        };
        model.addColumn("Empresa");
        model.addColumn("Producto");
        model.addColumn("Precio");
        model.addColumn("Stock");
        table.setModel(model);
        configurarTabla(table);
        editarProductosControl.cargarTodosLosProductos(model); // Volver a cargar todos los productos para la tabla
        editarButton.setEnabled(false);
        guardarButton.setEnabled(true);
    }

    private void guardarCambios() {
        int response = JOptionPane.showConfirmDialog(this, "¿Deseas guardar los cambios?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            try {
                editarProductosControl.guardarCambiosInventario(model);
                JOptionPane.showMessageDialog(this, "Cambios guardados exitosamente en el inventario.");
                editarButton.setEnabled(true);
                guardarButton.setEnabled(false);
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error al guardar los cambios en el inventario.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cambiarImagen() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String producto = model.getValueAt(selectedRow, 1).toString();
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showOpenDialog(this);
            if (option == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                String nuevaRutaImagen = "src/main/Resources/Productos/" + producto + ".jpg";

                // Copiar la nueva imagen a la ubicación de destino
                try {
                    Files.copy(selectedFile.toPath(), new File(nuevaRutaImagen).toPath(), StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error al copiar la imagen.", "Error", JOptionPane.ERROR_MESSAGE);
                }

                // Llamar al método para actualizar la imagen del producto
                productosImgControl.agregarOActualizarImagenProducto(producto, nuevaRutaImagen);

                // Actualizar la imagen mostrada
                ImageIcon imagen = new ImageIcon(nuevaRutaImagen);
                Image img = imagen.getImage();
                Image newImg = img.getScaledInstance(250, 250, java.awt.Image.SCALE_SMOOTH);
                imagen = new ImageIcon(newImg);
                imagenLabel.setIcon(imagen);
                System.out.println("La imagen se ha actualizado y se está mostrando");
            }
        }
    }

    private void eliminarProducto() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar este producto?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String producto = (String) model.getValueAt(selectedRow, 1);
                model.removeRow(selectedRow);
                editarProductosControl.eliminarProductoDeInventario(producto);
                JOptionPane.showMessageDialog(this, "Producto eliminado exitosamente.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para eliminar.");
        }
    }

    private void configurarTabla(JTable table) {
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (row % 2 == 0) {
                    cellComponent.setBackground(new java.awt.Color(230, 230, 250)); // Color de fondo para filas pares
                } else {
                    cellComponent.setBackground(new java.awt.Color(255, 255, 255)); // Color de fondo para filas impares
                }

                // Cambia el  color de fondo si la fila está seleccionada
                if (isSelected) {
                    cellComponent.setBackground(new java.awt.Color(144, 238, 144));

                    // Actualiza la imagen del producto seleccionado
                    String producto = model.getValueAt(row, 1).toString();
                    String rutaImagen = productosImgControl.getRutaImagen(producto);
                    if (rutaImagen != null) {
                        ImageIcon imagen = new ImageIcon(rutaImagen);
                        Image img = imagen.getImage();
                        Image newImg = img.getScaledInstance(250, 250, java.awt.Image.SCALE_SMOOTH);
                        imagen = new ImageIcon(newImg);
                        imagenLabel.setIcon(imagen);
                        System.out.println("La imagen se está mostrando");
                    } else {
                        imagenLabel.setIcon(null);
                    }
                }
                return cellComponent;
            }
        };

        // Aplica el renderizador personalizado a todas las columnas
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        // Crea un renderizador personalizado para el encabezado de las columnas
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setBackground(new java.awt.Color(141, 118, 154));
        headerRenderer.setForeground(java.awt.Color.WHITE);

        // Aplica el renderizador personalizado al encabezado de todas las columnas
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
        }
    }
/*
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EditarProductos().setVisible(true));
    }*/
}
