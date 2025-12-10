package com.idcheck.userservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String nom;
    private String email;
    private String role;
    // private LocalDateTime createdAt; // ← SUPPRIMER cette ligne
    private String message;
}