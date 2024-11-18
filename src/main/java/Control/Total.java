package Control;

public class Total {//similar a stock, se creo para solucionar errores de sincronizacion del total durante la venta en PuntoVenta
    private double value;

    // Constructor de la clase Total
    public Total(double value) {
        this.value = value;
    }

    // Método para obtener el valor del total
    public double getValue() {
        return value;
    }

    // Método para establecer el valor del total
    public void setValue(double value) {
        this.value = value;
    }

    // Método toString para representar el total como cadena
    @Override
    public String toString() {
        return "Total{" +
                "value=" + value +
                '}';
    }
}
