package gestionvehiculos;

public class Motocicleta extends Vehiculo {

    private int cilindraje;
    private boolean tieneSidecar;

    public Motocicleta(String placa, String marca, String modelo, int anio, Propietario propietario,
            int cilindraje, boolean tieneSidecar) {
        super(placa, marca, modelo, anio, propietario);
        this.cilindraje = cilindraje;
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public String obtenerTipo() {
        return "Motocicleta";
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion()
                + "\n   Cilindraje: " + cilindraje + " cc | Sidecar: " + (tieneSidecar ? "Sí" : "No");
    }
}
