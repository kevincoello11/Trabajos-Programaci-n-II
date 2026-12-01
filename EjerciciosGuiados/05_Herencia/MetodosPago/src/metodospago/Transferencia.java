package metodospago;

public class Transferencia extends MetodoPago {

    private String banco;

    public Transferencia(String titular, double limite, String banco) {
        super(titular, limite);
        this.banco = banco;
    }

    /** Transferencia: valor fijo de $0.50. */
    @Override
    public double calcularComision(double monto) {
        return 0.50;
    }

    @Override
    public String mostrarInformacion() {
        return "[Transferencia] " + super.mostrarInformacion() + " | Banco: " + banco;
    }
}
