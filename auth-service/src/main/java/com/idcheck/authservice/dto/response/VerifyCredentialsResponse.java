package com.idcheck.authservice.dto.response;

import lombok.Data;

@Data
public class VerifyCredentialsResponse {
    private boolean valid;
    private Long userId;
    private String email;
    private String role;
}