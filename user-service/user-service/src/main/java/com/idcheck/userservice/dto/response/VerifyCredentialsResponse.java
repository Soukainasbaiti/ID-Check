package com.idcheck.userservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VerifyCredentialsResponse {
    private boolean valid;
    private Long userId;
    private String email;
    private String role;          // String format
    private String nom;
    private String message;
}