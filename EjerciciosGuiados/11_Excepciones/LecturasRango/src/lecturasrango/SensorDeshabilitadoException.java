package lecturasrango;

/** Desafío: impide registrar lecturas cuando el sensor está inactivo. */
public class SensorDeshabilitadoException extends Exception {

    public SensorDeshabilitadoException(String mensaje) {
        super(mensaje);
    }
}
