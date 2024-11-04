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
    private JComboBox<String> comboBox;
    private JPanel panelCentral;

    public ConsultarProveedores() {
        setTitle("Consultar Proveedores");
        setSize(1080, 720);
        componentes();
        this.setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setJMenuBar(Menu.createMenuBar(this));
    }

    public void componentes() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Selecciona una distribución:");
        comboBox = new JComboBox<>(new String[]{"Todo", "Búsqueda"});
        comboBox.addActionListener(new ComboBoxActionListener());
        JPanel panelSuperior = new JPanel(new FlowLayout());
        panelSuperior.add(label);
        panelSuperior.add(comboBox);

        panelCentral = new JPanel(new BorderLayout());
        mostrarTodo();

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(panelCentral, BorderLayout.CENTER);

        this.add(panel);
    }

    private void mostrarTodo() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Proveedor");
        model.addColumn("Cantidad de Productos");

        Map<String, Integer> proveedores = leerProveedores("src/main/java/BD/Inventario.xlsx");
        for (Map.Entry<String, Integer> entry : proveedores.entrySet()) {
            model.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }

        JTable table = new JTable(model);
        configurarTabla(table);
        JScrollPane scrollPane = new JScrollPane(table);
        panelCentral.removeAll();
        panelCentral.add(scrollPane, BorderLayout.CENTER);
        panelCentral.revalidate();
        panelCentral.repaint();
    }

    private void mostrarBusqueda(String proveedorBuscado) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Proveedor");
        model.addColumn("Cantidad de Productos");

        Map<String, Integer> proveedores = BusquedaControl.buscarProveedores(proveedorBuscado, "src/main/java/BD/Inventario.xlsx");
        for (Map.Entry<String, Integer> entry : proveedores.entrySet()) {
            model.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }

        JTable table = new JTable(model);
        configurarTabla(table);
        JScrollPane scrollPane = new JScrollPane(table);
        panelCentral.removeAll();
        panelCentral.add(scrollPane, BorderLayout.CENTER);
        panelCentral.revalidate();
        panelCentral.repaint();
    }

    private void configurarTabla(JTable table) {
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (row % 2 == 0) {
                    cellComponent.setBackground(new java.awt.Color(230, 230, 250));
                } else {
                    cellComponent.setBackground(new java.awt.Color(255, 255, 255));
                }
                if (isSelected) {
                    cellComponent.setBackground(new java.awt.Color(144, 238, 144));
                }
                return cellComponent;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setBackground(new java.awt.Color(141, 118, 154));
        headerRenderer.setForeground(java.awt.Color.WHITE);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
        }
    }

    public Map<String, Integer> leerProveedores(String rutaArchivo) {
        Map<String, Integer> proveedores = new HashMap<>();
        try {
            FileInputStream file = new FileInputStream(new File(rutaArchivo));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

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

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new ConsultarProveedores());
}
}