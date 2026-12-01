package lecturasrango;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        SistemaAdquisicion sistema = new SistemaAdquisicion();
        SensorRango sensor = null;

        System.out.println("=== LECTURAS FUERA DE RANGO ===");

        // Configurar el sensor (se repite si el rango es inválido)
        while (sensor == null) {
            try {
                System.out.print("Código del sensor: ");
                String codigo = sc.nextLine();
                double minimo = leerDouble("Valor mínimo del rango: ");
                double maximo = leerDouble("Valor máximo del rango: ");
                sensor = new SensorRango(codigo, minimo, maximo);
                System.out.println("Sensor " + codigo + " configurado de " + minimo + " a " + maximo);
            } catch (IllegalArgumentException e) {
                System.out.println("Configuración inválida: " + e.getMessage() + ". Intenta de nuevo.");
            }
        }

        int opcion;
        do {
            System.out.println("\n1. Registrar lectura");
            System.out.println("2. " + (sensor.isActivo() ? "Deshabilitar" : "Habilitar") + " sensor");
            System.out.println("3. Ver lectura actual");
            System.out.println("0. Salir");
            opcion = (int) leerDouble("Opción: ");

            switch (opcion) {
                case 1:
                    try {
                        double valor = leerDouble("Valor de la lectura: ");
                        System.out.println(sistema.adquirir(sensor, valor));
                    } catch (LecturaFueraRangoException e) {
                        System.out.println("Medición rechazada: " + e.getMessage());
                    } catch (SensorDeshabilitadoException e) {
                        System.out.println("Sensor deshabilitado: " + e.getMessage());
                    } finally {
                        System.out.println("Lectura actual: " + sensor.getLecturaActual());
                        System.out.println("Ciclo de adquisición finalizado");
                    }
                    break;
                case 2:
                    if (sensor.isActivo()) {
                        sensor.deshabilitar();
                        System.out.println("Sensor deshabilitado");
                    } else {
                        sensor.habilitar();
                        System.out.println("Sensor habilitado");
                    }
                    break;
                case 3:
                    System.out.println("Lectura actual de " + sensor.getCodigo() + ": " + sensor.getLecturaActual()
                            + " (" + (sensor.isActivo() ? "activo" : "inactivo") + ")");
                    break;
                case 0:
                    System.out.println("Programa finalizado");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    /** Pide un número hasta que el usuario escriba uno válido. */
    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                System.out.println("Error: '" + texto + "' no es un número válido.");
            }
        }
    }
}
