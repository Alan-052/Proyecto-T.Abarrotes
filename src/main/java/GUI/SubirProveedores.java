package GUI;

import Control.ProveedoresControl;
import Control.ProductosImgControl;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class SubirProveedores extends JFrame {
    private JTextField proveedorField, productoField, precioField, stockField;
    private JPanel panelCentral;
    private JLabel imagenLabel;
    private String imagenRuta;
    private ProveedoresControl proveedoresControl;
    private ProductosImgControl productosImgControl;

    public SubirProveedores() {
        setTitle("Subir Proveedores");
        setSize(1080, 720);
        proveedoresControl = new ProveedoresControl();
        productosImgControl = new ProductosImgControl();
        componentes();
        this.setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        setJMenuBar(Menu.createMenuBar(this));
    }

    public void componentes() {
        panelCentral = new JPanel();
        panelCentral.setLayout(new GridBagLayout());
        panelCentral.setBackground(new java.awt.Color(255, 224, 230));
        GridBagConstraints c = new GridBagConstraints();
        
        JLabel text1 = new JLabel("Agrega un proveedor");
        text1.setFont(new java.awt.Font("Lucida Sans", 0, 18));
        
        JLabel proveedorLabel = new JLabel("Nombre del nuevo proveedor:");
        proveedorLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        proveedorField = new JTextField(20);

        JLabel productoLabel = new JLabel("Producto:");
        productoLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        productoField = new JTextField(20);

        JLabel precioLabel = new JLabel("Precio:");
        precioLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        precioField = new JTextField(20);

        JLabel stockLabel = new JLabel("Stock:");
        stockLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        stockField = new JTextField(20);

        imagenLabel = new JLabel();
        
        JButton guardarButton = new JButton("Guardar");
        guardarButton.setBackground(new java.awt.Color(255, 204, 204));
        guardarButton.setFont(new java.awt.Font("Lucida Sans", 0, 14));
        guardarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarProveedor();
            }
        });

        c.insets = new Insets(10, 10, 10, 10);
        c.gridx = 0;
        c.gridy = 0;
        c.anchor = GridBagConstraints.WEST; // Alinea las etiquetas a la izquierda
        panelCentral.add(text1, c);

        c.gridy++;
        c.gridx = 0;
        panelCentral.add(proveedorLabel, c);
        c.gridx = 1;
        panelCentral.add(proveedorField, c);

        c.gridy++;
        c.gridx = 0;
        panelCentral.add(productoLabel, c);
        c.gridx = 1;
        panelCentral.add(productoField, c);

        c.gridy++;
        c.gridx = 0;
        panelCentral.add(precioLabel, c);
        c.gridx = 1;
        panelCentral.add(precioField, c);

        c.gridy++;
        c.gridx = 0;
        panelCentral.add(stockLabel, c);
        c.gridx = 1;
        panelCentral.add(stockField, c);

        c.gridy++;
        c.gridx = 0;
        c.gridwidth = 2;
        panelCentral.add(imagenLabel, c);

        c.gridy++;
        panelCentral.add(guardarButton, c);

        this.add(panelCentral);
    }

    private void agregarProveedor() {
        String proveedor = proveedorField.getText();
        String producto = productoField.getText();
        String precio = precioField.getText();
        String stock = stockField.getText();

        if (proveedor.isEmpty() || producto.isEmpty() || precio.isEmpty() || stock.isEmpty()) {
            JOptionPane.showMessageDialog(panelCentral, "Todos los campos son obligatorios, es importante agregar al menos un producto.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(panelCentral, "¿Seguro que deseas agregar el proveedor \"" + proveedor + "\" con el producto \"" + producto + "\" al inventario?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
                XSSFWorkbook workbook = new XSSFWorkbook(file);
                XSSFSheet sheet = workbook.getSheetAt(0);
                int lastRowNum = sheet.getLastRowNum();

                Row row = sheet.createRow(lastRowNum + 1);
                row.createCell(0).setCellValue(proveedor);
                row.createCell(1).setCellValue(producto);
                row.createCell(2).setCellValue(Double.parseDouble(precio));
                row.createCell(3).setCellValue(Double.parseDouble(stock));

                file.close();
                FileOutputStream outFile = new FileOutputStream(new File("src/main/java/BD/Inventario.xlsx"));
                workbook.write(outFile);
                outFile.close();

                proveedoresControl.agregarProveedor(proveedor, 1, this);

                JOptionPane.showMessageDialog(panelCentral, "Proveedor y producto agregados exitosamente al inventario.");
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(panelCentral, "Error al agregar el proveedor y producto al inventario.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /*public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SubirProveedores());
    }*/
}
