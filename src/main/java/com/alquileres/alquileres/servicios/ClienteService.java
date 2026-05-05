package com.alquileres.alquileres.servicios;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.alquileres.alquileres.entidades.clienteenty;

@Repository
public interface ClienteService extends JpaRepository<clienteenty,Integer>{

}
