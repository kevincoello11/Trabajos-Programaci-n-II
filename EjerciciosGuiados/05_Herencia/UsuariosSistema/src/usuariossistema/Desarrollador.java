package usuariossistema;

public class Desarrollador extends Usuario {

    private String lenguajePrincipal;

    public Desarrollador(String username, String correo, String lenguajePrincipal) {
        super(username, correo);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public Desarrollador(String username, String correo) {
        this(username, correo, "Java");
    }

    @Override
    public String obtenerPermisos() {
        return "Lectura, Escritura, Despliegue en pruebas";
    }

    @Override
    public String mostrarInformacion() {
        return "[Desarrollador] " + super.mostrarInformacion() + " | Lenguaje: " + lenguajePrincipal
                + " | Permisos: " + obtenerPermisos();
    }
}
