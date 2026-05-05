package com.alquileres.alquileres.servicios;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.alquileres.alquileres.entidades.estadoenty;

@Repository
public interface EstadoService extends JpaRepository<estadoenty, Integer>{
    
}

