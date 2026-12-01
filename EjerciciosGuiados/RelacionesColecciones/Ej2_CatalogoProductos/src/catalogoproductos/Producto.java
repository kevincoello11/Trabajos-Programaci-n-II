package catalogoproductos;

public class Producto {

    private String codigo;
    private String nombre;
    private String categoria;
    private double precio;

    public Producto(String codigo, String nombre, String categoria, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public String mostrarInformacion() {
        return codigo + " | " + nombre + " | " + categoria + " | $" + String.format("%.2f", precio);
    }
}
