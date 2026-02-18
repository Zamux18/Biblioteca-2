package biblioteca.modelo;

import biblioteca.modelo.dominio.*;
import biblioteca.modelo.negocio.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Modelo {

    private Libros libros;
    private Usuarios usuarios;
    private Prestamos prestamos;

    public void comenzar() {
        libros = new Libros();
        usuarios = new Usuarios();
        prestamos = new Prestamos();
    }

    public void terminar() {
        System.out.println("Termina Modelo");
    }

    // Métodos para Libros

    public void altaLibro(Libro libro) {
        libros.alta(libro);
    }

    public void bajaLibro(Libro libro) {
        libros.baja(libro);
    }

    public Libro buscarLibro(Libro libro) {
        Libro encontrado = libros.buscar(libro);
        if (encontrado != null) {
            return new Libro(encontrado);
        }
        return null;
    }

    public ArrayList<Libro> listarLibros() {
        return libros.todos();
    }

    // Métodos para Usuarios

    public void altaUsuario(Usuario usuario) {
        usuarios.alta(usuario);
    }

    public void bajaUsuario(Usuario usuario) {
        usuarios.baja(usuario);
    }

    public Usuario buscarUsuario(Usuario usuario) {
        Usuario encontrado = usuarios.buscar(usuario);
        if (encontrado != null) {
            return new Usuario(encontrado);
        }
        return null;
    }

    public ArrayList<Usuario> listarUsuarios() {
        return usuarios.todos();
    }

    // Métodos para Préstamos

    public void prestar(Libro libro, Usuario usuario, LocalDate fecha) {
        prestamos.prestar(libro, usuario, fecha);
    }

    public boolean devolver(Libro libro, Usuario usuario, LocalDate fechaDevolucion) {
        return prestamos.devolver(libro, usuario, fechaDevolucion);
    }

    public ArrayList<Prestamo> listarPrestamosUsuario(Usuario usuario) {
        return prestamos.prestamosUsuario(usuario);
    }

    public ArrayList<Prestamo> listarPrestamos() {
        return prestamos.todos();
    }
}