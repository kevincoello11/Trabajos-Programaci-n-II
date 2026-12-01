package metodospago;

/**
 * Asociación: Compra — MetodoPago.
 * Compra trabaja con la clase padre, por lo que acepta cualquier subclase.
 */
public class Compra {

    private double total;
    private MetodoPago metodoPago;

    public Compra(double total, MetodoPago metodoPago) {
        this.total = total;
        this.metodoPago = metodoPago;
    }

    public double calcularTotalConComision() {
        return total + metodoPago.calcularComision(total);
    }

    public String mostrarInformacion() {
        return "Compra por $" + String.format("%.2f", total)
                + " | Comisión: $" + String.format("%.2f", metodoPago.calcularComision(total))
                + " | Total final: $" + String.format("%.2f", calcularTotalConComision())
                + "\n   Método: " + metodoPago.mostrarInformacion();
    }
}
