package com.alquileres.alquileres.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.alquileres.alquileres.entidades.alquilerenty;
import java.util.Optional;

@Repository
public interface AlquilerRepository extends JpaRepository<alquilerenty, Integer> {
   


}
