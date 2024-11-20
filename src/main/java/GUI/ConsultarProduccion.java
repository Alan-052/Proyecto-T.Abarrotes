package GUI;

import Control.BusquedaControl;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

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

public class ConsultarProduccion extends JFrame {
    private JComboBox<String> comboBox;
    private JPanel panelCentral;

    public ConsultarProduccion() {
        setTitle("Consultar Producción");
        setSize(1080, 720);
        componentes();
        this.setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setJMenuBar(Menu.createMenuBar(this));
    }

    public void componentes() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Selecciona una opción:");
        comboBox = new JComboBox<>(new String[]{"Mostrar todo", "Búsqueda"});
        comboBox.addActionListener(new ComboBoxActionListener());
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSuperior.add(label);
        panelSuperior.add(comboBox);

        panelCentral = new JPanel(new BorderLayout());
        mostrarTodo();

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(panelCentral, BorderLayout.CENTER);

        this.add(panel);
    }

    private void mostrarTodo() {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hace que todas las celdas no sean editables
            }
        };
        model.addColumn("Producto");
        model.addColumn("Precio");
        model.addColumn("Stock");

        leerDatosExcel("src/main/java/BD/Inventario.xlsx", model);

        JTable table = new JTable(model);
        configurarTabla(table); // Configura la tabla con los nuevos colores y formatos
        JScrollPane scrollPane = new JScrollPane(table);
        panelCentral.removeAll();
        panelCentral.add(scrollPane, BorderLayout.CENTER);
        panelCentral.revalidate();
        panelCentral.repaint();
    }

    private void mostrarBusqueda(String productoBuscado) {
        // Crea un modelo de tabla personalizado que no sea editable
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer que todas las celdas no sean editables
            }
        };

        // Obtiene el modelo original desde el método de búsqueda
        DefaultTableModel originalModel = BusquedaControl.buscarProductos(productoBuscado, "src/main/java/BD/Inventario.xlsx");

        // Configura las columnas del modelo personalizado
        for (int i = 0; i < originalModel.getColumnCount(); i++) {
            model.addColumn(originalModel.getColumnName(i));
        }

        // Copia filas del modelo original al modelo personalizado
        for (int i = 0; i < originalModel.getRowCount(); i++) {
            Object[] rowData = new Object[originalModel.getColumnCount()];
            for (int j = 0; j < originalModel.getColumnCount(); j++) {
                rowData[j] = originalModel.getValueAt(i, j);
            }
            model.addRow(rowData);
        }

        JTable table = new JTable(model);
        configurarTabla(table); // Configura la tabla con los nuevos colores y formatos
        JScrollPane scrollPane = new JScrollPane(table);
        panelCentral.removeAll();
        panelCentral.add(scrollPane, BorderLayout.CENTER);
        panelCentral.revalidate();
        panelCentral.repaint();
    }

    private void leerDatosExcel(String rutaArchivo, DefaultTableModel model) {
        try {
            FileInputStream file = new FileInputStream(new File(rutaArchivo));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            if (rowIterator.hasNext()) { // Salta la primera fila (encabezado)
                rowIterator.next();
            }

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell productoCell = row.getCell(1); // Segunda columna
                Cell precioCell = row.getCell(2); // Tercera columna
                Cell stockCell = row.getCell(3); // Cuarta columna
                
                String producto = (productoCell != null && productoCell.getCellType() == CellType.STRING) ? productoCell.getStringCellValue() : "";
                double precio = (precioCell != null && precioCell.getCellType() == CellType.NUMERIC) ? precioCell.getNumericCellValue() : 0;
                double stock = (stockCell != null && stockCell.getCellType() == CellType.NUMERIC) ? stockCell.getNumericCellValue() : 0;
                
                model.addRow(new Object[]{producto, precio, stock});
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void configurarTabla(JTable table) {
        table.getTableHeader().setReorderingAllowed(false);

        // Crear un renderizador personalizado para las celdas
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                // Cambiar el color de fondo para filas pares
                if (row % 2 == 0) {
                    cellComponent.setBackground(new java.awt.Color(230, 230, 250));
                } else {
                    cellComponent.setBackground(new java.awt.Color(255, 255, 255));
                }
                // Cambia el color de fondo si la fila está seleccionada
                if (isSelected) {
                    cellComponent.setBackground(new java.awt.Color(144, 238, 144));
                }
                return cellComponent;
            }
        };

        // Aplica el renderizador personalizado a todas las columnas de la tabla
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

    private class ComboBoxActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (comboBox.getSelectedItem().equals("Mostrar todo")) {
                mostrarTodo();
            } else if (comboBox.getSelectedItem().equals("Búsqueda")) {
                String producto = JOptionPane.showInputDialog("Ingresa el nombre del producto:");
                if (producto != null && !producto.trim().isEmpty()) {
                    mostrarBusqueda(producto);
                }
            }
        }
    }

    /*public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConsultarProduccion());
    }*/
}
