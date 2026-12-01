package gestionvehiculos;

public class Main {

    public static void main(String[] args) {
        // Los propietarios existen por sí solos (asociación)
        Propietario prop1 = new Propietario("1712345678", "Kevin Coello", "0991234567");
        Propietario prop2 = new Propietario("1798765432", "María Andrade", "0987654321");

        Vehiculo v1 = new Automovil("PBA-1234", "Toyota", "Corolla", 2020, prop1, 4, "Gasolina");
        Vehiculo v2 = new Motocicleta("IB-567A", "Yamaha", "FZ", 2022, prop1, 150, false);
        Vehiculo v3 = new Automovil("PCD-9876", "Chevrolet", "Sail", 2018, prop2, 4, "Gasolina");
        Vehiculo v4 = new Motocicleta("IC-321B", "Honda", "CB500", 2021, prop2, 500, true);

        RegistroVehiculos registro = new RegistroVehiculos();
        registro.registrarVehiculo(v1);
        registro.registrarVehiculo(v2);
        registro.registrarVehiculo(v3);
        registro.registrarVehiculo(v4);

        System.out.println("=== VEHÍCULOS REGISTRADOS (" + registro.obtenerCantidad() + ") ===\n");
        System.out.println(registro.mostrarTodos());

        System.out.println("Vehículos de " + prop1.getNombre() + ":");
        System.out.println(registro.listarPorPropietario(prop1.getCedula()));

        Vehiculo buscado = registro.buscarPorPlaca("PCD-9876");
        System.out.println("Buscar PCD-9876:\n" + (buscado != null ? buscado.mostrarInformacion() : "No encontrado"));
    }
}
