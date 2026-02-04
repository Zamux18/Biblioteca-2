package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Libro;
import biblioteca.modelo.dominio.Prestamo;
import biblioteca.modelo.dominio.Usuario;
import java.time.LocalDate;

public class Prestamos {
    private Prestamo[] prestamos;
    private int contador;

    public Prestamos(int capacidad) {
        this.prestamos = new Prestamo[capacidad];
        this.contador = 0;
    }

    public void prestar(Libro libro, Usuario usuario, LocalDate fecha) {
        if (libro == null || usuario == null || fecha == null) {
            throw new IllegalArgumentException("Los parametros no pueden ser null");
        }
        if (libro.getUnidadesDisponibles() <= 0) {
            throw new IllegalStateException("No hay unidades disponibles del libro");
        }
        if (contador >= prestamos.length) {
            throw new IllegalStateException("No hay espacio para mas prestamos");
        }

        Prestamo prestamo = new Prestamo(libro, usuario, fecha);
        libro.tomarPrestado();
        prestamos[contador++] = prestamo;
    }

    public boolean devolver(Libro libro, Usuario usuario, LocalDate fechaDevolucion) {
        if (libro == null || usuario == null || fechaDevolucion == null) {
            return false;
        }

        for (int i = 0; i < contador; i++) {
            Prestamo p = prestamos[i];
            if (!p.isDevuelto() &&
                    p.getLibro().equals(libro) &&
                    p.getUsuario().equals(usuario)) {
                p.marcarDevuelto(fechaDevolucion);
                return true;
            }
        }
        return false;
    }

    public Prestamo[] prestamosUsuario(Usuario usuario) {
        if (usuario == null) {
            return new Prestamo[0];
        }

        int count = 0;
        for (int i = 0; i < contador; i++) {
            if (prestamos[i].getUsuario().equals(usuario)) {
                count++;
            }
        }

        Prestamo[] resultado = new Prestamo[count];
        int index = 0;
        for (int i = 0; i < contador; i++) {
            if (prestamos[i].getUsuario().equals(usuario)) {
                resultado[index++] = prestamos[i];
            }
        }
        return resultado;
    }

    public Prestamo[] historial() {
        Prestamo[] resultado = new Prestamo[contador];
        System.arraycopy(prestamos, 0, resultado, 0, contador);
        return resultado;
    }
}