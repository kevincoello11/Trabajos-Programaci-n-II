package notificaciones;

import java.util.ArrayList;

/** Agregación con ArrayList<Notificacion>; no usa instanceof ni if por tipo. */
public class GestorNotificaciones {

    private ArrayList<Notificacion> notificaciones;

    public GestorNotificaciones() {
        notificaciones = new ArrayList<>();
    }

    public void agregar(Notificacion notificacion) {
        if (notificacion != null) {
            notificaciones.add(notificacion);
        }
    }

    public String enviarTodas() {
        if (notificaciones.isEmpty()) {
            return "No hay notificaciones para enviar.";
        }
        String resultado = "";
        for (Notificacion n : notificaciones) {
            resultado += n.enviar() + "\n"; // llamada polimórfica
        }
        return resultado;
    }

    // Desafío
    public int contarNotificaciones() {
        return notificaciones.size();
    }

    // Desafío: muestra sin enviar
    public String previsualizarTodas() {
        if (notificaciones.isEmpty()) {
            return "No hay notificaciones registradas.";
        }
        String resultado = "";
        for (int i = 0; i < notificaciones.size(); i++) {
            resultado += (i + 1) + ". " + notificaciones.get(i).mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
