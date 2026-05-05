package com.alquileres.alquileres.servicios;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.alquileres.alquileres.entidades.categoriaenty;

@Repository
public interface CategoriaService extends JpaRepository<categoriaenty, Integer> {
    // Aquí puedes agregar métodos personalizados si es necesario
}
