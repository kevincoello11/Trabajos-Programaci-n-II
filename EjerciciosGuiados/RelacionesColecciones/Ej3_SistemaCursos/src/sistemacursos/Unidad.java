package sistemacursos;

/**
 * Unidad solo es creada por Curso (composición).
 * El constructor tiene visibilidad de paquete para que no se cree desde fuera
 * de forma pública como parte de otro curso.
 */
public class Unidad {

    private int numero;
    private String titulo;
    private int horas;

    Unidad(int numero, String titulo, int horas) {
        this.numero = numero;
        this.titulo = titulo;
        this.horas = horas;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getHoras() {
        return horas;
    }

    public String mostrarInformacion() {
        return "Unidad " + numero + ": " + titulo + " (" + horas + " h)";
    }
}
