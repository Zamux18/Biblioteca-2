package biblioteca.modelo.dominio;

public class Direccion {
    private static final String CP_PATTERN = "^\\d{5}$";

    private String via;
    private String numero;
    private String cp;
    private String localidad;

    public Direccion(String via, String numero, String cp, String localidad) {
        this.via = via;
        this.numero = numero;
        setCp(cp);
        this.localidad = localidad;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        if (cp == null || !cp.matches(CP_PATTERN)) {
            throw new IllegalArgumentException("El codigo postal debe tener 5 digitos");
        }
        this.cp = cp;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    @Override
    public String toString() {
        return via + " " + numero + ", " + cp + " " + localidad;
    }
}