package procesamientopagos;

/** Clase abstracta: no se puede hacer new MetodoPago(...). */
public abstract class MetodoPago {

    private String titular;
    private String referencia;

    public MetodoPago(String titular, String referencia) {
        this.titular = titular;
        this.referencia = referencia;
    }

    /** Cada subclase define su propia regla de comisión. */
    public abstract double calcularComision(double monto);

    public String getTitular() {
        return titular;
    }

    public String getReferencia() {
        return referencia;
    }

    public String mostrarInformacion() {
        return "Titular: " + titular + " - Ref: " + referencia;
    }
}
