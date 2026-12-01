package usuariossistema;

public class Main {

    public static void main(String[] args) {
        Usuario u1 = new Administrador("admin1", "admin@demo.com", 3);
        Usuario u2 = new Desarrollador("dev1", "dev@demo.com", "Java");
        Usuario u3 = new Cliente("cliente1", "cliente@demo.com", "Premium");
        Usuario u4 = new Soporte("soporte1", "soporte@demo.com", "Nocturno");

        SistemaUsuarios sistema = new SistemaUsuarios();
        sistema.agregarUsuario(u1);
        sistema.agregarUsuario(u2);
        sistema.agregarUsuario(u3);
        sistema.agregarUsuario(u4);

        System.out.println("=== USUARIOS DEL SISTEMA ===");
        System.out.println(sistema.mostrarUsuarios());

        System.out.println("=== PERMISOS POR SUBTIPO ===");
        System.out.println("admin1:   " + u1.obtenerPermisos());
        System.out.println("dev1:     " + u2.obtenerPermisos());
        System.out.println("cliente1: " + u3.obtenerPermisos());
        System.out.println("soporte1: " + u4.obtenerPermisos());

        Usuario buscado = sistema.buscarUsuario("dev1");
        System.out.println("\nBuscar dev1: " + (buscado != null ? buscado.mostrarInformacion() : "No encontrado"));
        System.out.println("Buscar nadie: " + (sistema.buscarUsuario("nadie") == null ? "No existe" : "Existe"));

        System.out.println("\nEliminar cliente1: " + sistema.eliminarUsuario("cliente1"));
        System.out.println("Cantidad de usuarios: " + sistema.obtenerCantidad());
        System.out.println(sistema.mostrarUsuarios());
    }
}
