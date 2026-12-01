package dispositivospolimorficos;

import java.util.ArrayList;

/** Recorre una sola colección del tipo abstracto, sin conocer el tipo concreto. */
public class EstacionControl {

    private ArrayList<DispositivoIndustrial> dispositivos;

    public EstacionControl() {
        dispositivos = new ArrayList<>();
    }

    public void agregarDispositivo(DispositivoIndustrial d) {
        if (d != null) {
            dispositivos.add(d);
        }
    }

    public int contarDispositivos() {
        return dispositivos.size();
    }

    public double calcularConsumoTotal() {
        double total = 0;
        for (DispositivoIndustrial d : dispositivos) {
            total += d.calcularConsumo(); // llamada polimórfica
        }
        return total;
    }

    public String generarReporteOperaciones() {
        if (dispositivos.isEmpty()) {
            return "No hay dispositivos registrados.";
        }
        String resultado = "";
        for (DispositivoIndustrial d : dispositivos) {
            resultado += d.ejecutarOperacion()
                    + " | Consumo: " + String.format("%.2f", d.calcularConsumo()) + " kW\n";
        }
        return resultado;
    }

    public String listarDispositivos() {
        String resultado = "";
        for (DispositivoIndustrial d : dispositivos) {
            resultado += d.mostrarInformacion() + "\n";
        }
        return resultado;
    }

    // Desafío
    public DispositivoIndustrial obtenerMayorConsumo() {
        DispositivoIndustrial mayor = null;
        for (DispositivoIndustrial d : dispositivos) {
            if (mayor == null || d.calcularConsumo() > mayor.calcularConsumo()) {
                mayor = d;
            }
        }
        return mayor;
    }
}
