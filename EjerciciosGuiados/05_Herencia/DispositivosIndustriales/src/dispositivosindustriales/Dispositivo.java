package dispositivosindustriales;

public class Dispositivo {

    private String codigo;
    private String nombre;
    private boolean activo;

    public Dispositivo(String codigo, String nombre, boolean activo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isActivo() {
        return activo;
    }

    public String obtenerEstadoOperacion() {
        return activo ? "Dispositivo en funcionamiento" : "Dispositivo apagado";
    }

    public String mostrarInformacion() {
        return codigo + " - " + nombre + " - " + (activo ? "Activo" : "Inactivo");
    }
}
