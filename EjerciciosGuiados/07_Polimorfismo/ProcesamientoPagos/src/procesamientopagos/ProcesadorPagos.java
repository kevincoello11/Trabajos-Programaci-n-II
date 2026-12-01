package procesamientopagos;

import java.util.ArrayList;

/**
 * Agregación: los métodos de pago se crean fuera y se agregan.
 * Trabaja solo con el tipo abstracto MetodoPago (sin instanceof).
 */
public class ProcesadorPagos {

    private ArrayList<MetodoPago> metodos;

    public ProcesadorPagos() {
        metodos = new ArrayList<>();
    }

    public void agregarMetodo(MetodoPago metodo) {
        if (metodo != null) {
            metodos.add(metodo);
        }
    }

    public int contarMetodos() {
        return metodos.size();
    }

    public double calcularComisionTotal(double monto) {
        double total = 0;
        for (MetodoPago metodo : metodos) {
            total += metodo.calcularComision(monto); // llamada polimórfica
        }
        return total;
    }

    public String generarResumen(double monto) {
        if (metodos.isEmpty()) {
            return "No hay métodos de pago registrados.";
        }
        String resultado = "Resumen para un monto de $" + String.format("%.2f", monto) + ":\n";
        for (MetodoPago metodo : metodos) {
            resultado += metodo.mostrarInformacion()
                    + "\n   -> Comisión: $" + String.format("%.2f", metodo.calcularComision(monto)) + "\n";
        }
        return resultado;
    }

    // Desafío
    public MetodoPago obtenerMetodoMenorComision(double monto) {
        MetodoPago menor = null;
        for (MetodoPago metodo : metodos) {
            if (menor == null || metodo.calcularComision(monto) < menor.calcularComision(monto)) {
                menor = metodo;
            }
        }
        return menor;
    }
}
