package procesamientopagos;

public class TarjetaCredito extends MetodoPago {

    private double porcentajeComision;

    public TarjetaCredito(String titular, String referencia, double porcentajeComision) {
        super(titular, referencia);
        this.porcentajeComision = porcentajeComision;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    /** Porcentaje del monto: 3% de 100 = 3.0 */
    @Override
    public double calcularComision(double monto) {
        return monto * porcentajeComision / 100;
    }

    @Override
    public String mostrarInformacion() {
        return "[Tarjeta de crédito] " + super.mostrarInformacion() + " - Comisión: " + porcentajeComision + "%";
    }
}
