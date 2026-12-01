package modulosproyecto;

/**
 * Asociación: AnalizadorProyecto conserva un Modulo[] como atributo;
 * los módulos se crean fuera del analizador.
 */
public class AnalizadorProyecto {

    private Modulo[] modulos;

    public AnalizadorProyecto(Modulo[] modulos) {
        this.modulos = modulos;
    }

    public String listarModulos() {
        String resultado = "";
        for (Modulo m : modulos) {
            if (m != null) {
                resultado += m.mostrarInformacion() + "\n";
            }
        }
        return resultado;
    }

    public int contarTerminados() {
        int contador = 0;
        for (Modulo m : modulos) {
            if (m != null && m.isTerminado()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularProgresoPromedio() {
        int suma = 0;
        int validos = 0;
        for (Modulo m : modulos) {
            if (m != null) {
                suma += m.getProgreso();
                validos++;
            }
        }
        if (validos == 0) {
            return 0;
        }
        return (double) suma / validos;
    }

    public Modulo buscarModulo(String nombre) {
        for (Modulo m : modulos) {
            if (m != null && m.getNombre().equals(nombre)) {
                return m;
            }
        }
        return null;
    }

    // Desafío adicional
    public Modulo obtenerMenorProgreso() {
        Modulo menor = null;
        for (Modulo m : modulos) {
            if (m != null && (menor == null || m.getProgreso() < menor.getProgreso())) {
                menor = m;
            }
        }
        return menor;
    }
}
