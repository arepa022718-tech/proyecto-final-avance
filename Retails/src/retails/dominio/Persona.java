package retails.dominio;

public class Persona {

    private String nombre;
    private String clave;
    private String direccionEntrega;

    public Persona(String nombre, String clave) {
        this.nombre = nombre;
        this.clave = clave;
    }

    public String getNombre() {
        return nombre;
    }

    public String getClave() {
        return clave;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void definirDireccion(String direccion) {
        this.direccionEntrega = direccion;
    }
}