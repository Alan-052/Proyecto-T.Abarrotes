package Control;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.awt.Component;

public class Inventario {
    private Map<String, Producto> inventario;

    public Inventario() {
        inventario = new HashMap<>();
        // Lee inventario desde Excel
        cargarInventarioDesdeExcel("src/main/java/BD/Inventario.xlsx");
    }

    public Producto getProductoPorNombreYPrecio(String nombre, double precio) {
        for (Producto producto : inventario.values()) {
            if (producto.getNombre().equalsIgnoreCase(nombre) && producto.getPrecio() == precio) {
                return producto;
            }
        }
        return null;
    }

    public void actualizarStock(String nombre, double precio, int cantidadVendida) {
        Producto producto = getProductoPorNombreYPrecio(nombre, precio);
        if (producto != null) {
            producto.getStock().reducirCantidad(cantidadVendida);
            guardarInventarioEnExcel("src/main/java/BD/Inventario.xlsx");
        }
    }

    private void cargarInventarioDesdeExcel(String rutaArchivo) {
        try {
            FileInputStream file = new FileInputStream(new File(rutaArchivo));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Salta encabezado
                String empresa = getCellStringValue(row.getCell(0));
                String nombre = getCellStringValue(row.getCell(1));
                double precio = row.getCell(2).getNumericCellValue();
                int stockCantidad = (int) row.getCell(3).getNumericCellValue();
                Stock stock = new Stock(stockCantidad);
                inventario.put(nombre + "-" + precio, new Producto(empresa, nombre, precio, stock));
            }
            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Map<String, Producto> getInventario() {
        return inventario;
    }

    private String getCellStringValue(Cell cell) {//obtiene los valores de las celdas segun sea su contenido
        if (cell == null) { //evita errores de celdas vacias
            return "";
        }
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }

    private void guardarInventarioEnExcel(String rutaArchivo) {
        try {
            FileInputStream file = new FileInputStream(new File(rutaArchivo));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Saltar encabezado
                String nombre = row.getCell(1).getStringCellValue();
                double precio = row.getCell(2).getNumericCellValue();
                Producto producto = getProductoPorNombreYPrecio(nombre, precio);
                if (producto != null) {
                    row.getCell(3).setCellValue(producto.getStock().getCantidad()); // Actualiza stock columna 4
                }
            }
            file.close();
            FileOutputStream outFile = new FileOutputStream(new File(rutaArchivo));
            workbook.write(outFile);
            outFile.close();
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void mostrarInventarioEnTabla(DefaultTableModel model) {
        FileInputStream file = null;
        try {
            file = new FileInputStream(new File("src/main/java/BD/Inventario.xlsx"));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            // Lee encabezados
            if (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                for (Cell cell : row) {
                    model.addColumn(cell.getStringCellValue());
                }
            }

            // Lee datos desde la primera fila de datos
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Object[] rowData = new Object[row.getLastCellNum()];
                for (int i = 0; i < row.getLastCellNum(); i++) {
                    Cell cell = row.getCell(i);
                    if (cell == null) {
                        rowData[i] = "";
                    } else {
                        switch (cell.getCellType()) {
                            case STRING:
                                rowData[i] = cell.getStringCellValue();
                                break;
                            case NUMERIC:
                                rowData[i] = cell.getNumericCellValue();
                                break;
                            case BOOLEAN:
                                rowData[i] = cell.getBooleanCellValue();
                                break;
                            default:
                                rowData[i] = "";
                        }
                    }
                }
                model.addRow(rowData);
            }

            workbook.close();
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void personalizarTabla(JTable table) {
        // Personaliza el renderizador de celdas
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                // Cambia color de fondo de las filas
                if (row % 2 == 0) {
                    cellComponent.setBackground(new java.awt.Color(230, 230, 250)); // Color de fondo para filas pares
                } else {
                    cellComponent.setBackground(new java.awt.Color(255, 255, 255)); // Color de fondo para filas impares
                }

                // Cambia color de fondo si la fila está seleccionada
                if (isSelected) {
                    cellComponent.setBackground(new java.awt.Color(144, 238, 144));
                }

                return cellComponent;
            }
        };

        // Aplica el renderizador personalizado a todas las columnas
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        // Cambia el  color de encabezado y fuente
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setFont(new java.awt.Font("Verdana", java.awt.Font.BOLD, 18));
        headerRenderer.setBackground(new java.awt.Color(141, 118, 154));
        headerRenderer.setForeground(java.awt.Color.WHITE);

        for (int        i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
        }
    }

    // Métodos para ordenar el inventario, se usa sort para evitar escribir algoritmos de ordenacion, digamos, es mas censillo
    public void ordenarPorNombreProducto(DefaultTableModel model) {
        List<Producto> listaProductos = new ArrayList<>(inventario.values());
        listaProductos.sort((p1, p2) -> {
            int nameComparison = p1.getNombre().compareTo(p2.getNombre());
            if (nameComparison != 0) {
                return nameComparison;
            } else {
                return Double.compare(p1.getPrecio(), p2.getPrecio()); //doble comparacion por si coinciden en nombre pero tienen diferente precio
            }
        });
        actualizarModeloTabla(model, listaProductos);
    }

    public void ordenarPorOrdenAlfabetico(DefaultTableModel model) { //Es lo mismo que el de arriba ajaja, pero se ocupa este
        List<Producto> listaProductos = new ArrayList<>(inventario.values());
        listaProductos.sort((p1, p2) -> {
            int nameComparison = p1.getNombre().compareTo(p2.getNombre());
            if (nameComparison != 0) {
                return nameComparison;
            } else {
                return Double.compare(p1.getPrecio(), p2.getPrecio());
            }
        });
        actualizarModeloTabla(model, listaProductos);
    }

    public void ordenarPorPrecioMayorMenor(DefaultTableModel model) { //Casi igual que el anterior pero primero compara el precio
        List<Producto> listaProductos = new ArrayList<>(inventario.values());
        listaProductos.sort((p1, p2) -> {
            int priceComparison = Double.compare(p2.getPrecio(), p1.getPrecio());
            if (priceComparison != 0) {
                return priceComparison;
            } else {
                return p1.getNombre().compareTo(p2.getNombre());
            }
        });
        actualizarModeloTabla(model, listaProductos);
    }

    public void ordenarPorPrecioMenorMayor(DefaultTableModel model) {
        List<Producto> listaProductos = new ArrayList<>(inventario.values());
        listaProductos.sort((p1, p2) -> {
            int priceComparison = Double.compare(p1.getPrecio(), p2.getPrecio());
            if (priceComparison != 0) {
                return priceComparison;
            } else {
                return p1.getNombre().compareTo(p2.getNombre());
            }
        });
        actualizarModeloTabla(model, listaProductos);
    }

    private void actualizarModeloTabla(DefaultTableModel model, List<Producto> listaProductos) {
        model.setRowCount(0); // Limpiar la tabla
        for (Producto producto : listaProductos) {
            model.addRow(new Object[]{producto.getEmpresa(), producto.getNombre(), producto.getPrecio(), producto.getStock().getCantidad()});
        }
    }
}
