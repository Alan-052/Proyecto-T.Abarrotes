package Control;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PDFControl {

    public void generarPDF(List<String> productos, double total, String carpetaDestino, LocalDateTime fechaCompra) {
        Document document = new Document();
        try { //try se usa para evitar errores, casi siempre se acompaña de catch
            
            // Obtiene la fecha y hora actual
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
            String timestamp = fechaCompra.format(formatter);
            // Especifica el nombre del archivo PDF con la fecha y hora
            String rutaArchivo = carpetaDestino + "/Venta_" + timestamp + ".pdf"; //timestamp es para manejar horarios y fechas
            PdfWriter.getInstance(document, new FileOutputStream(rutaArchivo));
            document.open();

            // Agrega el nombre de la empresa con un tipo de letra diferente
            Font font = new Font(Font.FontFamily.TIMES_ROMAN, 18, Font.BOLD);
            document.add(new Paragraph("Tienda de Abarrotes", font));

            // Agrega la fecha de la compra
            DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            document.add(new Paragraph("Fecha de la compra: " + fechaCompra.format(displayFormatter)));

            // Agrega los detalles de la compra con los datos de la clase PuntoVenta
            document.add(new Paragraph("Detalles de la Compra:"));
            for (String producto : productos) {
                document.add(new Paragraph(producto));
            }
            document.add(new Paragraph("Total: $" + total));
        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
    }
}
