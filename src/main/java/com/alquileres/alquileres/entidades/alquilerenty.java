package com.alquileres.alquileres.entidades;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
//@Table(name = "alquiler")
public class alquilerenty {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "Clienteid") // Nombre de la columna local FK en la BD
    private clienteenty cliente; //private -- nombre de la entidad asociada con el fk,--- atributo libre

    @ManyToOne
    @JoinColumn(name = "Usuarioid") // Nombre de la columna FK en la BD
    private usuarioenty usuario;

    public alquilerenty() {

    }

           
    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }



    public clienteenty getCliente() {
        return cliente;
    }





    public void setCliente(clienteenty cliente) {
        this.cliente = cliente;
    }





    public usuarioenty getUsuario() {
        return usuario;
    }





    public void setUsuario(usuarioenty usuario) {
        this.usuario = usuario;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }





    

    

}

