package dispositivospolimorficos;

public class ControladorIndustrial extends DispositivoIndustrial {

    private static final double CONSUMO_BASE = 0.2;      // kW
    private static final double CONSUMO_POR_CANAL = 0.05; // kW

    private int canales;

    public ControladorIndustrial(String codigo, String nombre, boolean activo, int canales) {
        super(codigo, nombre, activo);
        this.canales = canales;
    }

    @Override
    public String ejecutarOperacion() {
        if (!isActivo()) {
            return "[Controlador] " + getCodigo() + " fuera de línea";
        }
        return "[Controlador] " + getCodigo() + " (" + getNombre() + ") supervisando " + canales + " canales";
    }

    /** Consumo base + consumo por cada canal. */
    @Override
    public double calcularConsumo() {
        return isActivo() ? CONSUMO_BASE + canales * CONSUMO_POR_CANAL : 0;
    }
}
