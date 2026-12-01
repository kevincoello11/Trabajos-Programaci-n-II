package metodospago;

public class Tarjeta extends MetodoPago {

    private String numero;

    public Tarjeta(String titular, double limite, String numero) {
        super(titular, limite);
        this.numero = numero;
    }

    /** Tarjeta: 3.5% del monto. */
    @Override
    public double calcularComision(double monto) {
        return monto * 0.035;
    }

    @Override
    public String mostrarInformacion() {
        return "[Tarjeta] " + super.mostrarInformacion() + " | Número: " + numero;
    }
}
