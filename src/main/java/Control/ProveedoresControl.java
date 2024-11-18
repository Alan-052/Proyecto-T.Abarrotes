package Control;

import javax.swing.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ProveedoresControl {

    private Map<String, Integer> proveedores;

    // Constructor de la clase ProveedoresControl
    public ProveedoresControl() {
        proveedores = new HashMap<>();
        cargarProveedores("src/main/java/BD/Proveedores.txt");
    }

    // Método para cargar los proveedores desde un archivo de texto, e
    private void cargarProveedores(String rutaArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String proveedor = parts[0];
                    int cantidadProductos = Integer.parseInt(parts[1]);
                    proveedores.put(proveedor, cantidadProductos);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Método para obtener los proveedores
    public Map<String, Integer> getProveedores() {
        return proveedores;
    }

    // Método para agregar un nuevo proveedor y guardarlo en el archivo de texto
    public void agregarProveedor(String proveedor, int cantidadProductos, JFrame frame) {
        if (proveedores.containsKey(proveedor)) {
            JOptionPane.showMessageDialog(frame, "El proveedor ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        proveedores.put(proveedor, cantidadProductos);
        guardarProveedores("src/main/java/BD/Proveedores.txt");

        JOptionPane.showMessageDialog(frame, "Proveedor agregado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    // Método para guardar los proveedores en un archivo de texto
    private void guardarProveedores(String rutaArchivo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (Map.Entry<String, Integer> entry : proveedores.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
