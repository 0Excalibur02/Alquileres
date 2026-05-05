package com.alquileres.alquileres.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import com.alquileres.alquileres.Repositorios.UsuarioRepository;
import com.alquileres.alquileres.entidades.usuarioenty;

@Controller
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // 👉 Muestra la página de login
    @GetMapping("/")
    public String mostrarLogin() {
        return "admin/can/login";
    }

}