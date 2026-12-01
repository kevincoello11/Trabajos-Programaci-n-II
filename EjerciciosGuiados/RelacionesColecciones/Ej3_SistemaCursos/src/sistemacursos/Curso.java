package sistemacursos;

import java.util.ArrayList;

/**
 * Composición: Curso ◆— Unidad.
 * Las unidades se crean DENTRO del constructor del curso y no existen sin él.
 * Desde fuera solo se reciben datos (títulos y horas), nunca objetos Unidad.
 */
public class Curso {

    private String codigo;
    private String nombre;
    private ArrayList<Unidad> unidades;

    public Curso(String codigo, String nombre, String[] titulosUnidades, int[] horasUnidades) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.unidades = new ArrayList<>();
        for (int i = 0; i < titulosUnidades.length; i++) {
            int horas = (i < horasUnidades.length) ? horasUnidades[i] : 0;
            unidades.add(new Unidad(i + 1, titulosUnidades[i], horas));
        }
    }

    /** Agrega una unidad nueva; el curso es quien la crea. */
    public void agregarUnidad(String titulo, int horas) {
        unidades.add(new Unidad(unidades.size() + 1, titulo, horas));
    }

    public int obtenerCantidadUnidades() {
        return unidades.size();
    }

    public int calcularHorasTotales() {
        int total = 0;
        for (Unidad u : unidades) {
            total += u.getHoras();
        }
        return total;
    }

    public String getNombre() {
        return nombre;
    }

    public String mostrarCurso() {
        String resultado = "Curso " + codigo + " - " + nombre + "\n";
        for (Unidad u : unidades) {
            resultado += "   " + u.mostrarInformacion() + "\n";
        }
        resultado += "   Total: " + unidades.size() + " unidades, " + calcularHorasTotales() + " horas";
        return resultado;
    }
}
