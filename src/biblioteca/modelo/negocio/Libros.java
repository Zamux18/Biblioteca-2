package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Libro;
import java.util.ArrayList;

public class Libros {
    private ArrayList<Libro> libros;

    public Libros() {
        this.libros = new ArrayList<>();
    }

    public void alta(Libro libro) {
        if (libro == null) {
            throw new IllegalArgumentException("El libro no puede ser null");
        }
        if (buscar(libro) != null) {
            throw new IllegalStateException("El libro ya existe en la colección");
        }
        libros.add(libro);
    }

    public boolean baja(Libro libro) {
        if (libro == null) {
            return false;
        }
        return libros.remove(libro);
    }

    public Libro buscar(Libro libro) {
        if (libro == null) {
            return null;
        }
        int index = libros.indexOf(libro);
        if (index >= 0) {
            return libros.get(index);
        }
        return null;
    }

    public ArrayList<Libro> todos() {
        return new ArrayList<>(libros);
    }
}