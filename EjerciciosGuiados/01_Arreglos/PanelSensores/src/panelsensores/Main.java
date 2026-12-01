package panelsensores;

public class Main {

    public static void main(String[] args) {
        Sensor[] sensores = new Sensor[5];
        sensores[0] = new Sensor("S01", "Temperatura", "°C", 24.5, true);
        sensores[1] = new Sensor("S02", "Presión", "bar", 1.8, true);
        sensores[2] = new Sensor("S03", "Humedad", "%", 65.0, false);
        sensores[3] = new Sensor("S04", "Nivel", "m", 3.2, true);
        sensores[4] = new Sensor("S05", "Caudal", "L/min", 120.0, false);

        PanelMonitoreo panel = new PanelMonitoreo(sensores);

        System.out.println("=== PANEL DE MONITOREO ===");
        System.out.println(panel.listarSensores());
        System.out.println("Sensores activos: " + panel.contarActivos());
        System.out.printf("Promedio de lecturas: %.2f%n", panel.calcularPromedioLecturas());

        Sensor s01 = panel.buscarSensor("S01");
        System.out.println("Buscar S01: " + (s01 != null ? s01.mostrarInformacion() : "No encontrado"));

        Sensor s99 = panel.buscarSensor("S99");
        if (s99 == null) {
            System.out.println("Buscar S99: el sensor no existe (null)");
        }

        System.out.println("Sensor con mayor lectura: " + panel.obtenerMayorLectura().mostrarInformacion());
    }
}
