package com.alquileres.alquileres.servicios;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.alquileres.alquileres.entidades.marcaenty;

@Repository
public interface MarcaService extends JpaRepository<marcaenty, Integer> {
    // Aquí puedes agregar métodos personalizados si es necesario
    
}
