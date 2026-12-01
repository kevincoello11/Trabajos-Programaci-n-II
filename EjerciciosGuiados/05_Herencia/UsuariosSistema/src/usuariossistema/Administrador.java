package usuariossistema;

public class Administrador extends Usuario {

    private int nivelAdministracion;

    public Administrador(String username, String correo, int nivelAdministracion) {
        super(username, correo);
        this.nivelAdministracion = nivelAdministracion;
    }

    public Administrador(String username, String correo) {
        this(username, correo, 1);
    }

    @Override
    public String obtenerPermisos() {
        return "Lectura, Escritura, Eliminación, Gestión de usuarios";
    }

    @Override
    public String mostrarInformacion() {
        return "[Administrador] " + super.mostrarInformacion() + " | Nivel: " + nivelAdministracion
                + " | Permisos: " + obtenerPermisos();
    }
}
