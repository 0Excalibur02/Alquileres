package com.alquileres.alquileres.entidades;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class DetalleAlquilerId implements Serializable {

   
    private int alquilerId;

   
    private int activoId;

    public DetalleAlquilerId() {
    }

    public DetalleAlquilerId(int alquilerId, int activoId) {
        this.alquilerId = alquilerId;
        this.activoId = activoId;
    }

    public int getAlquilerId() {
        return alquilerId;
    }

    public void setAlquilerId(int alquilerId) {
        this.alquilerId = alquilerId;
    }

    public int getActivoId() {
        return activoId;
    }

    public void setActivoId(int activoId) {
        this.activoId = activoId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleAlquilerId)) return false;
        DetalleAlquilerId that = (DetalleAlquilerId) o;
        return alquilerId == that.alquilerId && activoId == that.activoId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(alquilerId, activoId);
    }
}
