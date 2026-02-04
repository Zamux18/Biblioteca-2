package biblioteca.modelo;

import biblioteca.modelo.dominio.*;
import biblioteca.modelo.negocio.*;
import java.time.LocalDate;


public class Modelo {
    private static final int CAPACIDAD = 50;

    private Libros libros;
    private Usuarios usuarios;
    private Prestamos prestamos;


    public void comenzar() {
        libros = new Libros(CAPACIDAD);
        usuarios = new Usuarios(CAPACIDAD);
        prestamos = new Prestamos(CAPACIDAD);
    }


    public void terminar() {
        System.out.println("Termina Modelo");
    }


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


    public Libro[] listarLibros() {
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


    public Usuario[] listarUsuarios() {
        return usuarios.todos();
    }

    // Métodos para Préstamos


    public void prestar(Libro libro, Usuario usuario, LocalDate fecha) {
        prestamos.prestar(libro, usuario, fecha);
    }


    public boolean devolver(Libro libro, Usuario usuario, LocalDate fechaDevolucion) {
        return prestamos.devolver(libro, usuario, fechaDevolucion);
    }


    public Prestamo[] listarPrestamosUsuario(Usuario usuario) {
        return prestamos.prestamosUsuario(usuario);
    }


    public Prestamo[] listarPrestamos() {
        return prestamos.historial();
    }
}