package notificaciones;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        GestorNotificaciones gestor = new GestorNotificaciones();

        System.out.println("=== SISTEMA POLIMÓRFICO DE NOTIFICACIONES ===");
        int opcion;
        do {
            System.out.println("\n1. Crear notificación Email");
            System.out.println("2. Crear notificación SMS");
            System.out.println("3. Crear notificación Push");
            System.out.println("4. Previsualizar notificaciones");
            System.out.println("5. Enviar todas");
            System.out.println("0. Salir");
            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1:
                    gestor.agregar(new NotificacionEmail(
                            leerTexto("Correo del destinatario: "),
                            leerTexto("Mensaje: "),
                            leerTexto("Asunto: ")));
                    System.out.println("Email agregado. Total: " + gestor.contarNotificaciones());
                    break;
                case 2:
                    gestor.agregar(new NotificacionSMS(
                            leerTexto("Número del destinatario: "),
                            leerTexto("Mensaje: "),
                            leerTexto("Remitente: ")));
                    System.out.println("SMS agregado. Total: " + gestor.contarNotificaciones());
                    break;
                case 3:
                    gestor.agregar(new NotificacionPush(
                            leerTexto("Usuario destinatario: "),
                            leerTexto("Mensaje: "),
                            leerTexto("Aplicación de origen: ")));
                    System.out.println("Push agregada. Total: " + gestor.contarNotificaciones());
                    break;
                case 4:
                    System.out.println("Notificaciones registradas: " + gestor.contarNotificaciones());
                    System.out.println(gestor.previsualizarTodas());
                    break;
                case 5:
                    System.out.println(gestor.enviarTodas());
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
