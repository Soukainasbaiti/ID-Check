package com.idcheck.authservice.dto.request;

import com.idcheck.authservice.model.RoleType;
import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String motDePasse;
    private String confirmPassword;
    private String nom;
    private RoleType role;
}