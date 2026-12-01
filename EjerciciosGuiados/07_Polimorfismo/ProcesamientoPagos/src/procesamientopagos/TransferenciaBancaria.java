package procesamientopagos;

public class TransferenciaBancaria extends MetodoPago {

    private double tarifaFija;

    public TransferenciaBancaria(String titular, String referencia, double tarifaFija) {
        super(titular, referencia);
        this.tarifaFija = tarifaFija;
    }

    public double getTarifaFija() {
        return tarifaFija;
    }

    /** Tarifa fija sin importar el monto. */
    @Override
    public double calcularComision(double monto) {
        return tarifaFija;
    }

    @Override
    public String mostrarInformacion() {
        return "[Transferencia bancaria] " + super.mostrarInformacion() + " - Tarifa fija: $" + tarifaFija;
    }
}
