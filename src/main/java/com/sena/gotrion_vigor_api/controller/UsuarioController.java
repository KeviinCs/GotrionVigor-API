package com.sena.gotrion_vigor_api.controller;

import com.sena.gotrion_vigor_api.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para usuarios
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Constructor
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * ENDPOINT: Registro de usuario
     */
    @PostMapping("/registro")
    public String registrarUsuario(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String email) {

        return usuarioService.registrarUsuario(username, password, email);
    }

    /**
     * ENDPOINT: Login de usuario
     */
    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password) {

        return usuarioService.login(username, password);
    }
}