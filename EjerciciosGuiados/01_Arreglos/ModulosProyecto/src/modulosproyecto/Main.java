package modulosproyecto;

public class Main {

    public static void main(String[] args) {
        // El arreglo tiene 6 posiciones pero solo 5 se llenan (una queda null)
        Modulo[] modulos = new Modulo[6];
        modulos[0] = new Modulo("Login", "Java", 100, true);
        modulos[1] = new Modulo("Reportes", "Python", 60, false);
        modulos[2] = new Modulo("API REST", "Java", 100, true);
        modulos[3] = new Modulo("Frontend", "JavaScript", 45, false);
        modulos[4] = new Modulo("Base de Datos", "SQL", 80, false);

        AnalizadorProyecto analizador = new AnalizadorProyecto(modulos);

        System.out.println("=== MÓDULOS DEL PROYECTO ===");
        System.out.println(analizador.listarModulos());
        System.out.println("Módulos terminados: " + analizador.contarTerminados());
        System.out.printf("Progreso promedio: %.2f%%%n", analizador.calcularProgresoPromedio());

        Modulo encontrado = analizador.buscarModulo("Reportes");
        System.out.println("Buscar 'Reportes': " + (encontrado != null ? encontrado.mostrarInformacion() : "No encontrado"));

        Modulo inexistente = analizador.buscarModulo("Pagos");
        System.out.println("Buscar 'Pagos': " + (inexistente == null ? "null (no existe)" : inexistente.mostrarInformacion()));

        System.out.println("Módulo con menor progreso: " + analizador.obtenerMenorProgreso().mostrarInformacion());
    }
}
