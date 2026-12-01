package proyectodesarrolladores;

import java.util.ArrayList;

/**
 * Agregación: Proyecto ◇— Desarrollador.
 * Los desarrolladores se crean fuera y siguen existiendo si se retiran.
 */
public class Proyecto {

    private String nombre;
    private ArrayList<Desarrollador> desarrolladores;

    public Proyecto(String nombre) {
        this.nombre = nombre;
        desarrolladores = new ArrayList<>();
    }

    public void agregarDesarrollador(Desarrollador desarrollador) {
        if (desarrollador != null) {
            desarrolladores.add(desarrollador);
        }
    }

    public Desarrollador buscarDesarrollador(String identificacion) {
        for (Desarrollador d : desarrolladores) {
            if (d.getIdentificacion().equals(identificacion)) {
                return d;
            }
        }
        return null;
    }

    public boolean eliminarDesarrollador(String identificacion) {
        Desarrollador encontrado = buscarDesarrollador(identificacion);
        if (encontrado != null) {
            return desarrolladores.remove(encontrado);
        }
        return false;
    }

    public double calcularTotalHoras() {
        double total = 0;
        for (Desarrollador d : desarrolladores) {
            total += d.getHorasAsignadas();
        }
        return total;
    }

    public int obtenerCantidad() {
        return desarrolladores.size();
    }

    // Desafío adicional
    public Desarrollador obtenerMayorCarga() {
        Desarrollador mayor = null;
        for (Desarrollador d : desarrolladores) {
            if (mayor == null || d.getHorasAsignadas() > mayor.getHorasAsignadas()) {
                mayor = d;
            }
        }
        return mayor;
    }

    public String mostrarEquipo() {
        String resultado = "Proyecto: " + nombre + "\n";
        if (desarrolladores.isEmpty()) {
            return resultado + "Sin desarrolladores asignados.";
        }
        for (Desarrollador d : desarrolladores) {
            resultado += "- " + d.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
