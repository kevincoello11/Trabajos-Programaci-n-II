package comprasegura;

public class Main {

    public static void main(String[] args) {
        ProcesadorCompra procesador = new ProcesadorCompra();

        // Prueba 1: saldo 100 y compra 40 -> éxito, saldo 60
        System.out.println("=== Prueba 1: compra exitosa ===");
        try {
            Cliente cliente = new Cliente("Ana", 100);
            Compra compra = new Compra("C-01", 40);
            System.out.println(procesador.procesar(cliente, compra));
        } catch (SaldoInsuficienteException e) {
            System.out.println("No se pudo procesar: " + e.getMessage());
        } catch (MontoInvalidoException e) {
            System.out.println("Monto inválido: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            System.out.println("Fin de la prueba de compra\n");
        }

        // Prueba 2: saldo 50 y compra 80 -> SaldoInsuficienteException
        System.out.println("=== Prueba 2: saldo insuficiente ===");
        Cliente luis = null;
        try {
            luis = new Cliente("Luis", 50);
            Compra compra = new Compra("C-02", 80);
            System.out.println(procesador.procesar(luis, compra));
        } catch (SaldoInsuficienteException e) {
            System.out.println("No se pudo procesar: " + e.getMessage());
        } catch (MontoInvalidoException e) {
            System.out.println("Monto inválido: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            if (luis != null) {
                System.out.println("Saldo de Luis sin cambios: $" + luis.getSaldo());
            }
            System.out.println("Fin de la prueba de compra\n");
        }

        // Prueba 3: cliente con saldo -10 -> IllegalArgumentException
        System.out.println("=== Prueba 3: saldo negativo ===");
        try {
            Cliente cliente = new Cliente("Pedro", -10);
            System.out.println(procesador.procesar(cliente, new Compra("C-03", 5)));
        } catch (SaldoInsuficienteException e) {
            System.out.println("No se pudo procesar: " + e.getMessage());
        } catch (MontoInvalidoException e) {
            System.out.println("Monto inválido: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            System.out.println("Fin de la prueba de compra\n");
        }

        // Prueba 4 (desafío): compra con total 0 -> MontoInvalidoException
        System.out.println("=== Prueba 4: monto inválido (desafío) ===");
        try {
            Cliente cliente = new Cliente("Sofía", 200);
            System.out.println(procesador.procesar(cliente, new Compra("C-04", 0)));
        } catch (SaldoInsuficienteException e) {
            System.out.println("No se pudo procesar: " + e.getMessage());
        } catch (MontoInvalidoException e) {
            System.out.println("Monto inválido: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            System.out.println("Fin de la prueba de compra");
        }
    }
}
