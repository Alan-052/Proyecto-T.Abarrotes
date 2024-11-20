package GUI;

import Control.Inventario;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InventarioJ extends JFrame {
    private Inventario inventario;
    private DefaultTableModel model;
    private JTable table;

    public InventarioJ() {
        setTitle("Inventario");
        setSize(1080, 720);
        inventario = new Inventario();
        componentes();
        this.setVisible(true);
        setLocationRelativeTo(null); // Posiciona la ventana en el centro
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Operación que se va a realizar cuando se cierre la ventana
        setJMenuBar(Menu.createMenuBar(this));
    }

    public void componentes() {
        // Crear un panel para contener la tabla
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new java.awt.Color(255, 224, 230));

        // Crear el modelo de tabla no editable
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Deshabilitar la edición de todas las celdas
            }
        };
        table = new JTable(model);

        // Deshabilitar el movimiento de columnas
        table.getTableHeader().setReorderingAllowed(false);

        // Leer datos del archivo Excel y llenar el modelo de la tabla
        inventario.mostrarInventarioEnTabla(model);

        // Personalizar la tabla
        inventario.personalizarTabla(table);

        // Agregar la tabla a un JScrollPane para el desplazamiento
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Crear JComboBox para ordenar el inventario
        String[] opcionesOrden = {"Ordenar por orden alfabético", "Ordenar por precio de mayor a menor", "Ordenar por precio de menor a mayor"};
        JComboBox<String> comboBoxOrden = new JComboBox<>(opcionesOrden);
        comboBoxOrden.addActionListener(e -> {
            switch ((String) comboBoxOrden.getSelectedItem()) {
                case "Ordenar por orden alfabético":
                    inventario.ordenarPorOrdenAlfabetico(model);
                    break;
                case "Ordenar por precio de mayor a menor":
                    inventario.ordenarPorPrecioMayorMenor(model);
                    break;
                case "Ordenar por precio de menor a mayor":
                    inventario.ordenarPorPrecioMenorMayor(model);
                    break;
            }
        });

        // Agregar el JComboBox al panel
        panel.add(comboBoxOrden, BorderLayout.NORTH);

        // Agregar el panel a la ventana
        this.add(panel);
    }

    /*public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InventarioJ());
    }*/
}
