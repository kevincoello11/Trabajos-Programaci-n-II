package usuariossistema;

public class Cliente extends Usuario {

    private String plan;

    public Cliente(String username, String correo, String plan) {
        super(username, correo);
        this.plan = plan;
    }

    public Cliente(String username, String correo) {
        this(username, correo, "Básico");
    }

    @Override
    public String obtenerPermisos() {
        return "Lectura de su propia cuenta";
    }

    @Override
    public String mostrarInformacion() {
        return "[Cliente] " + super.mostrarInformacion() + " | Plan: " + plan
                + " | Permisos: " + obtenerPermisos();
    }
}
