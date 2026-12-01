package comprasegura;

/** Excepción verificada: el compilador obliga a manejarla o declararla. */
public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
