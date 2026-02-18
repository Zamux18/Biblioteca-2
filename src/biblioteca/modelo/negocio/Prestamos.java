package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Libro;
import biblioteca.modelo.dominio.Prestamo;
import biblioteca.modelo.dominio.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;

public class Prestamos {
    private ArrayList<Prestamo> prestamos;

    public Prestamos() {
        this.prestamos = new ArrayList<>();
    }

    public void prestar(Libro libro, Usuario usuario, LocalDate fecha) {
        if (libro == null || usuario == null || fecha == null) {
            throw new IllegalArgumentException("Los parámetros no pueden ser null");
        }
        if (libro.getUnidadesDisponibles() <= 0) {
            throw new IllegalStateException("No hay unidades disponibles del libro");
        }

        Prestamo prestamo = new Prestamo(libro, usuario, fecha);
        libro.tomarPrestado();
        prestamos.add(prestamo);
    }

    public boolean devolver(Libro libro, Usuario usuario, LocalDate fechaDevolucion) {
        if (libro == null || usuario == null || fechaDevolucion == null) {
            return false;
        }

        for (Prestamo p : prestamos) {
            if (!p.isDevuelto() &&
                    p.getLibro().equals(libro) &&
                    p.getUsuario().equals(usuario)) {
                p.marcarDevuelto(fechaDevolucion);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Prestamo> prestamosUsuario(Usuario usuario) {
        ArrayList<Prestamo> resultado = new ArrayList<>();
        if (usuario == null) {
            return resultado;
        }
        for (Prestamo p : prestamos) {
            if (p.getUsuario().equals(usuario)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public ArrayList<Prestamo> todos() {
        return new ArrayList<>(prestamos);
    }
}