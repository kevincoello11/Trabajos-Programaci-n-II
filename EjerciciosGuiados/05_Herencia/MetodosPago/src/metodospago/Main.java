package metodospago;

public class Main {

    public static void main(String[] args) {
        MetodoPago base = new MetodoPago("Genérico", 500);
        MetodoPago pago1 = new Tarjeta("Ana", 1000, "****1234");
        MetodoPago pago2 = new Transferencia("Luis", 2000, "Banco X");
        MetodoPago pago3 = new BilleteraDigital("Sofía", 800, "PayPal");
        MetodoPago pago4 = new PagoContraEntrega("Pedro", 300, "Av. Amazonas N24");

        double monto = 100;

        System.out.println("=== COMISIONES PARA EL MISMO MONTO ($" + monto + ") ===");
        System.out.printf("Base:          $%.2f%n", base.calcularComision(monto));
        System.out.printf("Tarjeta:       $%.2f%n", pago1.calcularComision(monto));
        System.out.printf("Transferencia: $%.2f%n", pago2.calcularComision(monto));
        System.out.printf("Billetera:     $%.2f%n", pago3.calcularComision(monto));
        System.out.printf("Contra entrega:$%.2f%n", pago4.calcularComision(monto));

        Compra compra1 = new Compra(monto, pago1);
        Compra compra2 = new Compra(monto, pago2);
        Compra compra3 = new Compra(monto, pago3);
        Compra compra4 = new Compra(monto, pago4);

        System.out.println("\n=== COMPRAS ===");
        System.out.println(compra1.mostrarInformacion());
        System.out.println(compra2.mostrarInformacion());
        System.out.println(compra3.mostrarInformacion());
        System.out.println(compra4.mostrarInformacion());
    }
}
