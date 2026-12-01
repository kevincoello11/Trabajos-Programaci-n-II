package comprasegura;

/**
 * Procesa compras. No maneja las excepciones: las propaga con throws
 * para que Main decida cómo informar al usuario.
 */
public class ProcesadorCompra {

    public String procesar(Cliente cliente, Compra compra)
            throws SaldoInsuficienteException, MontoInvalidoException {
        if (compra.getTotal() <= 0) {
            throw new MontoInvalidoException(
                    "El total de la compra " + compra.getCodigo() + " debe ser mayor que cero");
        }
        cliente.descontarSaldo(compra.getTotal());
        return "Compra " + compra.getCodigo() + " procesada. Saldo restante de "
                + cliente.getNombre() + ": $" + String.format("%.2f", cliente.getSaldo());
    }
}
