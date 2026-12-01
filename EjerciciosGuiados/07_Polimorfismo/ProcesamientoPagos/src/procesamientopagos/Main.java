package procesamientopagos;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ProcesadorPagos procesador = new ProcesadorPagos();
        // MetodoPago m = new MetodoPago("X", "Y"); // ERROR: MetodoPago es abstracta

        System.out.println("=== PROCESAMIENTO POLIMÓRFICO DE PAGOS ===");
        int opcion;
        do {
            System.out.println("\n1. Agregar tarjeta de crédito");
            System.out.println("2. Agregar transferencia bancaria");
            System.out.println("3. Agregar billetera digital");
            System.out.println("4. Calcular comisiones para un monto");
            System.out.println("0. Salir");
            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1:
                case 2:
                case 3: {
                    String titular = leerTexto("Titular: ");
                    String referencia = leerTexto("Referencia: ");
                    MetodoPago metodo; // referencia del tipo abstracto
                    if (opcion == 1) {
                        metodo = new TarjetaCredito(titular, referencia, leerDouble("Porcentaje de comisión (%): "));
                    } else if (opcion == 2) {
                        metodo = new TransferenciaBancaria(titular, referencia, leerDouble("Tarifa fija ($): "));
                    } else {
                        metodo = new BilleteraDigital(titular, referencia, leerDouble("Porcentaje de comisión (%): "));
                    }
                    procesador.agregarMetodo(metodo);
                    System.out.println("Agregado: " + metodo.mostrarInformacion());
                    break;
                }
                case 4: {
                    if (procesador.contarMetodos() == 0) {
                        System.out.println("Primero agrega al menos un método de pago.");
                        break;
                    }
                    double monto = leerDouble("Monto de la compra: ");
                    System.out.println(procesador.generarResumen(monto));
                    System.out.printf("Comisión total: $%.2f%n", procesador.calcularComisionTotal(monto));
                    MetodoPago menor = procesador.obtenerMetodoMenorComision(monto);
                    System.out.println("Método con menor comisión: " + menor.mostrarInformacion());
                    break;
                }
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
