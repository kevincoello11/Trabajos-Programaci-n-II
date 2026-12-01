package gestionvehiculos;

public class Automovil extends Vehiculo {

    private int numeroPuertas;
    private String tipoCombustible;

    public Automovil(String placa, String marca, String modelo, int anio, Propietario propietario,
            int numeroPuertas, String tipoCombustible) {
        super(placa, marca, modelo, anio, propietario);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public String obtenerTipo() {
        return "Automóvil";
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion()
                + "\n   Puertas: " + numeroPuertas + " | Combustible: " + tipoCombustible;
    }
}
