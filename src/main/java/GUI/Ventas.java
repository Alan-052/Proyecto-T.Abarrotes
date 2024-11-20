package GUI;

import Control.VentasControl;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Ventas extends JFrame {
    private JPanel panelCentral;
/////////////////////////////////////ESTA CLASE NO SE USA, ES UNA VERSION PRELIMINAR DE CORTE DE CAJA
    // Constructor de la clase Ventas
    public Ventas() {
        setTitle("Historial de Ventas");
        setSize(1080, 720);
        componentes();
        this.setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setJMenuBar(Menu.createMenuBar(this));
    }

    // Método para inicializar y configurar los componentes de la interfaz
    private void componentes() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new java.awt.Color(230, 230, 250)); // Color de fondo del panel
        panelCentral = new JPanel(new BorderLayout());
        mostrarHistorialVentas();

        panel.add(panelCentral, BorderLayout.CENTER);
        this.add(panel);
    }

    // Método para mostrar el historial de ventas en la tabla
    private void mostrarHistorialVentas() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Fecha y Hora");
        model.addColumn("Monto");

        try (BufferedReader br = new BufferedReader(new FileReader("src/main/java/BD/CC.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                if (parts.length == 2) {
                    String fechaHora = parts[0];
                    String monto = parts[1];
                    model.addRow(new Object[]{fechaHora, monto});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model);
        configurarTabla(table);
        JScrollPane scrollPane = new JScrollPane(table);
        panelCentral.removeAll();
        panelCentral.add(scrollPane, BorderLayout.CENTER);
        panelCentral.revalidate();
        panelCentral.repaint();
    }

    // Método para configurar la apariencia de la tabla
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
}
