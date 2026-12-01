package dispositivospolimorficos;

public class ActuadorIndustrial extends DispositivoIndustrial {

    private double potencia; // kW

    public ActuadorIndustrial(String codigo, String nombre, boolean activo, double potencia) {
        super(codigo, nombre, activo);
        this.potencia = potencia;
    }

    @Override
    public String ejecutarOperacion() {
        if (!isActivo()) {
            return "[Actuador] " + getCodigo() + " detenido";
        }
        return "[Actuador] " + getCodigo() + " accionando " + getNombre() + " con " + potencia + " kW";
    }

    /** Consume toda su potencia cuando está activo. */
    @Override
    public double calcularConsumo() {
        return isActivo() ? potencia : 0;
    }
}
