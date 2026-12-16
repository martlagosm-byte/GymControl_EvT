package cl.gymcontrol.model;

import java.time.LocalDate;

public abstract class Membresia implements IRenovable {

    protected int id;
    protected int clienteId;

    protected String codigo;

    protected Estado estado;

    protected LocalDate fechaInicio;
    protected LocalDate fechaFin;

    protected double precio;

    // Constructor
    public Membresia(
            int id,
            String codigo,
            int clienteId,
            Estado estado,
            LocalDate inicio,
            LocalDate fin,
            double precio
    ) {

        this.id = id;
        this.codigo = codigo;
        this.clienteId = clienteId;
        this.estado = estado;
        this.fechaInicio = inicio;
        this.fechaFin = fin;
        this.precio = precio;
    }

    // Métodos abstractos
    public abstract String getTipo();

    public abstract double calcularPrecio();

    // Renovación de membresía
    @Override
    public void renovar(LocalDate nuevaFechaFin) {

        if (nuevaFechaFin == null || !nuevaFechaFin.isAfter(fechaFin)) {

            throw new IllegalArgumentException(
                    "La nueva fecha debe ser posterior a la fecha actual."
            );
        }

        fechaFin = nuevaFechaFin;
        estado = Estado.VIGENTE;
    }

    // Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getClienteId() {
        return clienteId;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
