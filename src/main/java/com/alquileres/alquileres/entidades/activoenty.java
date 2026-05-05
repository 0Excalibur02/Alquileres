package com.alquileres.alquileres.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class activoenty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombreActivo;

    @ManyToOne
    @JoinColumn(name = "categoria")  // Nombre de la columna FK en la BD
    private categoriaenty categoria;

    @ManyToOne
    @JoinColumn(name = "marca")
    private marcaenty marca;

    @ManyToOne
    @JoinColumn(name = "estado")
    private estadoenty estado;

    private int cantidad;
    private int valorDia;
    private String fechaAdquisicion;

    public activoenty() {
    }

    public categoriaenty getCategoria() {
        return categoria;
    }

    public void setCategoria(categoriaenty categoria) {
        this.categoria = categoria;
    }

    public marcaenty getMarca() {
        return marca;
    }

    public void setMarca(marcaenty marca) {
        this.marca = marca;
    }

    public estadoenty getEstado() {
        return estado;
    }

    public void setEstado(estadoenty estado) {
        this.estado = estado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getNombreActivo() {
        return nombreActivo;
    }

    public void setNombreActivo(String nombreActivo) {
        this.nombreActivo = nombreActivo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getValorDia() {
        return valorDia;
    }

    public void setValorDia(int valorDia) {
        this.valorDia = valorDia;
    }

    public String getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(String fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }
}
