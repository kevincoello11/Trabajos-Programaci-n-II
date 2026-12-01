package sistemacursos;

public class Main {

    public static void main(String[] args) {
        Curso programacion = new Curso("PRG2", "Programación II",
                new String[]{"Arreglos y asociación", "ArrayList y composición", "Herencia", "Polimorfismo"},
                new int[]{8, 10, 12, 10});

        Curso redes = new Curso("RED1", "Redes de Computadoras",
                new String[]{"Modelo OSI", "Direccionamiento IP", "Enrutamiento"},
                new int[]{6, 10, 8});

        System.out.println("=== SISTEMA DE CURSOS ===\n");
        System.out.println(programacion.mostrarCurso());
        System.out.println();
        System.out.println(redes.mostrarCurso());

        redes.agregarUnidad("Seguridad en redes", 6);
        System.out.println("\nTras agregar una unidad a " + redes.getNombre() + ":");
        System.out.println(redes.mostrarCurso());

        // Composición: si el curso deja de existir, sus unidades también
        programacion = null;
        System.out.println("\nEl curso Programación II fue eliminado junto con sus unidades.");
    }
}
