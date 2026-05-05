package com.alquileres.alquileres.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.alquileres.alquileres.entidades.DetalleAlquiler;
import com.alquileres.alquileres.entidades.DetalleAlquilerId;

@Repository
public interface DetalleAlquilerRepository extends JpaRepository<DetalleAlquiler, DetalleAlquilerId> {
    // Eliminar DetalleAlquiler por el IdAlquiler de la entidad Alquiler
    void deleteByAlquiler_Id(int id);  // Usar el idAlquiler como parámetro clave primaria (int id)
}
