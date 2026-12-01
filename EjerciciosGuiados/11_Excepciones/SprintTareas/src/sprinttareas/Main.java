package sprinttareas;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Sprint sprint = null;

        System.out.println("=== SPRINT CON LÍMITE DE TAREAS ===");

        // Crear el sprint (se repite si la capacidad es inválida)
        while (sprint == null) {
            try {
                System.out.print("Nombre del sprint: ");
                String nombre = sc.nextLine();
                double capacidad = leerDouble("Capacidad máxima de horas: ");
                sprint = new Sprint(nombre, capacidad);
            } catch (IllegalArgumentException e) {
                System.out.println("Dato inválido: " + e.getMessage() + ". Intenta de nuevo.");
            }
        }

        int opcion;
        do {
            System.out.println("\n1. Agregar tarea");
            System.out.println("2. Ver resumen del sprint");
            System.out.println("0. Salir");
            opcion = (int) leerDouble("Opción: ");

            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Código de la tarea: ");
                        String codigo = sc.nextLine();
                        System.out.print("Título: ");
                        String titulo = sc.nextLine();
                        double horas = leerDouble("Horas: ");
                        sprint.agregarTarea(new Tarea(codigo, titulo, horas));
                        System.out.println("Tarea " + codigo + " agregada correctamente");
                    } catch (CapacidadSprintException e) {
                        System.out.println("Tarea rechazada: " + e.getMessage());
                    } catch (TareaDuplicadaException e) {
                        System.out.println("Tarea duplicada: " + e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Dato inválido: " + e.getMessage());
                    } finally {
                        System.out.println("Estado: " + sprint.obtenerCantidadTareas() + " tareas, "
                                + sprint.calcularHorasAsignadas() + " horas asignadas");
                    }
                    break;
                case 2:
                    System.out.println(sprint.generarResumen());
                    break;
                case 0:
                    System.out.println("Revisión del sprint finalizada");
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
