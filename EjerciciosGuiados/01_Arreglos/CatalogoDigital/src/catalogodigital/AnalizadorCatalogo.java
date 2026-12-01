package catalogodigital;

/**
 * Asociación: AnalizadorCatalogo conserva un Producto[] como atributo.
 * Los productos se crean fuera (en Main) y existen independientemente.
 */
public class AnalizadorCatalogo {

    private Producto[] productos;

    public AnalizadorCatalogo(Producto[] productos) {
        this.productos = productos;
    }

    public String listarProductos() {
        String resultado = "";
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                resultado += productos[i].mostrarInformacion() + "\n";
            }
        }
        return resultado;
    }

    public int contarDisponibles() {
        int contador = 0;
        for (Producto p : productos) {
            if (p != null && p.isDisponible()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularPrecioPromedio() {
        double suma = 0;
        int validos = 0;
        for (Producto p : productos) {
            if (p != null) {
                suma += p.getPrecio();
                validos++;
            }
        }
        if (validos == 0) {
            return 0;
        }
        return suma / validos;
    }

    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p != null && p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    // Desafío adicional
    public Producto obtenerProductoMasCaro() {
        Producto masCaro = null;
        for (Producto p : productos) {
            if (p != null && (masCaro == null || p.getPrecio() > masCaro.getPrecio())) {
                masCaro = p;
            }
        }
        return masCaro;
    }
}
