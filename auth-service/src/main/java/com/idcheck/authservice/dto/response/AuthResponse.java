package com.idcheck.authservice.dto.response;

import com.idcheck.authservice.model.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String email;
    private RoleType role;
    private String token;
    private String refreshToken;
}