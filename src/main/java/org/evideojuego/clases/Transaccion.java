package org.evideojuego.clases;

import java.time.LocalDate;

public class Transaccion {
    private String id;
    private String clienteId;
    private String videojuegoCodigo;
    private String empleadoCodigo;
    private String tipoOperacion; // "venta" o "alquiler"
    private LocalDate fecha;
    private LocalDate fechaDevolucion; // solo si es alquiler
    private double montoTotal;

    public Transaccion(String id, String clienteId, String videojuegoCodigo, String empleadoCodigo,
                       String tipoOperacion, LocalDate fecha, LocalDate fechaDevolucion, double montoTotal) {
        this.id = id;
        this.clienteId = clienteId;
        this.videojuegoCodigo = videojuegoCodigo;
        this.empleadoCodigo = empleadoCodigo;
        this.tipoOperacion = tipoOperacion;
        this.fecha = fecha;
        this.fechaDevolucion = fechaDevolucion;
        this.montoTotal = montoTotal;
    }

    // Getters y Setters
    // ...


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getClienteId() {
        return clienteId;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }

    public String getVideojuegoCodigo() {
        return videojuegoCodigo;
    }

    public void setVideojuegoCodigo(String videojuegoCodigo) {
        this.videojuegoCodigo = videojuegoCodigo;
    }

    public String getEmpleadoCodigo() {
        return empleadoCodigo;
    }

    public void setEmpleadoCodigo(String empleadoCodigo) {
        this.empleadoCodigo = empleadoCodigo;
    }

    public String getTipoOperacion() {
        return tipoOperacion;
    }

    public void setTipoOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }
}
