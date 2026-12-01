package lecturasrango;

public class Main {

    public static void main(String[] args) {
        SistemaAdquisicion sistema = new SistemaAdquisicion();
        SensorRango sensor = new SensorRango("S-01", 0, 100);

        // Prueba 1 y 2: lectura 65 aceptada, luego 150 rechazada
        System.out.println("=== Pruebas 1 y 2: lectura válida y fuera de rango ===");
        try {
            System.out.println(sistema.adquirir(sensor, 65));
            System.out.println(sistema.adquirir(sensor, 150));
        } catch (LecturaFueraRangoException e) {
            System.out.println("Medición rechazada: " + e.getMessage());
        } catch (SensorDeshabilitadoException e) {
            System.out.println("Sensor deshabilitado: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Configuración inválida: " + e.getMessage());
        } finally {
            // Prueba 3: la lectura actual sigue siendo 65
            System.out.println("Lectura actual tras el error: " + sensor.getLecturaActual());
            System.out.println("Ciclo de adquisición finalizado\n");
        }

        // Prueba 4: rango 100-0 -> IllegalArgumentException
        System.out.println("=== Prueba 4: rango inválido ===");
        try {
            SensorRango invalido = new SensorRango("S-02", 100, 0);
            System.out.println(sistema.adquirir(invalido, 50));
        } catch (LecturaFueraRangoException e) {
            System.out.println("Medición rechazada: " + e.getMessage());
        } catch (SensorDeshabilitadoException e) {
            System.out.println("Sensor deshabilitado: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Configuración inválida: " + e.getMessage());
        } finally {
            System.out.println("Ciclo de adquisición finalizado\n");
        }

        // Prueba 5 (desafío): sensor deshabilitado
        System.out.println("=== Prueba 5: sensor deshabilitado (desafío) ===");
        try {
            sensor.deshabilitar();
            System.out.println(sistema.adquirir(sensor, 40));
        } catch (LecturaFueraRangoException e) {
            System.out.println("Medición rechazada: " + e.getMessage());
        } catch (SensorDeshabilitadoException e) {
            System.out.println("Sensor deshabilitado: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Configuración inválida: " + e.getMessage());
        } finally {
            System.out.println("Lectura actual: " + sensor.getLecturaActual());
            System.out.println("Ciclo de adquisición finalizado");
        }
    }
}
