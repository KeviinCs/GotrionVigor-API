package com.sena.gotrion_vigor_api.service;

import com.sena.gotrion_vigor_api.entity.Usuario;
import com.sena.gotrion_vigor_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Servicio para la gestión de usuarios
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // Constructor
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Registrar usuario
     */
    public String registrarUsuario(String username, String password, String email) {

        // Validar username existente
        if (usuarioRepository.findByUsername(username).isPresent()) {
            return "El nombre de usuario ya existe";
        }

        // Validar email existente
        if (usuarioRepository.findByEmail(email).isPresent()) {
            return "El correo electrónico ya está registrado";
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        usuario.setPassword(password); // (sin encriptar por ahora)
        usuario.setEmail(email);

        usuarioRepository.save(usuario);

        return "Usuario registrado correctamente";
    }

    /**
     * Login de usuario
     */
    public String login(String username, String password) {

        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(username);

        if (usuarioOpt.isEmpty()) {
            return "Usuario no encontrado";
        }

        Usuario usuario = usuarioOpt.get();

        if (!usuario.getPassword().equals(password)) {
            return "Contraseña incorrecta";
        }

        return "Login exitoso";
    }
}