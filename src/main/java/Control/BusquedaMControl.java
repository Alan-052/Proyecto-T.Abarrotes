package Control;

import GUI.PuntoVenta; // Importar la clase PuntoVenta

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class BusquedaMControl {

    private PuntoVenta puntoVenta; // Referencia a la clase PuntoVenta
    private ProductosImgControl productosImgControl; // Controlador de imágenes de productos
    private JLabel imagenLabel; // Añadir imagenLabel como variable de instancia

    // Constructor que recibe una instancia de PuntoVenta
    public BusquedaMControl(PuntoVenta puntoVenta) {
        this.puntoVenta = puntoVenta;
        this.productosImgControl = new ProductosImgControl(); // Inicializar el controlador de imágenes
        this.imagenLabel = new JLabel(); // Inicializar imagenLabel
    }

    // Método para buscar un producto de forma manual
    public void buscarProductoManual(List<String> productos, Total total, JFrame parentFrame) {
        JFrame buscarFrame = new JFrame("Buscar Producto");
        buscarFrame.setSize(700, 500); 
        buscarFrame.setLayout(new BorderLayout());
        buscarFrame.setLocationRelativeTo(parentFrame);

        // Crear el panel superior con componentes de búsqueda
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel label = new JLabel("Ingresa el nombre del producto:");
        JTextField productoField = new JTextField(20);
        JButton buscarButton = new JButton("Buscar");
        buscarButton.setBackground(new java.awt.Color(255, 204, 204)); // Cambiar color del botón de búsqueda
        JButton agregarButton = new JButton("Agregar Producto");
        agregarButton.setBackground(new java.awt.Color(255, 204, 204)); // Cambiar color del botón de agregar
        
        // Añadir componentes al panel superior
        panelSuperior.add(label);
        panelSuperior.add(productoField);
        panelSuperior.add(buscarButton);
        panelSuperior.add(agregarButton);
        buscarFrame.add(panelSuperior, BorderLayout.NORTH);
        
        // Crea el modelo de tabla y la tabla
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Bloquea la edición de la tabla
            }
        };
        model.addColumn("Empresa");
        model.addColumn("Producto");
        model.addColumn("Precio");
        model.addColumn("Stock");
        JTable table = new JTable(model);
        configurarTabla(table, model, productos, total); // Pasar model como parámetro
        
        // Añadir la tabla a un JScrollPane y al JFrame
        JScrollPane scrollPane = new JScrollPane(table);
        buscarFrame.add(scrollPane, BorderLayout.CENTER);
        
        // Panel para la imagen
         JPanel panelImagen = new JPanel(new GridBagLayout()); // Usar GridBagLayout para centrar
         panelImagen.setPreferredSize(new Dimension(700, 300)); // Ajustartamaño del panel de imagen
         buscarFrame.add(panelImagen, BorderLayout.SOUTH);
         panelImagen.add(imagenLabel, new GridBagConstraints()); // Añadir imagenLabel centrado


        // Acción del botón buscar
        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String productoBuscado = productoField.getText().trim();
                if (!productoBuscado.isEmpty()) {
                    model.setRowCount(0); // Limpiar la tabla antes de buscar
                    buscarEnInventario(productoBuscado, model);
                }
            }
        });

        // Acción del botón agregar
        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    try {
                        String empresa = model.getValueAt(row, 0).toString();
                        String producto = model.getValueAt(row, 1).toString();
                        String precioStr = model.getValueAt(row, 2).toString();
                        String stockStr = model.getValueAt(row, 3).toString();
                        double precio = Double.parseDouble(precioStr);
                        double stock = Double.parseDouble(stockStr);

                        if (stock > 0) {
                            // Agregar producto al PuntoVenta
                            puntoVenta.agregarProducto(empresa, producto, precio);
                        } else {
                            JOptionPane.showMessageDialog(buscarFrame, "El producto " + producto + " no tiene stock disponible.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(buscarFrame, "Error en la conversión de valores numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        table.getSelectionModel().addListSelectionListener(event -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String producto = model.getValueAt(selectedRow, 1).toString();
                // Actualizar la imagen del producto
                String rutaImagen = productosImgControl.getRutaImagen(producto);
                if (rutaImagen != null) {
                    ImageIcon imagen = new ImageIcon(rutaImagen);
                    Image img = imagen.getImage();
                    Image newImg = img.getScaledInstance(250, 250, java.awt.Image.SCALE_SMOOTH);
                    imagen = new ImageIcon(newImg);
                    imagenLabel.setIcon(imagen);
                    System.out.println("La imagen se está mostrando"); // Mensaje en consola
                } else {
                    imagenLabel.setIcon(null);
                }
            }
        });

        buscarFrame.setVisible(true);
    }

    // Método para buscar productos en el inventario
    private void buscarEnInventario(String productoBuscado, DefaultTableModel model) {
        try {
            FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            if (rowIterator.hasNext()) {
                rowIterator.next(); // Saltar la primera fila (encabezado)
            }

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell empresaCell = row.getCell(0); // Primera columna
                Cell productoCell = row.getCell(1); // Segunda columna
                Cell precioCell = row.getCell(2); // Tercera columna
                Cell stockCell = row.getCell(3); // Cuarta columna

                String empresa = (empresaCell != null && empresaCell.getCellType() == CellType.STRING) ? empresaCell.getStringCellValue() : "";
                String producto = (productoCell != null && productoCell.getCellType() == CellType.STRING) ? productoCell.getStringCellValue() : "";
                double precio = (precioCell != null && precioCell.getCellType() == CellType.NUMERIC) ? precioCell.getNumericCellValue() : 0;
                double stock = (stockCell != null && stockCell.getCellType() == CellType.NUMERIC) ? stockCell.getNumericCellValue() : 0;

                if (producto.toLowerCase().contains(productoBuscado.toLowerCase())) {
                    model.addRow(new Object[]{empresa, producto, precio, stock});
                }
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Método para configurar la tabla con un renderizador personalizado
    private void configurarTabla(JTable table, DefaultTableModel model, List<String> productos, Total total) {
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

                // Cambia color de fondo si la fila está seleccionada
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
                        System.out.println("La imagen se está mostrando"); // Mensaje en consola, solo se usó para comprobación
                    } else {
                        imagenLabel.setIcon(null);
                    }
                }
                return cellComponent;
            }
        };

        // Aplicar el renderizador personalizado a todas las columnas
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        // Crear un renderizador personalizado para el encabezado de las columnas
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setBackground(new java.awt.Color(141, 118, 154));
        headerRenderer.setForeground(java.awt.Color.WHITE);

        // Aplicar el renderizador personalizado al encabezado de todas las columnas
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
        }
    }
}
