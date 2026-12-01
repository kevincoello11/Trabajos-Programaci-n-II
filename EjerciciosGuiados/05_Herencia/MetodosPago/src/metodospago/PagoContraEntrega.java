package metodospago;

/** Desafío adicional: nueva subclase sin modificar Compra. */
public class PagoContraEntrega extends MetodoPago {

    private String direccionEntrega;

    public PagoContraEntrega(String titular, double limite, String direccionEntrega) {
        super(titular, limite);
        this.direccionEntrega = direccionEntrega;
    }

    /** Contra entrega: recargo fijo de $3.00 por manejo de efectivo. */
    @Override
    public double calcularComision(double monto) {
        return 3.00;
    }

    @Override
    public String mostrarInformacion() {
        return "[Contra Entrega] " + super.mostrarInformacion() + " | Dirección: " + direccionEntrega;
    }
}
