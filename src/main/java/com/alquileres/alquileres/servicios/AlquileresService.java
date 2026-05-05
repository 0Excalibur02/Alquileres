package com.alquileres.alquileres.servicios;

import org.springframework.stereotype.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.alquileres.alquileres.entidades.alquilerenty;
import com.alquileres.alquileres.entidades.usuarioenty;

@Repository
public interface AlquileresService extends JpaRepository<alquilerenty,Integer> {
    
    // Método para obtener el último ID de alquiler
    @Query("SELECT MAX(a.id) FROM alquilerenty a")
    Integer findLastAlquilerId();
}

//Optional<Alquiler> findFirstByUsuarioOrderByIdAlquilerDesc(int Usuario);