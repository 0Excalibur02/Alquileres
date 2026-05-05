package com.alquileres.alquileres.entidades;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity

public class DetalleAlquiler {

    @EmbeddedId
    private DetalleAlquilerId id;

    @MapsId("alquilerId") // nombre del atributo en la clase embebida Mapea el campo de la clave embebida
    @ManyToOne
    @JoinColumn(name = "alquilerId")
    private alquilerenty alquiler;

    @MapsId("activoId")
    @ManyToOne
    @JoinColumn(name = "activoId")
    private activoenty activo;

    
    private LocalDate fechaini;

    
    private LocalDate fechafin;

    private int costo;
    private int cantidad;

    public DetalleAlquiler() {}

    // Getters y setters
    public DetalleAlquilerId getId() {
        return id;
    }

    public void setId(DetalleAlquilerId id) {
        this.id = id;
    }

    public alquilerenty getAlquiler() {
        return alquiler;
    }

    public void setAlquiler(alquilerenty alquiler) {
        this.alquiler = alquiler;
    }

    public activoenty getActivo() {
        return activo;
    }

    public void setActivo(activoenty activo) {
        this.activo = activo;
    }

       

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDate getFechaini() {
        return fechaini;
    }

    public void setFechaini(LocalDate fechaini) {
        this.fechaini = fechaini;
    }

    public LocalDate getFechafin() {
        return fechafin;
    }

    public void setFechafin(LocalDate fechafin) {
        this.fechafin = fechafin;
    }

    

    

}
