package cl.gymcontrol.model;

public class Cliente {

    private int id;
    private String nombre;
    private String correo;
    private String telefono;

    // Constructor principal
    public Cliente(int id, String nombre, String correo, String telefono) {

        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Constructor sin ID
    public Cliente(String nombre, String correo, String telefono) {

        this(0, nombre, correo, telefono);
    }

    // Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // Representación del cliente
    @Override
    public String toString() {
        return nombre + " (" + correo + ")";
    }
}

