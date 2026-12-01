package sprinttareas;

import java.util.ArrayList;

public class Sprint {

    private String nombre;
    private double capacidadMaximaHoras;
    private ArrayList<Tarea> tareas;

    public Sprint(String nombre, double capacidadMaximaHoras) {
        if (capacidadMaximaHoras <= 0) {
            throw new IllegalArgumentException("La capacidad del sprint debe ser mayor que cero");
        }
        this.nombre = nombre;
        this.capacidadMaximaHoras = capacidadMaximaHoras;
        this.tareas = new ArrayList<>();
    }

    public double calcularHorasAsignadas() {
        double total = 0;
        for (Tarea tarea : tareas) {
            total += tarea.getHoras();
        }
        return total;
    }

    public boolean existeTarea(String codigo) {
        for (Tarea tarea : tareas) {
            if (tarea.getCodigo().equals(codigo)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Valida ANTES de modificar la lista: si se lanza una excepción,
     * la tarea rechazada no queda registrada.
     */
    public void agregarTarea(Tarea tarea) throws CapacidadSprintException, TareaDuplicadaException {
        if (existeTarea(tarea.getCodigo())) {
            throw new TareaDuplicadaException("Ya existe una tarea con el código " + tarea.getCodigo());
        }
        double nuevoTotal = calcularHorasAsignadas() + tarea.getHoras();
        if (nuevoTotal > capacidadMaximaHoras) {
            throw new CapacidadSprintException("Capacidad excedida: " + nuevoTotal
                    + " h de " + capacidadMaximaHoras + " h permitidas (tarea " + tarea.getCodigo() + ")");
        }
        tareas.add(tarea);
    }

    public int obtenerCantidadTareas() {
        return tareas.size();
    }

    public String generarResumen() {
        String resultado = "Sprint: " + nombre + " - Horas: " + calcularHorasAsignadas()
                + "/" + capacidadMaximaHoras;
        for (Tarea tarea : tareas) {
            resultado += "\n   " + tarea.mostrarInformacion();
        }
        return resultado;
    }
}
