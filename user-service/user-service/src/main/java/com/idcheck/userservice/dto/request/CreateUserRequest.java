package com.idcheck.userservice.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CreateUserRequest {
    private String nom;
    private String email;
    
    @JsonProperty("password")  // Accepte "password" du JSON
    private String passwordHash;  // Stocké comme passwordHash
    
    private String role;
}