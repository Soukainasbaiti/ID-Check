package com.idcheck.authservice.dto.internal;

import lombok.Data;

@Data
public class CreateUserRequest {
    private String email;
    private String passwordHash;  // Déjà hashé
    private String nom;
    private String role;
}