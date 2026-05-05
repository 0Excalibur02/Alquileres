package com.alquileres.alquileres.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.alquileres.alquileres.entidades.clienteenty;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<clienteenty, Integer> {
   Optional<clienteenty> findBydocumento(String documento);


}
