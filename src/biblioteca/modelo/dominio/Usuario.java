package biblioteca.modelo.dominio;

import java.util.Objects;

public class Usuario {
    private static final String ID_PATTERN = "^\\d{8}[A-Z]$";
    private static final String EMAIL_BASIC = "^[^@]+@[^@]+\\.[^@]+$";

    private String id;
    private String nombre;
    private String email;
    private Direccion direccion;

    public Usuario(String id, String nombre, String email, Direccion direccion) {
        setId(id);
        this.nombre = nombre;
        setEmail(email);
        this.direccion = direccion;
    }

    public Usuario(Usuario usuario) {
        this.id = usuario.id;
        this.nombre = usuario.nombre;
        this.email = usuario.email;
        this.direccion = usuario.direccion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || !id.matches(ID_PATTERN)) {
            throw new IllegalArgumentException("El ID debe tener 8 digitos seguidos de una letra mayuscula");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches(EMAIL_BASIC)) {
            throw new IllegalArgumentException("El email no es valido");
        }
        this.email = email;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", direccion=" + direccion +
                '}';
    }
}
