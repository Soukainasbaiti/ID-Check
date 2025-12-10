package com.idcheck.userservice.controller;

import com.idcheck.userservice.dto.request.CreateUserRequest;
import com.idcheck.userservice.dto.request.VerifyCredentialsRequest;
import com.idcheck.userservice.dto.response.UserResponse;
import com.idcheck.userservice.dto.response.VerifyCredentialsResponse;
import com.idcheck.userservice.model.User;
import com.idcheck.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // ============ ENDPOINT DE TEST ============
    @GetMapping("/test")
    public String test() {
        return "User Service is working!";
    }

    // ============ VÉRIFIER LES CREDENTIALS ============
    @PostMapping("/verify-credentials")
    public ResponseEntity<VerifyCredentialsResponse> verifyCredentials(
            @RequestBody VerifyCredentialsRequest request) {
        
        System.out.println("🔵 Verifying credentials for: " + request.getEmail());
        
        VerifyCredentialsResponse response = new VerifyCredentialsResponse();
        
        try {
            var userOptional = userService.verifyCredentials(
                request.getEmail(), 
                request.getPassword()
            );
            
            if (userOptional.isPresent()) {
                User user = userOptional.get();
                
                response.setValid(true);
                response.setUserId(user.getId());
                response.setEmail(user.getEmail());
                response.setRole(user.getRole());
                response.setNom(user.getNom());
                
                System.out.println("✅ Credentials verified for user: " + user.getEmail());
                return ResponseEntity.ok(response);
            } else {
                response.setValid(false);
                response.setMessage("Invalid credentials");
                
                System.out.println("❌ Invalid credentials for: " + request.getEmail());
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error verifying credentials: " + e.getMessage());
            
            response.setValid(false);
            response.setMessage("Server error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    // ============ CRÉER UN UTILISATEUR ============
    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest request) {
        
        System.out.println("🔵 Creating user: " + request.getEmail());
        
        try {
            // Vérifier si l'email existe déjà
            if (userService.emailExists(request.getEmail())) {
                System.out.println("❌ Email already exists: " + request.getEmail());
                Map<String, String> error = new HashMap<>();
                error.put("message", "Email already exists");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
            }
            
            // Créer l'utilisateur MANUELLEMENT
            User user = new User();
            user.setNom(request.getNom());
            user.setEmail(request.getEmail());
            user.setMotDePasse(request.getPasswordHash()); // UserService va hasher
            user.setRole(request.getRole());
            
            // Sauvegarder (UserService va hasher le mot de passe)
            User savedUser = userService.createUser(user);
            
            // Créer la réponse
            UserResponse response = new UserResponse();
            response.setId(savedUser.getId());
            response.setNom(savedUser.getNom());
            response.setEmail(savedUser.getEmail());
            response.setRole(savedUser.getRole());
            response.setMessage("User created successfully");
            
            System.out.println("✅ User created with ID: " + savedUser.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            System.out.println("❌ Error creating user: " + e.getMessage());
            e.printStackTrace();
            
            Map<String, String> error = new HashMap<>();
            error.put("message", "Server error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    // ============ VÉRIFIER SI EMAIL EXISTE ============
    @GetMapping("/check-email/{email}")
    public ResponseEntity<Map<String, Object>> checkEmailExists(@PathVariable String email) {
        
        System.out.println("🔵 Checking if email exists: " + email);
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            boolean exists = userService.emailExists(email);
            
            response.put("email", email);
            response.put("exists", exists);
            response.put("success", true);
            
            System.out.println("✅ Email check completed for: " + email + " -> " + exists);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.out.println("❌ Error checking email: " + e.getMessage());
            
            response.put("email", email);
            response.put("exists", false);
            response.put("success", false);
            response.put("message", "Server error: " + e.getMessage());
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    // ============ LISTER TOUS LES UTILISATEURS ============
    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        
        System.out.println("🔵 Getting all users");
        
        try {
            List<UserResponse> users = userService.findAllUsers()
                .stream()
                .map(user -> {
                    UserResponse response = new UserResponse();
                    response.setId(user.getId());
                    response.setNom(user.getNom());
                    response.setEmail(user.getEmail());
                    response.setRole(user.getRole());
                    return response;
                })
                .collect(Collectors.toList());
            
            System.out.println("✅ Found " + users.size() + " users");
            return ResponseEntity.ok(users);
            
        } catch (Exception e) {
            System.out.println("❌ Error getting all users: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // ============ SUPPRIMER UN UTILISATEUR ============
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id) {
        
        System.out.println("🔵 Deleting user ID: " + id);
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Suppression directe sans vérification préalable
            userService.deleteUser(id);
            
            response.put("success", true);
            response.put("message", "User deleted successfully");
            response.put("deletedId", id);
            
            System.out.println("✅ User deleted: " + id);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.out.println("❌ Error deleting user: " + e.getMessage());
            
            response.put("success", false);
            response.put("message", "Server error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}