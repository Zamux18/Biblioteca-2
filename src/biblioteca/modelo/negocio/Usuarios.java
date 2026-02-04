package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Usuario;

public class Usuarios {
    private Usuario[] usuarios;
    private int contador;

    public Usuarios(int capacidad) {
        this.usuarios = new Usuario[capacidad];
        this.contador = 0;
    }

    public void alta(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser null");
        }
        if (buscar(usuario) != null) {
            throw new IllegalStateException("El usuario ya existe en la coleccion");
        }
        if (contador >= usuarios.length) {
            throw new IllegalStateException("No hay espacio para mas usuarios");
        }
        usuarios[contador++] = usuario;
    }

    public boolean baja(Usuario usuario) {
        if (usuario == null) {
            return false;
        }
        for (int i = 0; i < contador; i++) {
            if (usuarios[i].equals(usuario)) {
                for (int j = i; j < contador - 1; j++) {
                    usuarios[j] = usuarios[j + 1];
                }
                usuarios[--contador] = null;
                return true;
            }
        }
        return false;
    }

    public Usuario buscar(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        for (int i = 0; i < contador; i++) {
            if (usuarios[i].equals(usuario)) {
                return usuarios[i];
            }
        }
        return null;
    }

    public Usuario[] todos() {
        Usuario[] resultado = new Usuario[contador];
        System.arraycopy(usuarios, 0, resultado, 0, contador);
        return resultado;
    }
}