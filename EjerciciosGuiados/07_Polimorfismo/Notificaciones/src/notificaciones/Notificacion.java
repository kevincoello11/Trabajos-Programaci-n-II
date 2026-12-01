package notificaciones;

public abstract class Notificacion {

    private String destinatario;
    private String mensaje;

    public Notificacion(String destinatario, String mensaje) {
        this.destinatario = destinatario;
        this.mensaje = mensaje;
    }

    /** Cada canal decide cómo se envía. */
    public abstract String enviar();

    public String getDestinatario() {
        return destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String mostrarInformacion() {
        return "Para: " + destinatario + " - Mensaje: " + mensaje;
    }
}
