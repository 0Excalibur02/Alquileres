package com.alquileres.alquileres.entidades;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class clienteenty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_cliente")
    private Integer idCliente;
    @Column(name = "nom_cliente")
    private String nomCliente;
    
    private String documento;
    private String telefono;
    private String direccion;
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<alquilerenty> alquiler;

    public clienteenty() {
    }

    public String getNomCliente() {
        return nomCliente;
    }

    public void setNomCliente(String nomCliente) {
        this.nomCliente = nomCliente;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public List<alquilerenty> getAlquiler() {
        return alquiler;
    }

    public void setAlquiler(List<alquilerenty> alquiler) {
        this.alquiler = alquiler;
    }
}
