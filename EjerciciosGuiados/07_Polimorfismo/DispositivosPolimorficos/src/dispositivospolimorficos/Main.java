package dispositivospolimorficos;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EstacionControl estacion = new EstacionControl();
        // DispositivoIndustrial d = new DispositivoIndustrial(...); // ERROR: es abstracta

        System.out.println("=== OPERACIÓN POLIMÓRFICA DE DISPOSITIVOS INDUSTRIALES ===");
        int opcion;
        do {
            System.out.println("\n1. Agregar sensor");
            System.out.println("2. Agregar actuador");
            System.out.println("3. Agregar controlador");
            System.out.println("4. Ejecutar operaciones y ver consumo");
            System.out.println("0. Salir");
            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1:
                case 2:
                case 3: {
                    String codigo = leerTexto("Código: ");
                    String nombre = leerTexto("Nombre: ");
                    boolean activo = leerSiNo("¿Está activo? (s/n): ");
                    DispositivoIndustrial d; // referencia del tipo abstracto
                    if (opcion == 1) {
                        double lectura = leerDouble("Lectura: ");
                        String unidad = leerTexto("Unidad: ");
                        d = new SensorIndustrial(codigo, nombre, activo, lectura, unidad);
                    } else if (opcion == 2) {
                        d = new ActuadorIndustrial(codigo, nombre, activo, leerDouble("Potencia (kW): "));
                    } else {
                        d = new ControladorIndustrial(codigo, nombre, activo, leerEntero("Número de canales: "));
                    }
                    estacion.agregarDispositivo(d);
                    System.out.println("Agregado: " + d.mostrarInformacion());
                    break;
                }
                case 4:
                    System.out.println(estacion.generarReporteOperaciones());
                    if (estacion.contarDispositivos() > 0) {
                        System.out.printf("Consumo total: %.2f kW%n", estacion.calcularConsumoTotal());
                        System.out.println("Mayor consumo: " + estacion.obtenerMayorConsumo().mostrarInformacion());
                    }
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    private static boolean leerSiNo(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje).toLowerCase();
            if (texto.equals("s") || texto.equals("si") || texto.equals("sí")) {
                return true;
            }
            if (texto.equals("n") || texto.equals("no")) {
                return false;
            }
            System.out.println("Responde s o n.");
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje).replace(",", ".");
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                System.out.println("Error: '" + texto + "' no es un número válido.");
            }
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Error: '" + texto + "' no es un número entero.");
            }
        }
    }
}
