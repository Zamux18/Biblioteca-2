package biblioteca.vista;

import biblioteca.modelo.dominio.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


public class Consola {
    private Scanner scanner;
    private DateTimeFormatter formatter;


    public Consola() {
        this.scanner = new Scanner(System.in);
        this.formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }


    public void comenzar() {
        // Método para iniciar la consola si es necesario
    }


    public void terminar() {
        System.out.println("Termina Consola");
        if (scanner != null) {
            scanner.close();
        }
    }


    public void mostrarMenu() {
        System.out.println("\n==========================================");
        System.out.println("   SISTEMA DE GESTIÓN DE BIBLIOTECA");
        System.out.println("==========================================");
        for (Opcion opcion : Opcion.values()) {
            System.out.println(opcion);
        }
        System.out.println("------------------------------------------");
    }


    public Opcion leerOpcion() {
        int ordinal = leerEntero("Seleccione una opción: ");
        Opcion opcion = Opcion.getOpcionSegunOrdinal(ordinal);
        if (opcion == null) {
            System.out.println("Opción no válida");
            return leerOpcion();
        }
        return opcion;
    }


    public Usuario nuevoUsuario(boolean buscar) {
        try {
            if (buscar) {
                // Solo pedir ID para búsqueda
                String id = leerCadena("ID del usuario (8 dígitos + letra): ");
                return new Usuario(id, "", "a@a.a", new Direccion("", "", "00000", ""));
            } else {
                // Crear usuario completo
                System.out.println("\n--- NUEVO USUARIO ---");
                String id = leerCadena("ID (8 dígitos + letra): ");
                String nombre = leerCadena("Nombre: ");
                String email = leerCadena("Email: ");

                System.out.println("Dirección:");
                String via = leerCadena("  Vía: ");
                String numero = leerCadena("  Número: ");
                String cp = leerCadena("  CP (5 dígitos): ");
                String localidad = leerCadena("  Localidad: ");

                Direccion direccion = new Direccion(via, numero, cp, localidad);
                return new Usuario(id, nombre, email, direccion);
            }
        } catch (Exception e) {
            System.out.println("Error al crear usuario: " + e.getMessage());
            return null;
        }
    }


    public Libro nuevoLibro(boolean buscar) {
        try {
            if (buscar) {
                // Solo pedir ISBN para búsqueda
                String isbn = leerCadena("ISBN del libro (13 dígitos): ");
                return new Libro(isbn, "", 2000, Categoria.OTROS, 0);
            } else {
                // Crear libro completo
                System.out.println("\n--- NUEVO LIBRO ---");
                String isbn = leerCadena("ISBN (13 dígitos): ");
                String titulo = leerCadena("Título: ");
                int anio = leerEntero("Año de publicación: ");
                Categoria categoria = leerCategoria();
                int unidades = leerEntero("Unidades disponibles: ");

                Libro libro = new Libro(isbn, titulo, anio, categoria, unidades);

                // Añadir autores (mínimo 1, máximo 3)
                int numAutores = leerEntero("¿Cuántos autores desea añadir? (mín. 1, máx. 3): ");
                if (numAutores < 1) {
                    numAutores = 1;
                } else if (numAutores > 3) {
                    numAutores = 3;
                }

                for (int i = 0; i < numAutores; i++) {
                    Autor autor = nuevoAutor(i + 1);
                    if (autor != null) {
                        libro.addAutor(autor);
                    }
                }

                return libro;
            }
        } catch (Exception e) {
            System.out.println("Error al crear libro: " + e.getMessage());
            return null;
        }
    }


    public Autor nuevoAutor(int numero) {
        try {
            System.out.println("Autor " + numero + ":");
            String nombre = leerCadena("  Nombre: ");
            String apellidos = leerCadena("  Apellidos: ");
            String nacionalidad = leerCadena("  Nacionalidad: ");
            return new Autor(nombre, apellidos, nacionalidad);
        } catch (Exception e) {
            System.out.println("Error al crear autor: " + e.getMessage());
            return null;
        }
    }


    private Categoria leerCategoria() {
        System.out.println("Categorías disponibles:");
        Categoria[] categorias = Categoria.values();
        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + ". " + categorias[i]);
        }

        int opcion;
        do {
            opcion = leerEntero("Seleccione categoría (1-" + categorias.length + "): ");
        } while (opcion < 1 || opcion > categorias.length);

        return categorias[opcion - 1];
    }


    public LocalDate leerFecha() {
        return LocalDate.now();
    }


    private String leerCadena(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }


    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String linea = scanner.nextLine().trim();
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe introducir un número válido");
            }
        }
    }


    public void mostrarUsuarios(Usuario[] usuarios) {
        System.out.println("\n--- LISTADO DE USUARIOS ---");
        if (usuarios == null || usuarios.length == 0) {
            System.out.println("No hay usuarios registrados");
            return;
        }
        for (Usuario usuario : usuarios) {
            System.out.println("-------------------------------------");
            System.out.println("ID: " + usuario.getId());
            System.out.println("Nombre: " + usuario.getNombre());
            System.out.println("Email: " + usuario.getEmail());
            System.out.println("Dirección: " + usuario.getDireccion());
        }
        System.out.println("-------------------------------------");
    }


    public void mostrarLibros(Libro[] libros) {
        System.out.println("\n--- LISTADO DE LIBROS ---");
        if (libros == null || libros.length == 0) {
            System.out.println("No hay libros registrados");
            return;
        }
        for (Libro libro : libros) {
            System.out.println("-------------------------------------");
            System.out.println("ISBN: " + libro.getIsbn());
            System.out.println("Título: " + libro.getTitulo());
            System.out.println("Año: " + libro.getAnio());
            System.out.println("Categoría: " + libro.getCategoria());
            System.out.println("Unidades disponibles: " + libro.getUnidadesDisponibles());
            System.out.println("Autores: " + libro.autoresComoCadena());
        }
        System.out.println("-------------------------------------");
    }


    public void mostrarPrestamos(Prestamo[] prestamos) {
        System.out.println("\n--- LISTADO DE PRÉSTAMOS ---");
        if (prestamos == null || prestamos.length == 0) {
            System.out.println("No hay préstamos registrados");
            return;
        }
        for (Prestamo p : prestamos) {
            System.out.println("-------------------------------------");
            System.out.println("Libro: " + p.getLibro().getTitulo());
            System.out.println("Usuario: " + p.getUsuario().getNombre());
            System.out.println("Fecha inicio: " + p.getFinicio().format(formatter));
            System.out.println("Fecha límite: " + p.getFlimite().format(formatter));
            System.out.println("Estado: " + (p.isDevuelto() ? "Devuelto" : "Activo"));
            if (p.isDevuelto() && p.getfDevolucion() != null) {
                System.out.println("Fecha devolución: " + p.getfDevolucion().format(formatter));
            }
            if (p.diasRetraso() > 0) {
                System.out.println("Días de retraso: " + p.diasRetraso());
            }
        }
        System.out.println("-------------------------------------");
    }
}