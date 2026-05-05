package com.alquileres.alquileres.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.alquileres.alquileres.entidades.usuarioenty;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<usuarioenty, Integer> {
    Optional<usuarioenty> findByCorreoAndPassword(String correo, String password);
}
