package Control;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class SubirProductosControl {
    
    public static void agregarProducto(JComboBox<String> empresaComboBox, JTextField productoField, JTextField precioField, JTextField stockField, JPanel panelCentral) {
        String empresa = (String) empresaComboBox.getSelectedItem();
        String producto = productoField.getText();
        String precio = precioField.getText();
        String stock = stockField.getText();

        int confirm = JOptionPane.showConfirmDialog(panelCentral, "¿Seguro que deseas agregar el producto \"" + producto + "\" al inventario?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
                XSSFWorkbook workbook = new XSSFWorkbook(file);
                XSSFSheet sheet = workbook.getSheetAt(0);
                int lastRowNum = sheet.getLastRowNum();

                Row row = sheet.createRow(lastRowNum + 1);
                row.createCell(0).setCellValue(empresa);
                row.createCell(1).setCellValue(producto);
                row.createCell(2).setCellValue(Double.parseDouble(precio));
                row.createCell(3).setCellValue(Double.parseDouble(stock));

                file.close();
                FileOutputStream outFile = new FileOutputStream(new File("src/main/java/BD/Inventario.xlsx"));
                workbook.write(outFile);
                outFile.close();

                JOptionPane.showMessageDialog(panelCentral, "Producto agregado exitosamente al inventario.");
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(panelCentral, "Error al agregar el producto al inventario.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static String[] obtenerEmpresasExistentes() {
        ArrayList<String> empresas = new ArrayList<>();
        try {
            FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            if (rowIterator.hasNext()) { // Salta la primera fila (encabezado)
                rowIterator.next();
            }

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell cell = row.getCell(0); // Leer la primera columna
                if (cell != null && cell.getCellType() == CellType.STRING) {
                    String empresa = cell.getStringCellValue();
                    if (!empresas.contains(empresa)) {
                        empresas.add(empresa); // Añade empresa a la lista si no está ya añadida
                    }
                }
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return empresas.toArray(new String[0]);
    }

    public static void buscarProductoExistente(JPanel parentPanel) {
        JFrame buscarFrame = new JFrame("Buscar Producto Existente");
        buscarFrame.setSize(700, 500); // Tamaño de la ventana ajustado
        buscarFrame.setLayout(new BorderLayout());
        buscarFrame.setLocationRelativeTo(parentPanel);

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel label = new JLabel("Ingresa el nombre del producto:");
        JTextField productoField = new JTextField(20);
        JButton buscarButton = new JButton("Buscar");
        JButton guardarButton = new JButton("Guardar Cambios");

        panelSuperior.add(label);
        panelSuperior.add(productoField);
        panelSuperior.add(buscarButton);

        buscarFrame.add(panelSuperior, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2 || column == 3; // Hacer las columnas de precio y stock editables
            }
        };
        model.addColumn("Producto");
        model.addColumn("Precio");
        model.addColumn("Stock");
        JTable table = new JTable(model);
        configurarTabla(table);

        JScrollPane scrollPane = new JScrollPane(table);
        buscarFrame.add(scrollPane, BorderLayout.CENTER);
        buscarFrame.add(guardarButton, BorderLayout.SOUTH);

        buscarButton.addActionListener(e -> {
            String productoBuscado = productoField.getText().trim();
            if (!productoBuscado.isEmpty()) {
                model.setRowCount(0); // Limpiar la tabla antes de buscar
                buscarEnInventario(productoBuscado, model);
            }
        });

        guardarButton.addActionListener(e -> {
            try {
                guardarCambiosInventario(model);
                JOptionPane.showMessageDialog(buscarFrame, "Cambios guardados exitosamente en el inventario.");
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(buscarFrame, "Error al guardar los cambios en el inventario.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        buscarFrame.setVisible(true);
    }

    public static void agregarProductoNuevo(JPanel parentPanel) { //esta es una ventana que se abre al usar el combobox
        JFrame agregarFrame = new JFrame("Agregar Producto Nuevo");
        agregarFrame.setSize(700, 500); // Tamaño de la ventana ajustado
        agregarFrame.setLayout(new BorderLayout());
        agregarFrame.setLocationRelativeTo(parentPanel);

        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new GridBagLayout());
        panelCentral.setBackground(new java.awt.Color(255, 224, 230));
        GridBagConstraints c = new GridBagConstraints();

        JLabel empresaLabel = new JLabel("Nombre de la empresa:", JLabel.CENTER);
        empresaLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        JComboBox<String> empresaField = new JComboBox<>(obtenerEmpresasExistentes());
        
        JLabel productoLabel = new JLabel("Producto:", JLabel.CENTER);
        productoLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        JTextField productoField = new JTextField(20);

        JLabel precioLabel = new JLabel("Precio:", JLabel.CENTER);
        precioLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        JTextField precioField = new JTextField(20);

        JLabel stockLabel = new JLabel("Stock:", JLabel.CENTER);
        stockLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        JTextField stockField = new JTextField(20);

        JButton guardarButton = new JButton("Guardar");
        guardarButton.setBackground(new java.awt.Color(255, 204, 204));
        guardarButton.setFont(new java.awt.Font("Lucida Sans", 0, 14));
        guardarButton.addActionListener(e -> {
            agregarProducto(empresaField, productoField, precioField, stockField, panelCentral);
        });

        c.insets = new Insets(10, 10, 10, 10);
        c.anchor = GridBagConstraints.WEST; // Alinea los componentes a la izquierda

        c.gridx = 0;
        c.gridy = 0;
        panelCentral.add(empresaLabel, c);
        c.gridx = 1;
        panelCentral.add(empresaField, c);

        c.gridx = 0;
        c.gridy = 1;
        panelCentral.add(productoLabel, c);
        c.gridx = 1;
        panelCentral.add(productoField, c);

        c.gridx = 0;
        c.gridy = 2;
        panelCentral.add(precioLabel, c);
        c.gridx = 1;
        panelCentral.add(precioField, c);

        c.gridx = 0;
        c.gridy = 3;
        panelCentral.add(stockLabel, c);
        c.gridx = 1;
        panelCentral.add(stockField, c);

        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        panelCentral.add(guardarButton, c);

        agregarFrame.add(panelCentral);
        agregarFrame.setVisible(true);
    }

    private static void configurarTabla(JTable table) {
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

    private static void buscarEnInventario(String productoBuscado, DefaultTableModel model) {
        try {
            FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            if (rowIterator.hasNext()) {
                rowIterator.next(); // Salta la primera fila (encabezado)
            }

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell productoCell = row.getCell(1); // Segunda columna
                Cell precioCell = row.getCell(2); // Tercera columna
                Cell stockCell = row.getCell(3); // Cuarta columna
                
                String producto = (productoCell != null && productoCell.getCellType() == CellType.STRING) ? productoCell.getStringCellValue() : "";
                double precio = (precioCell != null && precioCell.getCellType() == CellType.NUMERIC) ? precioCell.getNumericCellValue() : 0;
                double stock = (stockCell != null && stockCell.getCellType() == CellType.NUMERIC) ? stockCell.getNumericCellValue() : 0;
                
                if (producto.toLowerCase().contains(productoBuscado.toLowerCase())) {
                    model.addRow(new Object[]{producto, precio, stock});
                }
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void guardarCambiosInventario(DefaultTableModel model) throws IOException {
        FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheetAt(0);

        for (int i = 0; i < model.getRowCount(); i++) {
            String producto = (String) model.getValueAt(i, 0);
            double precio = Double.parseDouble(model.getValueAt(i, 1).toString());
            double stock = Double.parseDouble(model.getValueAt(i, 2).toString());

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Salta encabezado
                Cell productoCell = row.getCell(1); // Segunda columna
                if (productoCell != null && productoCell.getCellType() == CellType.STRING && productoCell.getStringCellValue().equals(producto)) {
                    row.getCell(2).setCellValue(precio); // Actualizar precio
                    row.getCell(3).setCellValue(stock); // Actualizar stock
                    break;
                }
            }
        }

        file.close();
        FileOutputStream outFile = new FileOutputStream(new File("src/main/java/BD/Inventario.xlsx"));
        workbook.write(outFile);
        outFile.close();
        workbook.close();
    }
}

