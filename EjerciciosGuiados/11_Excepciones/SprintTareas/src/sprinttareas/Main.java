package sprinttareas;

public class Main {

    public static void main(String[] args) {
        Sprint sprint = new Sprint("Sprint 5", 20);

        // Prueba 1: capacidad 20, agregar 8 y 10 -> permitido
        System.out.println("=== Prueba 1: tareas dentro de la capacidad ===");
        try {
            sprint.agregarTarea(new Tarea("T1", "Login", 8));
            sprint.agregarTarea(new Tarea("T2", "Reportes", 10));
            System.out.println("Tareas T1 y T2 agregadas correctamente");
        } catch (CapacidadSprintException e) {
            System.out.println("Tarea rechazada: " + e.getMessage());
        } catch (TareaDuplicadaException e) {
            System.out.println("Tarea duplicada: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            System.out.println(sprint.generarResumen() + "\n");
        }

        // Prueba 2: intentar agregar 5 -> rechazado y la lista no cambia
        System.out.println("=== Prueba 2: capacidad excedida ===");
        try {
            sprint.agregarTarea(new Tarea("T3", "Notificaciones", 5));
        } catch (CapacidadSprintException e) {
            System.out.println("Tarea rechazada: " + e.getMessage());
        } catch (TareaDuplicadaException e) {
            System.out.println("Tarea duplicada: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            System.out.println("¿T3 quedó en la lista? " + sprint.existeTarea("T3"));
            System.out.println("Cantidad de tareas: " + sprint.obtenerCantidadTareas() + "\n");
        }

        // Prueba 3: tarea con -2 horas -> IllegalArgumentException
        System.out.println("=== Prueba 3: horas negativas ===");
        try {
            sprint.agregarTarea(new Tarea("T4", "Pruebas", -2));
        } catch (CapacidadSprintException e) {
            System.out.println("Tarea rechazada: " + e.getMessage());
        } catch (TareaDuplicadaException e) {
            System.out.println("Tarea duplicada: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            System.out.println("Revisión del sprint finalizada\n");
        }

        // Prueba 4 (desafío): código repetido -> TareaDuplicadaException
        System.out.println("=== Prueba 4: tarea duplicada (desafío) ===");
        try {
            sprint.agregarTarea(new Tarea("T1", "Login v2", 1));
        } catch (CapacidadSprintException e) {
            System.out.println("Tarea rechazada: " + e.getMessage());
        } catch (TareaDuplicadaException e) {
            System.out.println("Tarea duplicada: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            System.out.println(sprint.generarResumen());
        }
    }
}
