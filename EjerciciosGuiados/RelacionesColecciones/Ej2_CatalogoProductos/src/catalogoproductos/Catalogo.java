package catalogoproductos;

import java.util.ArrayList;

/**
 * Agregación: Catalogo ◇— Producto.
 * Los productos se crean fuera del catálogo y pueden existir sin él.
 */
public class Catalogo {

    private String nombre;
    private ArrayList<Producto> productos;

    public Catalogo(String nombre) {
        this.nombre = nombre;
        productos = new ArrayList<>();
    }

    /** Agrega un producto existente; evita códigos repetidos. */
    public boolean agregarProducto(Producto producto) {
        if (producto == null || buscarProducto(producto.getCodigo()) != null) {
            return false;
        }
        productos.add(producto);
        return true;
    }

    public Producto buscarProducto(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public boolean quitarProducto(String codigo) {
        Producto p = buscarProducto(codigo);
        return p != null && productos.remove(p);
    }

    public int obtenerCantidad() {
        return productos.size();
    }

    public String listarProductos() {
        if (productos.isEmpty()) {
            return "Catálogo '" + nombre + "' vacío.";
        }
        String resultado = "Catálogo: " + nombre + "\n";
        for (Producto p : productos) {
            resultado += "  " + p.mostrarInformacion() + "\n";
        }
        return resultado;
    }

    public String listarPorCategoria(String categoria) {
        String resultado = "";
        for (Producto p : productos) {
            if (p.getCategoria().equalsIgnoreCase(categoria)) {
                resultado += "  " + p.mostrarInformacion() + "\n";
            }
        }
        return resultado.isEmpty() ? "  (sin productos)" : resultado;
    }
}
