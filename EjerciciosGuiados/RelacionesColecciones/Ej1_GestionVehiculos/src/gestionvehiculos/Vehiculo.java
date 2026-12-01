package gestionvehiculos;

/**
 * Clase padre. Asociación: un Vehiculo tiene un Propietario,
 * que se crea fuera y puede existir sin el vehículo.
 */
public class Vehiculo {

    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private Propietario propietario;

    public Vehiculo(String placa, String marca, String modelo, int anio, Propietario propietario) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.propietario = propietario;
    }

    public String getPlaca() {
        return placa;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public String obtenerTipo() {
        return "Vehículo";
    }

    public String mostrarInformacion() {
        String datosPropietario = (propietario != null) ? propietario.mostrarInformacion() : "Sin propietario";
        return "[" + obtenerTipo() + "] Placa: " + placa + " | " + marca + " " + modelo + " (" + anio + ")"
                + "\n   Propietario: " + datosPropietario;
    }
}
