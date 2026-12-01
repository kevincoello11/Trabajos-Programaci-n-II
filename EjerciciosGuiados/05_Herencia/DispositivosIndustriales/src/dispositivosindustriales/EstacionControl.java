package dispositivosindustriales;

import java.util.ArrayList;

/**
 * Agregación: EstacionControl ◇— Dispositivo.
 * Los dispositivos se crean fuera y se agregan por referencia.
 */
public class EstacionControl {

    private ArrayList<Dispositivo> dispositivos;

    public EstacionControl() {
        dispositivos = new ArrayList<>();
    }

    public void agregarDispositivo(Dispositivo dispositivo) {
        if (dispositivo != null) {
            dispositivos.add(dispositivo);
        }
    }

    public Dispositivo buscarDispositivo(String codigo) {
        for (Dispositivo d : dispositivos) {
            if (d.getCodigo().equals(codigo)) {
                return d;
            }
        }
        return null;
    }

    public int contarActivos() {
        int contador = 0;
        for (Dispositivo d : dispositivos) {
            if (d.isActivo()) {
                contador++;
            }
        }
        return contador;
    }

    public String mostrarDispositivos() {
        String resultado = "";
        for (Dispositivo d : dispositivos) {
            resultado += d.mostrarInformacion() + "\n   -> " + d.obtenerEstadoOperacion() + "\n";
        }
        return resultado;
    }
}
