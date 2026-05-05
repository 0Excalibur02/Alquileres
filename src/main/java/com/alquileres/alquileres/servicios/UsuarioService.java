package com.alquileres.alquileres.servicios;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.alquileres.alquileres.entidades.usuarioenty;

@Repository
public interface UsuarioService extends JpaRepository<usuarioenty,Integer> {
    //Optional<usuarios> findByCorreoAndContraseña(String correo, String contraseña);




}
