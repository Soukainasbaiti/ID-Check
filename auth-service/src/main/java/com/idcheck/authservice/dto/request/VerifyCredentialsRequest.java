package com.idcheck.authservice.dto.request;

import lombok.Data;

@Data
public class VerifyCredentialsRequest {
    private String email;
    private String password;
}