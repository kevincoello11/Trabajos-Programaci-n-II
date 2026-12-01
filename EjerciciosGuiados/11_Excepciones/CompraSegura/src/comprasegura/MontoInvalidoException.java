package comprasegura;

/** Desafío: rechaza compras con total menor o igual a cero. */
public class MontoInvalidoException extends Exception {

    public MontoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
