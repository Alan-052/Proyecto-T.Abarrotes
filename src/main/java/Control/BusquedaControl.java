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
                    if (proveedor.toLowerCase().contains(proveedorBuscado.toLowerCase())) { // Verifica si contiene la cadena buscada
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
                Cell cell = row.getCell(1); // Lee la segunda columna (producto)
                if (cell != null && cell.getCellType() == CellType.STRING) {
                    String producto = cell.getStringCellValue();
                    if (producto.toLowerCase().contains(productoBuscado.toLowerCase())) { // Verifica si contiene la cadena buscada
                        Cell precioCell = row.getCell(2); // Lee la tercera columna (precio)
                        Cell stockCell = row.getCell(3); // Lee la cuarta columna (stock)
                        //estas dos siguientes lineas basicamente comprueban que la celda de precio y stock sean numeros y no esten vacias, se usan operadores ternarios
                        double precio = (precioCell != null && precioCell.getCellType() == CellType.NUMERIC) ? precioCell.getNumericCellValue() : 0;
                        double stock = (stockCell != null && stockCell.getCellType() == CellType.NUMERIC) ? stockCell.getNumericCellValue() : 0;
                        model.addRow(new Object[]{producto, precio, stock});
                    }
                }
            }
            //Las siguientes lineas solo liberan recursos que ya no se utilizan y se cierra el excel que se modifico o se leyó
            workbook.close(); 
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return model;
    }
}
