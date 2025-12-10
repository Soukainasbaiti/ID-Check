package com.idcheck.authservice.feignclient;

import com.idcheck.authservice.dto.internal.CreateUserRequest;
import com.idcheck.authservice.dto.response.UserResponse;
import com.idcheck.authservice.dto.response.VerifyCredentialsResponse;
import com.idcheck.authservice.dto.request.VerifyCredentialsRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(
    name = "user-service",
    url = "${user.service.url:http://localhost:8083}"
)
public interface UserServiceClient {
    
    // 1. VÉRIFIER CREDENTIALS (login) - CORRIGÉ
    @PostMapping("/api/users/verify-credentials")
    VerifyCredentialsResponse verifyCredentials(@RequestBody VerifyCredentialsRequest request);
    
    // 2. CRÉER USER (register) - CORRIGÉ
    @PostMapping("/api/users")
    UserResponse createUser(@RequestBody CreateUserRequest request);
    
    // 3. GET USER BY EMAIL - CORRIGÉ
    @GetMapping("/api/users/by-email/{email}")
    UserResponse getUserByEmail(@PathVariable String email);
    
    // 4. CHECK IF EMAIL EXISTS - CORRIGÉ (retourne ResponseEntity)
    @GetMapping("/api/users/check-email/{email}")
    ResponseEntity<Map<String, Object>> checkEmailExists(@PathVariable String email);
}