package dispositivospolimorficos;

public abstract class DispositivoIndustrial {

    private String codigo;
    private String nombre;
    private boolean activo;

    public DispositivoIndustrial(String codigo, String nombre, boolean activo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.activo = activo;
    }

    public abstract String ejecutarOperacion();

    /** Consumo estimado en kW. */
    public abstract double calcularConsumo();

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isActivo() {
        return activo;
    }

    public String mostrarInformacion() {
        return codigo + " - " + nombre + " - Activo: " + (activo ? "Sí" : "No");
    }
}
