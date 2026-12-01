package gestionvehiculos;

import java.util.ArrayList;

/** Registro de vehículos con ArrayList (acepta Automovil y Motocicleta). */
public class RegistroVehiculos {

    private ArrayList<Vehiculo> vehiculos;

    public RegistroVehiculos() {
        vehiculos = new ArrayList<>();
    }

    public void registrarVehiculo(Vehiculo vehiculo) {
        if (vehiculo != null) {
            vehiculos.add(vehiculo);
        }
    }

    public Vehiculo buscarPorPlaca(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    public String listarPorPropietario(String cedula) {
        String resultado = "";
        for (Vehiculo v : vehiculos) {
            if (v.getPropietario() != null && v.getPropietario().getCedula().equals(cedula)) {
                resultado += "- " + v.obtenerTipo() + " " + v.getPlaca() + "\n";
            }
        }
        return resultado.isEmpty() ? "Sin vehículos registrados." : resultado;
    }

    public int obtenerCantidad() {
        return vehiculos.size();
    }

    public String mostrarTodos() {
        String resultado = "";
        for (Vehiculo v : vehiculos) {
            resultado += v.mostrarInformacion() + "\n\n";
        }
        return resultado;
    }
}
