package lecturasrango;

/** Registra mediciones y propaga las excepciones hacia Main. */
public class SistemaAdquisicion {

    public String adquirir(SensorRango sensor, double valor)
            throws LecturaFueraRangoException, SensorDeshabilitadoException {
        sensor.registrarLectura(valor);
        return "Lectura aceptada en " + sensor.getCodigo() + ": " + sensor.getLecturaActual();
    }
}
