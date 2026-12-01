package proyectodesarrolladores;

public class Main {

    public static void main(String[] args) {
        // Los desarrolladores se crean ANTES y FUERA del proyecto
        Desarrollador d1 = new Desarrollador("D01", "Ana Torres", "Backend", 30);
        Desarrollador d2 = new Desarrollador("D02", "Luis Pérez", "Frontend", 25);
        Desarrollador d3 = new Desarrollador("D03", "María López", "QA", 15);
        Desarrollador d4 = new Desarrollador("D04", "Carlos Ruiz", "DevOps", 20);

        Proyecto proyecto = new Proyecto("Sistema de Inventario");
        System.out.println("Cantidad inicial: " + proyecto.obtenerCantidad());

        proyecto.agregarDesarrollador(d1);
        proyecto.agregarDesarrollador(d2);
        proyecto.agregarDesarrollador(d3);
        proyecto.agregarDesarrollador(d4);

        System.out.println(proyecto.mostrarEquipo());
        System.out.println("Total de horas: " + proyecto.calcularTotalHoras());

        Desarrollador buscado = proyecto.buscarDesarrollador("D02");
        System.out.println("Buscar D02: " + (buscado != null ? buscado.mostrarInformacion() : "No encontrado"));
        System.out.println("¿Es el mismo objeto que d2? " + (buscado == d2));
        System.out.println("Buscar D99: " + proyecto.buscarDesarrollador("D99"));

        System.out.println("Mayor carga: " + proyecto.obtenerMayorCarga().mostrarInformacion());

        System.out.println("\nEliminar D03: " + proyecto.eliminarDesarrollador("D03"));
        System.out.println("Eliminar D99: " + proyecto.eliminarDesarrollador("D99"));
        System.out.println("Cantidad tras eliminar: " + proyecto.obtenerCantidad());

        // d3 sigue existiendo aunque ya no esté en el proyecto (agregación)
        System.out.println("d3 sigue existiendo: " + d3.mostrarInformacion());

        System.out.println("\n" + proyecto.mostrarEquipo());
        System.out.println("Total de horas: " + proyecto.calcularTotalHoras());
    }
}
