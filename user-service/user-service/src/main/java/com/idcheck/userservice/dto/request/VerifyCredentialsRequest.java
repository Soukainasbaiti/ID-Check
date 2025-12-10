package com.idcheck.userservice.dto.request;

import lombok.Data;

@Data
public class VerifyCredentialsRequest {
    private String email;
    private String password;      // Mot de passe en clair
}