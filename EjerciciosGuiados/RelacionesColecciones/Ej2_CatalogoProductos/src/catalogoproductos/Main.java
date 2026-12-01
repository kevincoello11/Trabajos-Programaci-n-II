package catalogoproductos;

public class Main {

    public static void main(String[] args) {
        // Los productos existen antes que el catálogo
        Producto p1 = new Producto("P01", "Laptop Lenovo", "Tecnología", 750.00);
        Producto p2 = new Producto("P02", "Mouse inalámbrico", "Tecnología", 18.50);
        Producto p3 = new Producto("P03", "Silla ergonómica", "Oficina", 129.99);
        Producto p4 = new Producto("P04", "Lámpara LED", "Oficina", 22.00);

        Catalogo catalogo = new Catalogo("Tienda Digital 2026");
        System.out.println(catalogo.listarProductos());

        catalogo.agregarProducto(p1);
        catalogo.agregarProducto(p2);
        catalogo.agregarProducto(p3);
        catalogo.agregarProducto(p4);
        System.out.println("Agregar P01 repetido: " + catalogo.agregarProducto(p1));

        System.out.println("\n" + catalogo.listarProductos());
        System.out.println("Productos de Oficina:\n" + catalogo.listarPorCategoria("Oficina"));

        // Agregación: al quitar el producto del catálogo, el objeto sigue existiendo
        catalogo.quitarProducto("P02");
        System.out.println("Tras quitar P02 hay " + catalogo.obtenerCantidad() + " productos.");
        System.out.println("P02 sigue existiendo fuera del catálogo: " + p2.mostrarInformacion());

        // Incluso si el catálogo desaparece, los productos siguen existiendo
        catalogo = null;
        System.out.println("Catálogo eliminado; P01 sigue existiendo: " + p1.mostrarInformacion());
    }
}
