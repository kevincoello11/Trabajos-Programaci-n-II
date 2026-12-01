package comprasegura;

public class Cliente {

    private String nombre;
    private double saldo;

    public Cliente(String nombre, double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public void descontarSaldo(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente. Disponible: $" + String.format("%.2f", saldo)
                    + ", requerido: $" + String.format("%.2f", monto));
        }
        saldo -= monto;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSaldo() {
        return saldo;
    }
}
