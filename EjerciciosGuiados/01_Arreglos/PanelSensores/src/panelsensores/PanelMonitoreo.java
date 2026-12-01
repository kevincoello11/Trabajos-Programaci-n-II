package panelsensores;

/**
 * Asociación: PanelMonitoreo conserva un Sensor[] como parte de su estado.
 * Los sensores se crean de forma independiente.
 */
public class PanelMonitoreo {

    private Sensor[] sensores;

    public PanelMonitoreo(Sensor[] sensores) {
        this.sensores = sensores;
    }

    public String listarSensores() {
        String resultado = "";
        for (Sensor s : sensores) {
            if (s != null) {
                resultado += s.mostrarInformacion() + "\n";
            }
        }
        return resultado;
    }

    public int contarActivos() {
        int contador = 0;
        for (Sensor s : sensores) {
            if (s != null && s.isActivo()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularPromedioLecturas() {
        double suma = 0;
        int validos = 0;
        for (Sensor s : sensores) {
            if (s != null) {
                suma += s.getLectura();
                validos++;
            }
        }
        if (validos == 0) {
            return 0;
        }
        return suma / validos;
    }

    public Sensor buscarSensor(String codigo) {
        for (Sensor s : sensores) {
            if (s != null && s.getCodigo().equals(codigo)) {
                return s;
            }
        }
        return null;
    }

    // Desafío adicional
    public Sensor obtenerMayorLectura() {
        Sensor mayor = null;
        for (Sensor s : sensores) {
            if (s != null && (mayor == null || s.getLectura() > mayor.getLectura())) {
                mayor = s;
            }
        }
        return mayor;
    }
}
