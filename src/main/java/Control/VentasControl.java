package Control;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VentasControl {

    // Método para escanear el código de barras (simulado para este contexto), esta clase tiene potencial pero no se usa ahora
    public String escanearCodigoBarra() {
        // Este método es un simulacro y debería ser implementado para interactuar con un escáner de código de barras real
        // Para propósitos de prueba, devolvemos un valor ficticio
        return "123456789";
    }

    // Método para registrar una venta en un archivo de texto
    public static void registrarVenta(double montoVenta) {
        String rutaArchivo = "src/main/java/BD/CC.txt";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, true))) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            bw.write(timestamp + " $" + montoVenta);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
