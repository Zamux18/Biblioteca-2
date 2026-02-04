package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Libro;

public class Libros {
    private Libro[] libros;
    private int contador;

    public Libros(int capacidad) {
        this.libros = new Libro[capacidad];
        this.contador = 0;
    }

    public void alta(Libro libro) {
        if (libro == null) {
            throw new IllegalArgumentException("El libro no puede ser null");
        }
        if (buscar(libro) != null) {
            throw new IllegalStateException("El libro ya existe en la coleccion");
        }
        if (contador >= libros.length) {
            throw new IllegalStateException("No hay espacio para mas libros");
        }
        libros[contador++] = libro;
    }

    public boolean baja(Libro libro) {
        if (libro == null) {
            return false;
        }
        for (int i = 0; i < contador; i++) {
            if (libros[i].equals(libro)) {
                for (int j = i; j < contador - 1; j++) {
                    libros[j] = libros[j + 1];
                }
                libros[--contador] = null;
                return true;
            }
        }
        return false;
    }

    public Libro buscar(Libro libro) {
        if (libro == null) {
            return null;
        }
        for (int i = 0; i < contador; i++) {
            if (libros[i].equals(libro)) {
                return libros[i];
            }
        }
        return null;
    }

    public Libro[] todos() {
        Libro[] resultado = new Libro[contador];
        System.arraycopy(libros, 0, resultado, 0, contador);
        return resultado;
    }
}