package Control;

public class Producto {
    private String empresa;
    private String nombre;
    private double precio;
    private Stock stock;
//Esta clase en pocas palabras, recibe parametros de un producto y permite usar estos reotrnos para manejar de mejor manera la venta o inventarios
//Esta clase se creo debido a errores de sincronizacion con el excel    
    public Producto(String empresa, String nombre, double precio, Stock stock) {
        this.empresa = empresa;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Métodos existentes
    public String getEmpresa() {
        return empresa;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public Stock getStock() {
        return stock;
    }

    // Métodos adicionales si es necesario
    public void setStock(Stock stock) {
        this.stock = stock;
    }
}
