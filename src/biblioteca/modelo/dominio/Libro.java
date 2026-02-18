package biblioteca.modelo.dominio;

import java.util.ArrayList;
import java.util.Objects;

public class Libro {
    private static final String ISBN_PATTERN = "^\\d{13}$";

    private String isbn;
    private String titulo;
    private int anio;
    private Categoria categoria;
    private int unidadesDisponibles;
    private ArrayList<Autor> autores;

    public Libro(String isbn, String titulo, int anio, Categoria categoria, int unidadesDisponibles) {
        setIsbn(isbn);
        this.titulo = titulo;
        setAnio(anio);
        this.categoria = categoria;
        setUnidadesDisponibles(unidadesDisponibles);
        this.autores = new ArrayList<>();
    }

    public Libro(Libro libro) {
        this.isbn = libro.isbn;
        this.titulo = libro.titulo;
        this.anio = libro.anio;
        this.categoria = libro.categoria;
        this.unidadesDisponibles = libro.unidadesDisponibles;
        this.autores = new ArrayList<>(libro.autores);
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("El ISBN no puede estar vacío");
        }
        if (!isbn.matches(ISBN_PATTERN)) {
            throw new IllegalArgumentException("El ISBN debe tener 13 dígitos");
        }
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio <= 0) {
            throw new IllegalArgumentException("El año debe ser positivo");
        }
        this.anio = anio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public int getUnidadesDisponibles() {
        return unidadesDisponibles;
    }

    public void setUnidadesDisponibles(int unidadesDisponibles) {
        if (unidadesDisponibles < 0) {
            throw new IllegalArgumentException("Las unidades disponibles no pueden ser negativas");
        }
        this.unidadesDisponibles = unidadesDisponibles;
    }

    public void addAutor(Autor autor) {
        if (autor != null && !autores.contains(autor)) {
            autores.add(autor);
        }
    }

    public ArrayList<Autor> getAutores() {
        return new ArrayList<>(autores);
    }

    public String autoresComoCadena() {
        if (autores.isEmpty()) {
            return "Sin autores";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < autores.size(); i++) {
            sb.append(autores.get(i).toString());
            if (i < autores.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public void tomarPrestado() {
        if (unidadesDisponibles <= 0) {
            throw new IllegalStateException("No hay unidades disponibles para prestar");
        }
        unidadesDisponibles--;
    }

    public void devolverUnidad() {
        unidadesDisponibles++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return Objects.equals(isbn, libro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Libro{" +
                "isbn='" + isbn + '\'' +
                ", titulo='" + titulo + '\'' +
                ", anio=" + anio +
                ", categoria=" + categoria +
                ", unidadesDisponibles=" + unidadesDisponibles +
                ", autores=" + autoresComoCadena() +
                '}';
    }
}