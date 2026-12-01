package carritocompras;

import java.util.ArrayList;

/**
 * Composición: Carrito ◆— ItemCarrito.
 * El carrito crea internamente los ítems en agregarProducto().
 */
public class Carrito {

    private ArrayList<ItemCarrito> items;

    public Carrito() {
        items = new ArrayList<>();
    }

    /**
     * Crea el ItemCarrito dentro del carrito. Retorna false si la cantidad
     * es menor o igual a cero (desafío adicional).
     */
    public boolean agregarProducto(Producto producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            return false;
        }
        items.add(new ItemCarrito(producto, cantidad));
        return true;
    }

    public int obtenerCantidadItems() {
        return items.size();
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemCarrito item : items) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public boolean eliminarItem(int posicion) {
        if (posicion >= 0 && posicion < items.size()) {
            items.remove(posicion);
            return true;
        }
        return false;
    }

    // Desafío adicional
    public ItemCarrito obtenerItemMayorSubtotal() {
        ItemCarrito mayor = null;
        for (ItemCarrito item : items) {
            if (mayor == null || item.calcularSubtotal() > mayor.calcularSubtotal()) {
                mayor = item;
            }
        }
        return mayor;
    }

    public String mostrarResumen() {
        if (items.isEmpty()) {
            return "El carrito está vacío.\nTotal: $0.00";
        }
        String resultado = "";
        for (int i = 0; i < items.size(); i++) {
            resultado += "[" + i + "] " + items.get(i).mostrarInformacion() + "\n";
        }
        resultado += "Total: $" + String.format("%.2f", calcularTotal());
        return resultado;
    }
}
