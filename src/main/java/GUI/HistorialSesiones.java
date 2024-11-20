package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class HistorialSesiones extends JFrame {
    private JPanel mainPanel, panelTable;
    private JTable table;
    private DefaultTableModel tableModel;

    public HistorialSesiones() {
        setTitle("Historial de Sesiones");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setJMenuBar(Menu.createMenuBar(this)); // Añadir el menú
        initComponents();
        this.setVisible(true);
    }

    private void initComponents() {
        mainPanel = new JPanel(new BorderLayout());

        // Table for displaying data
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Nombre de Usuario");
        tableModel.addColumn("Tipo de Evento");
        tableModel.addColumn("Timestamp");
        table = new JTable(tableModel);
        table.setDefaultEditor(Object.class, null); // Disable editing

        // Customize table colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (row % 2 == 0) {
                    cellComponent.setBackground(new java.awt.Color(230, 230, 250)); // Color de fondo para filas pares
                } else {
                    cellComponent.setBackground(new java.awt.Color(255, 255, 255)); // Color de fondo para filas impares
                }

                // Cambiar color de fondo si la fila está seleccionada
                if (isSelected) {
                    cellComponent.setBackground(new java.awt.Color(144, 238, 144));
                }

                return cellComponent;
            }
        });

        // Customize header colors
        JTableHeader header = table.getTableHeader();
        header.setBackground(new java.awt.Color(141, 118, 154));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 14));

        panelTable = new JPanel(new BorderLayout());
        panelTable.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(panelTable, BorderLayout.CENTER);

        // Fill the table with session records, llena la tabla con las sesiones del .txt
        fillTableWithSessionRecords();

        this.add(mainPanel);
    }

    private void fillTableWithSessionRecords() {
        tableModel.setRowCount(0); 
        File file = new File("src/main/java/BD/sesiones.txt");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(" ");
                    if (parts.length >= 3) {
                        String usuario = parts[0];
                        String tipoEvento = parts[1];
                        String timestamp = String.join(" ", parts[2], parts[3]);
                        tableModel.addRow(new Object[]{usuario, tipoEvento, timestamp});
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "No hay registros de sesión disponibles.");
        }
    }

   /* public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HistorialSesiones());
    }*/
}
