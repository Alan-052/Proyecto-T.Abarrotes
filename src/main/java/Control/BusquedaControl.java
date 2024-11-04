package Control;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class BusquedaControl {

    public static Map<String, Integer> buscarProveedores(String proveedorBuscado, String rutaArchivo) {
        Map<String, Integer> resultados = new HashMap<>();
        try {
            FileInputStream file = new FileInputStream(new File(rutaArchivo));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell cell = row.getCell(0); // Leer la primera columna
                if (cell != null && cell.getCellType() == CellType.STRING) {
                    String proveedor = cell.getStringCellValue();
                    if (proveedor.equalsIgnoreCase(proveedorBuscado)) {
                        resultados.put(proveedor, resultados.getOrDefault(proveedor, 0) + 1);
                    }
                }
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return resultados;
    }

    public static DefaultTableModel buscarProductos(String productoBuscado, String rutaArchivo) {
        String[] columnNames = {"Producto", "Precio", "Stock"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        try {
            FileInputStream file = new FileInputStream(new File(rutaArchivo));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell cell = row.getCell(1); // Leer la segunda columna (producto)
                if (cell != null && cell.getCellType() == CellType.STRING) {
                    String producto = cell.getStringCellValue();
                    if (producto.equalsIgnoreCase(productoBuscado)) {
                        Cell precioCell = row.getCell(2); // Leer la tercera columna (precio)
                        Cell stockCell = row.getCell(3); // Leer la cuarta columna (stock)
                        double precio = (precioCell != null && precioCell.getCellType() == CellType.NUMERIC) ? precioCell.getNumericCellValue() : 0;
                        double stock = (stockCell != null && stockCell.getCellType() == CellType.NUMERIC) ? stockCell.getNumericCellValue() : 0;
                        model.addRow(new Object[]{producto, precio, stock});
                    }
                }
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return model;
    }
}
