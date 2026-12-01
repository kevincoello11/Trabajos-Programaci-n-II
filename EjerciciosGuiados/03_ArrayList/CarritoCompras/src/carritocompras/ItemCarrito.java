package carritocompras;

/**
 * ItemCarrito se asocia con un Producto (que existe por sí solo).
 * Los ItemCarrito solo los crea el Carrito (composición).
 */
public class ItemCarrito {

    private Producto producto;
    private int cantidad;

    public ItemCarrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public String mostrarInformacion() {
        return producto.getNombre() + " x" + cantidad + " = $" + String.format("%.2f", calcularSubtotal());
    }
}
