package com.sena.gotrion_vigor_api.entity;

import jakarta.persistence.*;

/**
 * Entidad Usuario
 * Representa la tabla usuarios en la base de datos
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre de usuario
    @Column(unique = true, nullable = false)
    private String username;

    // Correo electrónico
    @Column(unique = true, nullable = false)
    private String email;

    // Contraseña
    @Column(nullable = false)
    private String password;

    // Constructor vacío (obligatorio para JPA)
    public Usuario() {
    }

    // Constructor con datos
    public Usuario(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
