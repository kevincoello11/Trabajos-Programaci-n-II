package usuariossistema;

import java.util.ArrayList;

/**
 * Agregación: SistemaUsuarios ◇— Usuario.
 * La lista usa el tipo padre, por eso acepta cualquier subtipo.
 */
public class SistemaUsuarios {

    private ArrayList<Usuario> usuarios;

    public SistemaUsuarios() {
        usuarios = new ArrayList<>();
    }

    public void agregarUsuario(Usuario usuario) {
        if (usuario != null) {
            usuarios.add(usuario);
        }
    }

    public Usuario buscarUsuario(String username) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    public boolean eliminarUsuario(String username) {
        Usuario u = buscarUsuario(username);
        if (u != null) {
            return usuarios.remove(u);
        }
        return false;
    }

    public int obtenerCantidad() {
        return usuarios.size();
    }

    public String mostrarUsuarios() {
        String resultado = "";
        for (Usuario u : usuarios) {
            resultado += u.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
