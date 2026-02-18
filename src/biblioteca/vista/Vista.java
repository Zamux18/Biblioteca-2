package biblioteca.vista;

import biblioteca.controlador.Controlador;
import biblioteca.modelo.dominio.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class Vista {
    private Controlador controlador;
    private Consola consola;

    public Vista() {
        consola = new Consola();
    }

    public void setControlador(Controlador controlador) {
        if (controlador != null) {
            this.controlador = controlador;
        }
    }

    public void comenzar() {
        consola.comenzar();
        Opcion opcion;
        do {
            consola.mostrarMenu();
            opcion = consola.leerOpcion();
            ejecutarOpcion(opcion);
        } while (opcion != Opcion.SALIR);
    }

    public void terminar() {
        consola.terminar();
        System.out.println("Termina Vista");
    }

    private void ejecutarOpcion(Opcion opcion) {
        try {
            switch (opcion) {
                case INSERTAR_USUARIO:
                    insertarUsuario();
                    break;
                case BORRAR_USUARIO:
                    borrarUsuario();
                    break;
                case MOSTRAR_USUARIOS:
                    mostrarUsuarios();
                    break;
                case INSERTAR_LIBRO:
                    insertarLibro();
                    break;
                case BORRAR_LIBRO:
                    borrarLibro();
                    break;
                case MOSTRAR_LIBROS:
                    mostrarLibros();
                    break;
                case NUEVO_PRESTAMO:
                    nuevoPrestamo();
                    break;
                case DEVOLVER_PRESTAMO:
                    devolverPrestamo();
                    break;
                case MOSTRAR_PRESTAMOS:
                    mostrarPrestamos();
                    break;
                case MOSTRAR_PRESTAMOS_USUARIO:
                    mostrarPrestamosUsuario();
                    break;
                case SALIR:
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void insertarUsuario() {
        Usuario usuario = consola.nuevoUsuario(false);
        if (usuario != null) {
            controlador.insertarUsuario(usuario);
            System.out.println("Usuario insertado correctamente");
        }
    }

    private void borrarUsuario() {
        Usuario usuario = consola.nuevoUsuario(true);
        if (usuario != null) {
            controlador.borrarUsuario(usuario);
            System.out.println("Usuario borrado correctamente");
        }
    }

    private void mostrarUsuarios() {
        ArrayList<Usuario> usuarios = controlador.listarUsuarios();
        // Ordenar alfabéticamente por nombre de A a Z
        usuarios.sort(Comparator.comparing(u -> u.getNombre().toLowerCase()));
        consola.mostrarUsuarios(usuarios);
    }

    private void insertarLibro() {
        Libro libro = consola.nuevoLibro(false);
        if (libro != null) {
            controlador.insertarLibro(libro);
            System.out.println("Libro insertado correctamente");
        }
    }

    private void borrarLibro() {
        Libro libro = consola.nuevoLibro(true);
        if (libro != null) {
            controlador.borrarLibro(libro);
            System.out.println("Libro borrado correctamente");
        }
    }

    private void mostrarLibros() {
        ArrayList<Libro> libros = controlador.listarLibros();
        // Ordenar alfabéticamente por título de A a Z
        libros.sort(Comparator.comparing(l -> l.getTitulo().toLowerCase()));
        consola.mostrarLibros(libros);
    }

    private void nuevoPrestamo() {
        System.out.println("\n--- NUEVO PRÉSTAMO ---");

        Libro libroBusqueda = consola.nuevoLibro(true);
        if (libroBusqueda == null) {
            return;
        }
        Libro libro = controlador.buscarLibro(libroBusqueda);
        if (libro == null) {
            System.out.println("No se encontró el libro");
            return;
        }

        Usuario usuarioBusqueda = consola.nuevoUsuario(true);
        if (usuarioBusqueda == null) {
            return;
        }
        Usuario usuario = controlador.buscarUsuario(usuarioBusqueda);
        if (usuario == null) {
            System.out.println("No se encontró el usuario");
            return;
        }

        LocalDate fecha = consola.leerFecha();
        controlador.prestar(libro, usuario, fecha);
        System.out.println("Préstamo registrado correctamente");
    }

    private void devolverPrestamo() {
        System.out.println("\n--- DEVOLUCIÓN DE PRÉSTAMO ---");

        Libro libroBusqueda = consola.nuevoLibro(true);
        if (libroBusqueda == null) {
            return;
        }
        Libro libro = controlador.buscarLibro(libroBusqueda);
        if (libro == null) {
            System.out.println("No se encontró el libro");
            return;
        }

        Usuario usuarioBusqueda = consola.nuevoUsuario(true);
        if (usuarioBusqueda == null) {
            return;
        }
        Usuario usuario = controlador.buscarUsuario(usuarioBusqueda);
        if (usuario == null) {
            System.out.println("No se encontró el usuario");
            return;
        }

        LocalDate fechaDevolucion = consola.leerFecha();
        if (controlador.devolverPrestamo(libro, usuario, fechaDevolucion)) {
            System.out.println("Devolución registrada correctamente");
        } else {
            System.out.println("No se encontró un préstamo activo para este libro y usuario");
        }
    }

    private void mostrarPrestamos() {
        ArrayList<Prestamo> prestamos = controlador.listarPrestamos();
        // Ordenar por fecha de inicio descendente; empate → nombre del usuario A-Z
        prestamos.sort(Comparator
                .comparing(Prestamo::getFinicio).reversed()
                .thenComparing(p -> p.getUsuario().getNombre().toLowerCase()));
        consola.mostrarPrestamos(prestamos);
    }

    private void mostrarPrestamosUsuario() {
        System.out.println("\n--- PRÉSTAMOS DE USUARIO ---");

        Usuario usuarioBusqueda = consola.nuevoUsuario(true);
        if (usuarioBusqueda == null) {
            return;
        }
        Usuario usuario = controlador.buscarUsuario(usuarioBusqueda);
        if (usuario == null) {
            System.out.println("No se encontró el usuario");
            return;
        }

        ArrayList<Prestamo> prestamos = controlador.listarPrestamosUsuario(usuario);
        // Ordenar por fecha de inicio descendente; empate → nombre del usuario A-Z
        prestamos.sort(Comparator
                .comparing(Prestamo::getFinicio).reversed()
                .thenComparing(p -> p.getUsuario().getNombre().toLowerCase()));
        consola.mostrarPrestamos(prestamos);
    }
}