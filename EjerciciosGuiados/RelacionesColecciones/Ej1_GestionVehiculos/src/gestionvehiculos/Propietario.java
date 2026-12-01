package gestionvehiculos;

public class Propietario {

    private String cedula;
    private String nombre;
    private String telefono;

    public Propietario(String cedula, String nombre, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String mostrarInformacion() {
        return nombre + " (C.I. " + cedula + ", Tel. " + telefono + ")";
    }
}
