package Control;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;

public class ProductosImgControl {
    private Map<String, String> productosImgMap;
    private final File mapFile = new File("src/main/java/BD/productosImgMap.txt");

    public ProductosImgControl() {  //las imagenes se guardan en un hashmap que es casi como una matriz donde se le asocia cierto dato a otro, en este caso a un producto se le asocia una ruta de imagen
        productosImgMap = new HashMap<>();
        cargarImagenesProductos();
    }

    private void cargarImagenesProductos() {
        if (mapFile.exists()) { //En este metodo se agrega la ruta de la imagen al .txt
            try (BufferedReader reader = new BufferedReader(new FileReader(mapFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("=", 2);
                    if (parts.length >= 2) {
                        String producto = parts[0];
                        String ruta = parts[1];
                        productosImgMap.put(producto, ruta);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al cargar las imágenes de los productos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            // Agrega productos y sus rutas de imagen predeterminadas, ya no se usan estas rutas, estan por si las dudas pero realmente primero se muestra lo que este en el .txt
            productosImgMap.put("Muffin", "src/main/Resources/Productos/OIP.jpg");
            productosImgMap.put("Canelitas", "src/main/Resources/Productos/canelitas.png");
            productosImgMap.put("Emperador", "src/main/Resources/Productos/emperador.png");
            productosImgMap.put("Coca 3l", "src/main/Resources/Productos/coca600.png");
            productosImgMap.put("Empanadita", "src/main/Resources/Productos/licuado.webp");
            guardarMapaImagenes(); // Guardar el mapa inicial
        }
    }

    public String getRutaImagen(String producto) {
        return productosImgMap.get(producto);
    }

    public void agregarOActualizarImagenProducto(String producto, String nuevaRutaImagen) {
        String rutaActual = productosImgMap.get(producto);
        File destino = new File("src/main/Resources/Productos/" + producto + ".jpg");

        if (rutaActual != null) {
            // Reemplaza la imagen existente
            File origen = new File(nuevaRutaImagen);
            try {
                Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
                JOptionPane.showMessageDialog(null, "La imagen del producto " + producto + " ha sido actualizada.");
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al actualizar la imagen del producto " + producto + ".", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            // Añade la nueva imagen al mapa y mover la imagen a la carpeta de productos
            productosImgMap.put(producto, destino.getPath());
            File origen = new File(nuevaRutaImagen);
            try {
                Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
                JOptionPane.showMessageDialog(null, "La imagen del producto " + producto + " ha sido agregada.");
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al agregar la imagen del producto " + producto + ".", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        guardarMapaImagenes(); // Guarda el mapa actualizado
    }

    private void guardarMapaImagenes() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(mapFile))) {
            for (Map.Entry<String, String> entry : productosImgMap.entrySet()) {
                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al guardar el mapa de imágenes de los productos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
