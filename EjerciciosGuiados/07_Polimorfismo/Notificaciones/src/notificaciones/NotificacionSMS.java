package notificaciones;

public class NotificacionSMS extends Notificacion {

    private String numeroRemitente;

    public NotificacionSMS(String destinatario, String mensaje, String numeroRemitente) {
        super(destinatario, mensaje);
        this.numeroRemitente = numeroRemitente;
    }

    @Override
    public String enviar() {
        // Un SMS se limita a 160 caracteres
        String texto = getMensaje();
        if (texto.length() > 160) {
            texto = texto.substring(0, 157) + "...";
        }
        return "[SMS] De " + numeroRemitente + " al número " + getDestinatario()
                + " (" + texto.length() + " caracteres): " + texto;
    }
}
