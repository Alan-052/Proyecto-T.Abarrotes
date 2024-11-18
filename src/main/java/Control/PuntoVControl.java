package Control;

import Control.Inventario;
import Control.PDFControl;
import Control.Producto;
import Control.Total;
import Control.VentasControl;
import GUI.PuntoVenta;
import java.awt.BorderLayout;
import javax.swing.*;
import java.time.LocalDateTime;
import java.util.List;

public class PuntoVControl {
    private PuntoVenta puntoVenta;
    private Inventario inventario;
    private Total total;
    private List<String> productos;
    private JTextArea textArea;
    private JTextArea totalTextArea;
    private LocalDateTime fechaCompra; // Agregar variable para almacenar la fecha de compra

    // Constructor
    public PuntoVControl(PuntoVenta puntoVenta, Inventario inventario, Total total, List<String> productos, JTextArea textArea, JTextArea totalTextArea) {
        this.puntoVenta = puntoVenta;
        this.inventario = inventario;
        this.total = total;
        this.productos = productos;
        this.textArea = textArea;
        this.totalTextArea = totalTextArea;
    }

    // Método para buscar automáticamente un producto, estos metodos ya no se usan(los de codigobarras)->mejoras a futuro,usar estos metodos
    public void buscarProductoAutomatico() {
        VentasControl ventasControl = new VentasControl();
        String codigoBarra = ventasControl.escanearCodigoBarra();
        if (codigoBarra != null) {
           // procesarCodigoBarra(codigoBarra);
        }
    }

    /* Método para procesar el código de barras y actualizar la lista de productos
    public void procesarCodigoBarra(String codigoBarra) {
        Producto producto = inventario.getProductoPorCodigoBarra(codigoBarra);
        if (producto != null) {
            if (producto.getStock().getCantidad() > 0) {
                textArea.append(producto.getNombre() + " - $" + producto.getPrecio() + "\n");
                productos.add(producto.getNombre() + " - $" + producto.getPrecio());
                total.setValue(total.getValue() + producto.getPrecio());
                actualizarTotal();
            } else {
                JOptionPane.showMessageDialog(puntoVenta, "El producto " + producto.getNombre() + " no tiene stock disponible.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(puntoVenta, "Producto no encontrado para el código de barras: " + codigoBarra);
        }
    }*/

    // Método para actualizar el total en la interfaz
    public void actualizarTotal() {
        totalTextArea.setText("Total: $" + total.getValue());
        System.out.println("Total (método): $" + total.getValue());
        System.out.println("Total (JTextArea): " + totalTextArea.getText());
    }

    // Método para actualizar el total basado en los productos en el textArea
    public void actualizarTotalDesdeTextArea() {
        double nuevoTotal = 0.0;
        for (String linea : textArea.getText().split("\n")) {
            if (!linea.trim().isEmpty()) {
                String precioStr = linea.substring(linea.lastIndexOf('$') + 1);
                try {
                    nuevoTotal += Double.parseDouble(precioStr);
                } catch (NumberFormatException e) {
                    // Ignorar errores de conversión
                }
            }
        }
        total.setValue(nuevoTotal);
        actualizarTotal();
    }

    // Método para confirmar la compra y actualizar el inventario
    public void confirmarCompra() {
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(puntoVenta, "No hay productos en la lista para confirmar.");
            return;
        }

        String carpetaDestino = "src/main/java/Notas_De_Venta";

        fechaCompra = LocalDateTime.now(); // Obtener la fecha actual

        PDFControl pdfControl = new PDFControl();
        pdfControl.generarPDF(productos, total.getValue(), carpetaDestino, fechaCompra); // Pasar la fecha a PDFControl
        JOptionPane.showMessageDialog(puntoVenta, "Compra confirmada. PDF generado.");

        VentasControl.registrarVenta(total.getValue());

        boolean error = false;

        // Procesa cada producto en la lista de productos para actualizar el inventario
        for (String productoStr : productos) {
            try {
                String[] partesProducto = productoStr.split(" - ");
                if (partesProducto.length < 3) {  // Verificar que partesProducto tiene al menos 3 partes
                    JOptionPane.showMessageDialog(puntoVenta, "Formato de producto inválido: " + productoStr, "Error", JOptionPane.ERROR_MESSAGE);
                    error = true;
                    break;
                }

                String nombreProducto = partesProducto[1].trim();  // El nombre del producto está en la segunda columna (índice 1)
                double precioProducto = Double.parseDouble(partesProducto[2].replace("$", "").trim());  // El precio está en la tercera columna (índice 2)

                Producto producto = inventario.getProductoPorNombreYPrecio(nombreProducto, precioProducto);
                if (producto != null) {
                    inventario.actualizarStock(nombreProducto, precioProducto, 1);
                } else {
                    JOptionPane.showMessageDialog(puntoVenta, "No se encontró el producto en el inventario: " + nombreProducto);
                    error = true;
                    break;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(puntoVenta, "Error en la conversión de valores numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
                break;
            }
        }

        if (!error) {
            String cantidadPagadaStr = JOptionPane.showInputDialog(puntoVenta, "Ingrese la cantidad pagada:");
            if (cantidadPagadaStr != null) {
                try {
                    double cantidadPagada = Double.parseDouble(cantidadPagadaStr);
                    double cambio = cantidadPagada - total.getValue();

                    JFrame cambioFrame = new JFrame("Cambio");
                    cambioFrame.setSize(300, 200);
                    cambioFrame.setLayout(new BorderLayout());
                    cambioFrame.setLocationRelativeTo(puntoVenta);

                    JLabel cambioLabel = new JLabel("Cambio:");
                    cambioLabel.setFont(new java.awt.Font("Verdana", java.awt.Font.PLAIN, 18));
                    JTextArea cambioArea = new JTextArea("$" + cambio);
                    cambioArea.setFont(new java.awt.Font("Verdana", java.awt.Font.PLAIN, 24));
                    cambioArea.setEditable(false);

                    cambioFrame.add(cambioLabel, BorderLayout.NORTH);
                    cambioFrame.add(cambioArea, BorderLayout.CENTER);

                    cambioFrame.setVisible(true);
                    actualizarTotal();
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(puntoVenta, "Cantidad inválida. Por favor, ingrese un número válido.");
                }
            }
        }
    }
}
