package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import com.toedter.calendar.JCalendar;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CorteCaja extends JFrame {
    private JPanel mainPanel, panelTable, panelCalendars, panelControls;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> comboBox;
    private JCalendar calendarInicio, calendarFin;
    private JLabel labelInicio, labelFin, labelCalendarioInicio, labelCalendarioFin;

    public CorteCaja() {
        setTitle("Corte de Caja");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setJMenuBar(Menu.createMenuBar(this)); // Añadir el menú
        initComponents();
        this.setVisible(true);
    }

    private void initComponents() {
        mainPanel = new JPanel(new BorderLayout());

        // Panel para controles (ComboBox y Labels)
        panelControls = new JPanel(new BorderLayout());

        // ComboBox 
        comboBox = new JComboBox<>(new String[]{"Mostrar todas las ventas", "Filtrar por fecha", "Filtrar por rango de fechas"});
        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboBox.getSelectedItem().equals("Filtrar por fecha")) {
                    calendarInicio.setVisible(true);
                    calendarFin.setVisible(false);
                    labelInicio.setVisible(true);
                    labelFin.setVisible(false);
                    panelCalendars.setVisible(true);
                } else if (comboBox.getSelectedItem().equals("Filtrar por rango de fechas")) {
                    calendarInicio.setVisible(true);
                    calendarFin.setVisible(true);
                    labelInicio.setVisible(true);
                    labelFin.setVisible(true);
                    panelCalendars.setVisible(true);
                } else {
                    panelCalendars.setVisible(false);
                    fillTableWithSales(new Date(), new Date());
                }
            }
        });

        // Labels que indicam la fecha 
        labelInicio = new JLabel("Fecha de inicio:");
        labelFin = new JLabel("Fecha de fin:");
        labelInicio.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        labelFin.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        labelInicio.setVisible(false);
        labelFin.setVisible(false);

        // Calendar labels
        labelCalendarioInicio = new JLabel("Calendario de Inicio");
        labelCalendarioInicio.setHorizontalAlignment(JLabel.CENTER);
        labelCalendarioInicio.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        labelCalendarioInicio.setBackground(new java.awt.Color(255, 224, 230));
        labelCalendarioInicio.setPreferredSize(new Dimension(0, 20)); 
        
        labelCalendarioFin = new JLabel("Calendario de Fin");
        labelCalendarioFin.setHorizontalAlignment(JLabel.CENTER);
        labelCalendarioFin.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        labelCalendarioFin.setPreferredSize(new Dimension(0, 20)); 

        // Calendars for selecting date and date range
        calendarInicio = new JCalendar();
        calendarInicio.setVisible(false);
        calendarInicio.addPropertyChangeListener("calendar", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                if (comboBox.getSelectedItem().equals("Filtrar por fecha")) {
                    fillTableWithSales(calendarInicio.getDate(), calendarInicio.getDate());
                } else if (comboBox.getSelectedItem().equals("Filtrar por rango de fechas")) {
                    fillTableWithSales(calendarInicio.getDate(), calendarFin.getDate());
                }
            }
        });

        calendarFin = new JCalendar();
        calendarFin.setVisible(false);
        calendarFin.addPropertyChangeListener("calendar", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                if (comboBox.getSelectedItem().equals("Filtrar por rango de fechas")) {
                    fillTableWithSales(calendarInicio.getDate(), calendarFin.getDate());
                }
            }
        });

        panelControls.add(comboBox, BorderLayout.NORTH);
        panelControls.add(labelInicio, BorderLayout.WEST);
        panelControls.add(labelFin, BorderLayout.EAST);

        panelCalendars = new JPanel(new GridLayout(1, 2)); // Solo una fila para los calendarios
        panelCalendars.add(calendarInicio);
        panelCalendars.add(calendarFin);
        panelCalendars.setVisible(false);

        
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Fecha");
        tableModel.addColumn("Monto");
        table = new JTable(tableModel);
        table.setDefaultEditor(Object.class, null); // Disable editing

       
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

       
        JTableHeader header = table.getTableHeader();
        header.setBackground(new java.awt.Color(141, 118, 154));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 14));

        panelTable = new JPanel(new BorderLayout());
        panelTable.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(panelTable, BorderLayout.CENTER);

        mainPanel.add(panelControls, BorderLayout.NORTH);
        mainPanel.add(panelCalendars, BorderLayout.SOUTH);

      
        fillTableWithSales(new Date(), new Date());

        this.add(mainPanel);
    }

    private void fillTableWithSales(Date dateInicio, Date dateFin) {
        tableModel.setRowCount(0); // Clear the table
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String startDate = sdf.format(dateInicio);
        String endDate = sdf.format(dateFin);

        File file = new File("src/main/java/BD/CC.txt");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                double totalAmount = 0;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(" ");
                    if (parts.length == 2) {
                        String saleDate = parts[0];
                        String saleAmountStr = parts[1];
                        double saleAmount = Double.parseDouble(saleAmountStr.replace("$", ""));

                        if ((comboBox.getSelectedItem().equals("Mostrar todas las ventas")) ||
                            (saleDate.compareTo(startDate) >= 0 && saleDate.compareTo(endDate) <= 0)) {
                            tableModel.addRow(new Object[]{saleDate, saleAmountStr});
                            totalAmount += saleAmount;
                        }
                    }
                }
                // Añade total al final
                tableModel.addRow(new Object[]{"Total", "$" + totalAmount});
                if ((comboBox.getSelectedItem().equals("Filtrar por fecha") || comboBox.getSelectedItem().equals("Filtrar por rango de fechas")) &&
                    tableModel.getRowCount() == 1) {
                    JOptionPane.showMessageDialog(this, "No hay registros para el rango seleccionado.");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "El archivo de registros no existe.");
        }
    }

    /*public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CorteCaja());
    }¨*/
}
