package com.alquileres.alquileres.entidades;

import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "cargo_entity")
public class CargoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_cargo")
    private int idCargo;

    @Column(name = "nom_cargo")
    private String nomCargo;

   

    public CargoEntity() {}

    public int getIdCargo() {
        return idCargo;
    }
    public void setIdCargo(int idCargo) {
        this.idCargo = idCargo;  
    }


    public String getNomCargo() {
        return nomCargo;
    }
    public void setNomCargo(String nomCargo) {
        this.nomCargo = nomCargo;
    }
   
}