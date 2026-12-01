package usuariossistema;

/** Desafío adicional: nueva subclase agregada sin modificar SistemaUsuarios. */
public class Soporte extends Usuario {

    private String turno;

    public Soporte(String username, String correo, String turno) {
        super(username, correo);
        this.turno = turno;
    }

    @Override
    public String obtenerPermisos() {
        return "Lectura, Gestión de tickets, Restablecer contraseñas";
    }

    @Override
    public String mostrarInformacion() {
        return "[Soporte] " + super.mostrarInformacion() + " | Turno: " + turno
                + " | Permisos: " + obtenerPermisos();
    }
}
