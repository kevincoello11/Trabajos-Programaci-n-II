package dispositivospolimorficos;

public class SensorIndustrial extends DispositivoIndustrial {

    private static final double CONSUMO_SENSOR = 0.05; // kW fijo

    private double lectura;
    private String unidad;

    public SensorIndustrial(String codigo, String nombre, boolean activo, double lectura, String unidad) {
        super(codigo, nombre, activo);
        this.lectura = lectura;
        this.unidad = unidad;
    }

    @Override
    public String ejecutarOperacion() {
        if (!isActivo()) {
            return "[Sensor] " + getCodigo() + " apagado: sin medición";
        }
        return "[Sensor] " + getCodigo() + " midiendo " + getNombre() + ": " + lectura + " " + unidad;
    }

    @Override
    public double calcularConsumo() {
        return isActivo() ? CONSUMO_SENSOR : 0;
    }
}
