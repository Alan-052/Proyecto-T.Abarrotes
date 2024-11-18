package Control;

public class Stock {//esta clase se creo debido a errores al actrualizar stock, yano vuelvo a trabajar con excel,pase mas horas resolviendo bugs que haciendo GUI
    private int cantidad;

    // Constructor
    public Stock(int cantidad) {
        this.cantidad = cantidad;
    }

    // Obtiene la cantidad de stock
    public int getCantidad() {
        return cantidad;
    }

    // Establece la cantidad de stock
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Método para reducir el stock
    public void reducirCantidad(int cantidad) {
        this.cantidad -= cantidad;
    }

    // Método toString para representar el stock como cadena
    @Override
    public String toString() {
        return "Stock{" +
                "cantidad=" + cantidad +
                '}';
    }
}
