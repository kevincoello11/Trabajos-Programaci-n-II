package modulosproyecto;

public class Modulo {

    private String nombre;
    private String lenguaje;
    private int progreso;
    private boolean terminado;

    public Modulo(String nombre, String lenguaje, int progreso, boolean terminado) {
        this.nombre = nombre;
        this.lenguaje = lenguaje;
        // El progreso debe estar entre 0 y 100
        if (progreso < 0) {
            progreso = 0;
        } else if (progreso > 100) {
            progreso = 100;
        }
        this.progreso = progreso;
        this.terminado = terminado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getLenguaje() {
        return lenguaje;
    }

    public int getProgreso() {
        return progreso;
    }

    public boolean isTerminado() {
        return terminado;
    }

    public String mostrarInformacion() {
        return nombre + " (" + lenguaje + ") - " + progreso + "% - "
                + (terminado ? "Terminado" : "En desarrollo");
    }
}
