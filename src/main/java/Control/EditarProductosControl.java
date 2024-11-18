package Control;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
//import FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

public class EditarProductosControl {
    public void cargarTodosLosProductos(DefaultTableModel model) {
        buscarEnInventario("", model);
    }

    public void buscarProducto(String productoBuscado, DefaultTableModel model) {
        if (!productoBuscado.isEmpty()) {
            model.setRowCount(0); // Limpia la tabla antes de buscar
            buscarEnInventario(productoBuscado, model);
        }
    }

    public void buscarEnInventario(String productoBuscado, DefaultTableModel model) {
        try {
            FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            if (rowIterator.hasNext()) {
                rowIterator.next(); // Salta la primera fila (encabezado)
            }

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell empresaCell = row.getCell(0); // Primera columna
                Cell productoCell = row.getCell(1); // Segunda columna
                Cell precioCell = row.getCell(2); // Tercera columna
                Cell stockCell = row.getCell(3); // Cuarta columna

                String empresa = (empresaCell != null && empresaCell.getCellType() == CellType.STRING) ? empresaCell.getStringCellValue() : "";
                String producto = (productoCell != null && productoCell.getCellType() == CellType.STRING) ? productoCell.getStringCellValue() : "";
                double precio = (precioCell != null && precioCell.getCellType() == CellType.NUMERIC) ? precioCell.getNumericCellValue() : 0;
                double stock = (stockCell != null && stockCell.getCellType() == CellType.NUMERIC) ? stockCell.getNumericCellValue() : 0;

                if (empresa.toLowerCase().contains(productoBuscado.toLowerCase()) || producto.toLowerCase().contains(productoBuscado.toLowerCase())) {
                    model.addRow(new Object[]{empresa, producto, precio, stock});
                }
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void guardarCambiosInventario(DefaultTableModel model) throws IOException {
        FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheetAt(0);

        for (int i = 0; i < model.getRowCount(); i++) {
            String empresa = (String) model.getValueAt(i, 0);
            String producto = (String) model.getValueAt(i, 1);
            double precio = Double.parseDouble(model.getValueAt(i, 2).toString());
            double stock = Double.parseDouble(model.getValueAt(i, 3).toString());

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Saltar encabezado
                Cell productoCell = row.getCell(1); // Segunda columna
                if (productoCell != null && productoCell.getCellType() == CellType.STRING && productoCell.getStringCellValue().equals(producto)) {
                    row.getCell(2).setCellValue(precio); // Actualiza precio
                    row.getCell(3).setCellValue(stock); // Actualiza stock
                    break;
                }
            }
        }

        file.close();
        FileOutputStream outFile = new FileOutputStream(new File("src/main/java/BD/Inventario.xlsx"));
        workbook.write(outFile);
        outFile.close();
        workbook.close();
    }

    public void eliminarProductoDeInventario(String producto) {
        try {
            FileInputStream file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            
            XSSFWorkbook newWorkbook = new XSSFWorkbook();
            XSSFSheet newSheet = newWorkbook.createSheet(sheet.getSheetName());

            Iterator<Row> rowIterator = sheet.iterator();
            int newRowIdx = 0;

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell productoCell = row.getCell(1); // Segunda columna

                if (productoCell == null || productoCell.getCellType() != CellType.STRING || !productoCell.getStringCellValue().equals(producto)) {
                    Row newRow = newSheet.createRow(newRowIdx++);
                    for (int i = 0; i < row.getLastCellNum(); i++) {
                        Cell oldCell = row.getCell(i);
                        Cell newCell = newRow.createCell(i);

                        if (oldCell != null) {
                            switch (oldCell.getCellType()) {
                                case STRING:
                                    newCell.setCellValue(oldCell.getStringCellValue());
                                    break;
                                case NUMERIC:
                                    newCell.setCellValue(oldCell.getNumericCellValue());
                                    break;
                                case BOOLEAN:
                                    newCell.setCellValue(oldCell.getBooleanCellValue());
                                    break;
                                case FORMULA:
                                    newCell.setCellFormula(oldCell.getCellFormula());
                                    break;
                                default:
                                    break;
                            }
                        }
                    }
                }
            }

            file.close();
            FileOutputStream outFile = new FileOutputStream(new File("src/main/java/BD/Inventario.xlsx"));
            newWorkbook.write(outFile);
            outFile.close();
            newWorkbook.close();
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
