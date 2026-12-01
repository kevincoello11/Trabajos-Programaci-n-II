package dispositivosindustriales;

public class Main {

    public static void main(String[] args) {
        Dispositivo d1 = new Sensor("S01", "Temp", true, 24.5, "°C");
        Dispositivo d2 = new Sensor("S02", "Presión", false, 1.8, "bar");
        Dispositivo d3 = new Actuador("A01", "Válvula", true, 50, 2.5);
        Dispositivo d4 = new Actuador("A02", "Motor bomba", true, 80, 5.0);
        Dispositivo d5 = new Controlador("C01", "PLC Principal", true, 16);

        EstacionControl estacion = new EstacionControl();
        estacion.agregarDispositivo(d1);
        estacion.agregarDispositivo(d2);
        estacion.agregarDispositivo(d3);
        estacion.agregarDispositivo(d4);
        estacion.agregarDispositivo(d5);

        System.out.println("=== ESTACIÓN DE CONTROL ===");
        System.out.println(estacion.mostrarDispositivos());
        System.out.println("Dispositivos activos: " + estacion.contarActivos());

        Dispositivo buscado = estacion.buscarDispositivo("A01");
        System.out.println("Buscar A01: " + (buscado != null ? buscado.mostrarInformacion() : "No encontrado"));
        System.out.println("Buscar X99: " + (estacion.buscarDispositivo("X99") == null ? "No existe" : "Existe"));
    }
}
