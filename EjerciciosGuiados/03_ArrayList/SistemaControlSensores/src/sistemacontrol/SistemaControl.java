package sistemacontrol;

import java.util.ArrayList;

/**
 * Agregación: SistemaControl ◇— Sensor.
 * Los sensores existen independientemente y se agregan por referencia.
 */
public class SistemaControl {

    private ArrayList<Sensor> sensores;

    public SistemaControl() {
        sensores = new ArrayList<>();
    }

    public void agregarSensor(Sensor sensor) {
        if (sensor != null) {
            sensores.add(sensor);
        }
    }

    public Sensor buscarSensor(String codigo) {
        for (Sensor s : sensores) {
            if (s.getCodigo().equals(codigo)) {
                return s;
            }
        }
        return null;
    }

    public boolean eliminarSensor(String codigo) {
        Sensor sensor = buscarSensor(codigo);
        if (sensor != null) {
            return sensores.remove(sensor);
        }
        return false;
    }

    public double calcularPromedioLecturas() {
        if (sensores.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (Sensor s : sensores) {
            suma += s.getLectura();
        }
        return suma / sensores.size();
    }

    public int contarSensoresActivos() {
        int contador = 0;
        for (Sensor s : sensores) {
            if (s.isActivo()) {
                contador++;
            }
        }
        return contador;
    }

    public int obtenerCantidad() {
        return sensores.size();
    }

    // Desafío adicional
    public Sensor obtenerMayorLectura() {
        Sensor mayor = null;
        for (Sensor s : sensores) {
            if (mayor == null || s.getLectura() > mayor.getLectura()) {
                mayor = s;
            }
        }
        return mayor;
    }

    public String mostrarSensores() {
        if (sensores.isEmpty()) {
            return "No hay sensores registrados.";
        }
        String resultado = "";
        for (Sensor s : sensores) {
            resultado += s.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
