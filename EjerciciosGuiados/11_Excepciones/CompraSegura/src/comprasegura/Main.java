package comprasegura;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ProcesadorCompra procesador = new ProcesadorCompra();
        Cliente cliente = null;

        System.out.println("=== COMPRA SEGURA ===");

        // Registrar al cliente (se repite si el saldo es inválido)
        while (cliente == null) {
            try {
                System.out.print("Nombre del cliente: ");
                String nombre = sc.nextLine();
                double saldo = leerDouble("Saldo inicial: ");
                cliente = new Cliente(nombre, saldo);
                System.out.println("Cliente registrado: " + cliente.getNombre()
                        + " con saldo $" + String.format("%.2f", cliente.getSaldo()));
            } catch (IllegalArgumentException e) {
                System.out.println("Dato inválido: " + e.getMessage() + ". Intenta de nuevo.");
            }
        }

        // Procesar compras hasta que el usuario decida salir
        String continuar = "s";
        while (continuar.equalsIgnoreCase("s")) {
            System.out.println();
            try {
                System.out.print("Código de la compra: ");
                String codigo = sc.nextLine();
                double total = leerDouble("Total de la compra: ");
                Compra compra = new Compra(codigo, total);
                System.out.println(procesador.procesar(cliente, compra));
            } catch (SaldoInsuficienteException e) {
                System.out.println("No se pudo procesar: " + e.getMessage());
            } catch (MontoInvalidoException e) {
                System.out.println("Monto inválido: " + e.getMessage());
            } finally {
                System.out.println("Saldo actual: $" + String.format("%.2f", cliente.getSaldo()));
                System.out.println("Fin de la prueba de compra");
            }
            System.out.print("\n¿Desea registrar otra compra? (s/n): ");
            continuar = sc.nextLine().trim();
        }

        System.out.println("Programa finalizado.");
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
