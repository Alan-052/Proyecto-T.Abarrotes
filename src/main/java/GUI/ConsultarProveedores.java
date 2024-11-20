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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ConsultarProveedores extends JFrame {
    private JComboBox<String> comboBox; // ComboBox para seleccionar la opción
    private JPanel panelCentral; // Panel principal donde se muestra la tabla

    public ConsultarProveedores() {
        setTitle("Consultar Proveedores"); // Título de la ventana
        setSize(1080, 720); // Tamaño de la ventana
        componentes(); // Inicializa los componentes de la ventana
        this.setVisible(true); // Hace visible la ventana
        setLocationRelativeTo(null); // Centra la ventana en la pantalla
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Define la acción al cerrar la ventana
        setJMenuBar(Menu.createMenuBar(this)); // Agrega la barra de menú
    }

    public void componentes() {
        JPanel panel = new JPanel(new BorderLayout()); // Panel principal con BorderLayout
        JLabel label = new JLabel("Selecciona una distribución:"); // Etiqueta de selección
        comboBox = new JComboBox<>(new String[]{"Todo", "Búsqueda"}); // ComboBox con opciones
        comboBox.addActionListener(new ComboBoxActionListener()); // Añade ActionListener al ComboBox
        JPanel panelSuperior = new JPanel(new FlowLayout()); // Panel superior con FlowLayout
        panelSuperior.add(label); // Agrega la etiqueta al panel superior
        panelSuperior.add(comboBox); // Agrega el ComboBox al panel superior

        panelCentral = new JPanel(new BorderLayout()); // Panel central con BorderLayout
        mostrarTodo(); // Muestra todos los proveedores por defecto

        panel.add(panelSuperior, BorderLayout.NORTH); // Agrega el panel superior al norte del panel principal
        panel.add(panelCentral, BorderLayout.CENTER); // Agrega el panel central al centro del panel principal

        this.add(panel); // Agrega el panel principal a la ventana
    }

    private void mostrarTodo() {
        DefaultTableModel model = new DefaultTableModel() { 
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hace que todas las celdas no sean editables
            }
        }; // Modelo de tabla
        model.addColumn("Proveedor"); // Columna "Proveedor"
        model.addColumn("Cantidad de Productos"); // Columna "Cantidad de Productos"

        Map<String, Integer> proveedores = leerProveedores("src/main/java/BD/Inventario.xlsx"); // Lee los proveedores del archivo Excel
        for (Map.Entry<String, Integer> entry : proveedores.entrySet()) {
            model.addRow(new Object[]{entry.getKey(), entry.getValue()}); // Agrega las filas al modelo de la tabla
        }

        JTable table = new JTable(model); // Crea la tabla con el modelo de datos
        configurarTabla(table); // Configura la tabla
        JScrollPane scrollPane = new JScrollPane(table); // Agrega la tabla a un JScrollPane
        panelCentral.removeAll(); // Limpia el panel central
        panelCentral.add(scrollPane, BorderLayout.CENTER); // Agrega el JScrollPane al panel central
        panelCentral.revalidate(); // Valida el nuevo contenido del panel
        panelCentral.repaint(); // Repinta el panel central
    }

    private void mostrarBusqueda(String proveedorBuscado) {
        DefaultTableModel model = new DefaultTableModel() { 
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer que todas las celdas no sean editables
            }
        }; // Modelo de tabla
        model.addColumn("Proveedor"); // Columna "Proveedor"
        model.addColumn("Cantidad de Productos"); // Columna "Cantidad de Productos"

        Map<String, Integer> proveedores = BusquedaControl.buscarProveedores(proveedorBuscado, "src/main/java/BD/Inventario.xlsx"); // Busca los proveedores en el archivo Excel
        for (Map.Entry<String, Integer> entry : proveedores.entrySet()) {
            model.addRow(new Object[]{entry.getKey(), entry.getValue()}); // Agrega las filas al modelo de la tabla
        }

        JTable table = new JTable(model); // Crea la tabla con el modelo de datos
        configurarTabla(table); // Configura la tabla
        JScrollPane scrollPane = new JScrollPane(table); // Agrega la tabla a un JScrollPane
        panelCentral.removeAll(); // Limpia el panel central
        panelCentral.add(scrollPane, BorderLayout.CENTER); // Agrega el JScrollPane al panel central
        panelCentral.revalidate(); // Valida el nuevo contenido del panel
        panelCentral.repaint(); // Repinta el panel central
    }

    // Método para configurar la tabla con los datos de proveedores
    private void configurarTabla(JTable table) {
        // Deshabilitar el reordenamiento de columnas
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
                // Cambiar el color de fondo si la fila está seleccionada
                if (isSelected) {
                    cellComponent.setBackground(new java.awt.Color(144, 238, 144));
                }
                return cellComponent;
            }
        };

        // Aplicar el renderizador personalizado a todas las columnas de la tabla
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

    // Método para leer los datos de proveedores desde un archivo Excel
    public Map<String, Integer> leerProveedores(String rutaArchivo) {
        Map<String, Integer> proveedores = new HashMap<>();
        try {
            FileInputStream file = new FileInputStream(new File(rutaArchivo));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            if (rowIterator.hasNext()) { // Saltar la primera fila (encabezado)
                rowIterator.next();
            }

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell cell = row.getCell(0);
                if (cell != null) {
                    String proveedor;
                    if (cell.getCellType() == CellType.STRING) {
                        proveedor = cell.getStringCellValue();
                    } else if (cell.getCellType() == CellType.NUMERIC) {
                        proveedor = String.valueOf(cell.getNumericCellValue());
                    } else {
                        proveedor = "";
                    }
                    proveedores.put(proveedor, proveedores.getOrDefault(proveedor, 0) + 1);
                }
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return proveedores;
    }

    // Clase interna para manejar las acciones del JComboBox
    private class ComboBoxActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (comboBox.getSelectedItem().equals("Todo")) {
                mostrarTodo();
            } else if (comboBox.getSelectedItem().equals("Búsqueda")) {
                String proveedor = JOptionPane.showInputDialog("Ingresa el nombre del proveedor:");
                if (proveedor != null && !proveedor.trim().isEmpty()) {
                    mostrarBusqueda(proveedor);
                }
            }
        }
    }

   /* public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConsultarProveedores());
    }*/
}
