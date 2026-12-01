package dispositivosindustriales;

public class Actuador extends Dispositivo {

    private double posicion;
    private double potencia;

    public Actuador(String codigo, String nombre, boolean activo, double posicion, double potencia) {
        super(codigo, nombre, activo);
        this.posicion = posicion;
        this.potencia = potencia;
    }

    @Override
    public String obtenerEstadoOperacion() {
        if (!isActivo()) {
            return "Actuador detenido";
        }
        return "Actuador en posición " + posicion + "% consumiendo " + potencia + " kW";
    }

    @Override
    public String mostrarInformacion() {
        return "[Actuador] " + super.mostrarInformacion() + " | Posición: " + posicion + "% | Potencia: " + potencia + " kW";
    }
}
