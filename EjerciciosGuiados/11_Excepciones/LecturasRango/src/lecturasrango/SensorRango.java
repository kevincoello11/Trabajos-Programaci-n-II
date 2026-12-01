package lecturasrango;

public class SensorRango {

    private String codigo;
    private double minimo;
    private double maximo;
    private double lecturaActual;
    private boolean activo;

    public SensorRango(String codigo, double minimo, double maximo) {
        if (minimo >= maximo) {
            throw new IllegalArgumentException("El mínimo debe ser menor que el máximo");
        }
        this.codigo = codigo;
        this.minimo = minimo;
        this.maximo = maximo;
        this.lecturaActual = minimo;
        this.activo = true;
    }

    /**
     * Valida primero; lecturaActual solo cambia si la lectura es válida,
     * así el estado del sensor nunca se corrompe.
     */
    public void registrarLectura(double nuevaLectura)
            throws LecturaFueraRangoException, SensorDeshabilitadoException {
        if (!activo) {
            throw new SensorDeshabilitadoException("El sensor " + codigo + " está deshabilitado");
        }
        if (nuevaLectura < minimo || nuevaLectura > maximo) {
            throw new LecturaFueraRangoException("Lectura " + nuevaLectura + " fuera de rango ["
                    + minimo + " - " + maximo + "] en " + codigo);
        }
        lecturaActual = nuevaLectura;
    }

    public void deshabilitar() {
        activo = false;
    }

    public void habilitar() {
        activo = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getLecturaActual() {
        return lecturaActual;
    }

    public boolean isActivo() {
        return activo;
    }
}
