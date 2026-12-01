package metodospago;

public class BilleteraDigital extends MetodoPago {

    private String proveedor;

    public BilleteraDigital(String titular, double limite, String proveedor) {
        super(titular, limite);
        this.proveedor = proveedor;
    }

    /** Billetera digital: 2% del monto + $0.25. */
    @Override
    public double calcularComision(double monto) {
        return monto * 0.02 + 0.25;
    }

    @Override
    public String mostrarInformacion() {
        return "[Billetera Digital] " + super.mostrarInformacion() + " | Proveedor: " + proveedor;
    }
}
