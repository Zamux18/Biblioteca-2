package biblioteca.modelo.dominio;

import java.util.Objects;

public class Libro {
    private static final String ISBN_PATTERN = "^\\d{13}$";
    private static final int MAX_AUTORES = 5;

    private String isbn;
    private String titulo;
    private int anio;
    private Categoria categoria;
    private int unidadesDisponibles;
    private Autor[] autores;
    private int contadorAutores;

    public Libro(String isbn, String titulo, int anio, Categoria categoria, int unidadesDisponibles) {
        setIsbn(isbn);
        this.titulo = titulo;
        setAnio(anio);
        this.categoria = categoria;
        setUnidadesDisponibles(unidadesDisponibles);
        this.autores = new Autor[MAX_AUTORES];
        this.contadorAutores = 0;
    }

    public Libro(Libro libro) {
        this.isbn = libro.isbn;
        this.titulo = libro.titulo;
        this.anio = libro.anio;
        this.categoria = libro.categoria;
        this.unidadesDisponibles = libro.unidadesDisponibles;
        this.autores = new Autor[MAX_AUTORES];
        this.contadorAutores = libro.contadorAutores;
        System.arraycopy(libro.autores, 0, this.autores, 0, libro.contadorAutores);
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("El ISBN no puede estar vacio");
        }
        if (!isbn.matches(ISBN_PATTERN)) {
            throw new IllegalArgumentException("El ISBN debe tener 13 digitos");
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
            throw new IllegalArgumentException("El anio debe ser positivo");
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
        if (contadorAutores >= MAX_AUTORES) {
            throw new IllegalStateException("No se pueden anadir mas de " + MAX_AUTORES + " autores");
        }
        autores[contadorAutores++] = autor;
    }

    public Autor[] getAutores() {
        Autor[] resultado = new Autor[contadorAutores];
        System.arraycopy(autores, 0, resultado, 0, contadorAutores);
        return resultado;
    }

    public String autoresComoCadena() {
        if (contadorAutores == 0) {
            return "Sin autores";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < contadorAutores; i++) {
            sb.append(autores[i].toString());
            if (i < contadorAutores - 1) {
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
