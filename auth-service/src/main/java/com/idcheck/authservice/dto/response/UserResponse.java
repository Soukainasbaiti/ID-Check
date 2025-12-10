package com.idcheck.authservice.dto.response;

import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String email;
    private String nom;
    private String role;
    private boolean enabled;
}
