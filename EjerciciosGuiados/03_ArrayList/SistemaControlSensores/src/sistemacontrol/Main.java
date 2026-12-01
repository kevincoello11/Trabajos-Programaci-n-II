package sistemacontrol;

public class Main {

    public static void main(String[] args) {
        Sensor s1 = new Sensor("S01", "Temperatura", 24.5, true);
        Sensor s2 = new Sensor("S02", "Presión", 1.8, true);
        Sensor s3 = new Sensor("S03", "Humedad", 60.0, false);
        Sensor s4 = new Sensor("S04", "Nivel", 3.5, true);

        SistemaControl sistema = new SistemaControl();

        System.out.println("=== LISTA VACÍA ===");
        System.out.println(sistema.mostrarSensores());
        System.out.println("Cantidad: " + sistema.obtenerCantidad());

        sistema.agregarSensor(s1);
        sistema.agregarSensor(s2);
        sistema.agregarSensor(s3);
        sistema.agregarSensor(s4);

        System.out.println("\n=== SENSORES REGISTRADOS ===");
        System.out.println(sistema.mostrarSensores());

        Sensor buscado = sistema.buscarSensor("S02");
        System.out.println("Buscar S02: " + (buscado != null ? buscado.mostrarInformacion() : "No encontrado"));
        System.out.println("¿Es el mismo objeto que s2? " + (buscado == s2));
        System.out.println("Buscar S99: " + (sistema.buscarSensor("S99") == null ? "No existe" : "Existe"));

        System.out.printf("Promedio de lecturas: %.2f%n", sistema.calcularPromedioLecturas());
        System.out.println("Sensores activos: " + sistema.contarSensoresActivos());
        System.out.println("Mayor lectura: " + sistema.obtenerMayorLectura().mostrarInformacion());

        System.out.println("\nEliminar S03: " + sistema.eliminarSensor("S03"));
        System.out.println("Eliminar S99: " + sistema.eliminarSensor("S99"));
        System.out.println("Cantidad tras eliminar: " + sistema.obtenerCantidad());
        System.out.println(sistema.mostrarSensores());
    }
}
