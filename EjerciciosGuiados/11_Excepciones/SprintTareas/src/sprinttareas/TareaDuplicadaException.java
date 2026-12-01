package sprinttareas;

/** Desafío: se lanza cuando el código de la tarea ya existe en el sprint. */
public class TareaDuplicadaException extends Exception {

    public TareaDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
