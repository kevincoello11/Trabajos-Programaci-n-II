package carritocompras;

public class Main {

    public static void main(String[] args) {
        Producto p1 = new Producto("P01", "Mouse", 25.50);
        Producto p2 = new Producto("P02", "Teclado", 40.00);
        Producto p3 = new Producto("P03", "Monitor", 180.00);

        Carrito carrito = new Carrito();

        System.out.println("=== CARRITO VACÍO ===");
        System.out.println("Ítems: " + carrito.obtenerCantidadItems());
        System.out.println(carrito.mostrarResumen());

        carrito.agregarProducto(p1, 2);
        carrito.agregarProducto(p2, 1);
        carrito.agregarProducto(p3, 1);

        System.out.println("\n=== DESPUÉS DE AGREGAR ===");
        System.out.println("Ítems: " + carrito.obtenerCantidadItems());
        System.out.println(carrito.mostrarResumen());

        System.out.println("\nAgregar cantidad 0: " + (carrito.agregarProducto(p2, 0) ? "agregado" : "rechazado"));

        System.out.println("Ítem de mayor subtotal: " + carrito.obtenerItemMayorSubtotal().mostrarInformacion());

        System.out.println("\nEliminar posición 1: " + carrito.eliminarItem(1));
        System.out.println("Eliminar posición 10: " + carrito.eliminarItem(10));

        System.out.println("\n=== RESUMEN FINAL ===");
        System.out.println(carrito.mostrarResumen());
    }
}
