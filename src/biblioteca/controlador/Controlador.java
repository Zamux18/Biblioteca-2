package biblioteca.controlador;

import biblioteca.modelo.Modelo;
import biblioteca.modelo.dominio.*;
import biblioteca.vista.Vista;
import java.time.LocalDate;
import java.util.ArrayList;

public class Controlador {

    private Modelo modelo;
    private Vista vista;

    public Controlador(Modelo modelo, Vista vista) {
        if (modelo == null) {
            throw new IllegalArgumentException("El modelo no puede ser null");
        }
        if (vista == null) {
            throw new IllegalArgumentException("La vista no puede ser null");
        }
        this.modelo = modelo;
        this.vista = vista;
        this.vista.setControlador(this);
    }

    public void comenzar() {
        modelo.comenzar();
        vista.comenzar();
    }

    public void terminar() {
        vista.terminar();
        modelo.terminar();
        System.out.println("Termina Controlador");
    }

    // Métodos para Libros

    public void insertarLibro(Libro libro) {
        modelo.altaLibro(libro);
    }

    public void borrarLibro(Libro libro) {
        modelo.bajaLibro(libro);
    }

    public Libro buscarLibro(Libro libro) {
        return modelo.buscarLibro(libro);
    }

    public ArrayList<Libro> listarLibros() {
        return modelo.listarLibros();
    }

    // Métodos para Usuarios

    public void insertarUsuario(Usuario usuario) {
        modelo.altaUsuario(usuario);
    }

    public void borrarUsuario(Usuario usuario) {
        modelo.bajaUsuario(usuario);
    }

    public Usuario buscarUsuario(Usuario usuario) {
        return modelo.buscarUsuario(usuario);
    }

    public ArrayList<Usuario> listarUsuarios() {
        return modelo.listarUsuarios();
    }

    // Métodos para Préstamos

    public void prestar(Libro libro, Usuario usuario, LocalDate fecha) {
        modelo.prestar(libro, usuario, fecha);
    }

    public boolean devolverPrestamo(Libro libro, Usuario usuario, LocalDate fechaDevolucion) {
        return modelo.devolver(libro, usuario, fechaDevolucion);
    }

    public ArrayList<Prestamo> listarPrestamosUsuario(Usuario usuario) {
        return modelo.listarPrestamosUsuario(usuario);
    }

    public ArrayList<Prestamo> listarPrestamos() {
        return modelo.listarPrestamos();
    }
}