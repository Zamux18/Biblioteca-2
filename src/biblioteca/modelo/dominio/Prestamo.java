package biblioteca.modelo.dominio;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private LocalDate finicio;
    private LocalDate flimite;
    private boolean devuelto;
    private LocalDate fDevolucion;

    public Prestamo(Libro libro, Usuario usuario, LocalDate finicio) {
        this.libro = libro;
        this.usuario = usuario;
        this.finicio = finicio;
        this.flimite = finicio.plusDays(15);
        this.devuelto = false;
        this.fDevolucion = null;
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getFinicio() {
        return finicio;
    }

    public LocalDate getFlimite() {
        return flimite;
    }

    public boolean isDevuelto() {
        return devuelto;
    }

    public LocalDate getfDevolucion() {
        return fDevolucion;
    }

    public int diasRetraso() {
        if (!devuelto) {
            LocalDate fechaComparacion = LocalDate.now();
            if (fechaComparacion.isAfter(flimite)) {
                return (int) ChronoUnit.DAYS.between(flimite, fechaComparacion);
            }
        } else if (fDevolucion != null && fDevolucion.isAfter(flimite)) {
            return (int) ChronoUnit.DAYS.between(flimite, fDevolucion);
        }
        return 0;
    }

    public boolean estaVencido() {
        return !devuelto && LocalDate.now().isAfter(flimite);
    }

    public void marcarDevuelto(LocalDate fecha) {
        this.devuelto = true;
        this.fDevolucion = fecha;
        libro.devolverUnidad();
    }

    @Override
    public String toString() {
        return "Prestamo{" +
                "libro=" + libro.getTitulo() +
                ", usuario=" + usuario.getNombre() +
                ", finicio=" + finicio +
                ", flimite=" + flimite +
                ", devuelto=" + devuelto +
                ", fDevolucion=" + fDevolucion +
                '}';
    }
}