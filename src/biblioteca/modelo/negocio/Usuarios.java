package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Usuario;
import java.util.ArrayList;

public class Usuarios {
    private ArrayList<Usuario> usuarios;

    public Usuarios() {
        this.usuarios = new ArrayList<>();
    }

    public void alta(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser null");
        }
        if (buscar(usuario) != null) {
            throw new IllegalStateException("El usuario ya existe en la colección");
        }
        usuarios.add(usuario);
    }

    public boolean baja(Usuario usuario) {
        if (usuario == null) {
            return false;
        }
        return usuarios.remove(usuario);
    }

    public Usuario buscar(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        int index = usuarios.indexOf(usuario);
        if (index >= 0) {
            return usuarios.get(index);
        }
        return null;
    }

    public ArrayList<Usuario> todos() {
        return new ArrayList<>(usuarios);
    }
}