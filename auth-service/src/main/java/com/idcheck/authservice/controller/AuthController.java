package com.idcheck.authservice.controller;

import com.idcheck.authservice.dto.request.AuthRequest;
import com.idcheck.authservice.dto.request.RegisterRequest;
import com.idcheck.authservice.dto.request.VerifyCredentialsRequest;
import com.idcheck.authservice.dto.response.AuthResponse;
import com.idcheck.authservice.dto.response.UserResponse;
import com.idcheck.authservice.dto.response.VerifyCredentialsResponse;
import com.idcheck.authservice.dto.internal.CreateUserRequest;
import com.idcheck.authservice.model.RoleType;
import com.idcheck.authservice.feignclient.UserServiceClient;
import com.idcheck.authservice.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserServiceClient userServiceClient;

    // ============ ENDPOINT DE TEST ============
    @GetMapping("/test")
    public String test() {
        return "Auth Service is working with JWT and Feign!";
    }

    // ============ REGISTER ============
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody RegisterRequest request) {
        System.out.println("🔵 Register attempt for: " + request.getEmail());
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Validation
            if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Email requis !");
                return ResponseEntity.badRequest().body(response);
            }
            
            // Vérifier si email existe via user-service
            try {
                var emailCheckResponse = userServiceClient.checkEmailExists(request.getEmail().trim());
                
                if (emailCheckResponse.getStatusCode().is2xxSuccessful()) {
                    Map<String, Object> emailData = emailCheckResponse.getBody();
                    if (emailData != null && (boolean) emailData.get("exists")) {
                        response.put("success", false);
                        response.put("message", "Cet email est déjà utilisé !");
                        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
                    }
                }
            } catch (Exception e) {
                System.out.println("⚠️ Email check failed: " + e.getMessage());
                // Continue quand même, le user-service vérifiera aussi
            }
            
            // Validation des mots de passe
            if (request.getMotDePasse() == null || request.getMotDePasse().isEmpty()) {
                response.put("success", false);
                response.put("message", "Mot de passe requis !");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (!request.getMotDePasse().equals(request.getConfirmPassword())) {
                response.put("success", false);
                response.put("message", "Les mots de passe ne correspondent pas !");
                return ResponseEntity.badRequest().body(response);
            }
            
            // Préparer la requête pour user-service
            CreateUserRequest createUserRequest = new CreateUserRequest();
            createUserRequest.setEmail(request.getEmail().trim());
            createUserRequest.setPasswordHash(passwordEncoder.encode(request.getMotDePasse()));
            createUserRequest.setNom(request.getNom());
            createUserRequest.setRole(request.getRole() != null ? request.getRole().name() : RoleType.CLIENT.name());
            
            // Appeler user-service pour créer l'utilisateur
            UserResponse userResponse = userServiceClient.createUser(createUserRequest);
            System.out.println("✅ User created in user-service with ID: " + userResponse.getId());
            
            // Vérifier que le rôle n'est pas null
            if (userResponse.getRole() == null || userResponse.getRole().isEmpty()) {
                response.put("success", false);
                response.put("message", "Erreur : rôle utilisateur non défini !");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
            
            // Récupérer le rôle en tant que String pour JwtService
            String userRoleString = userResponse.getRole();
            
            // Générer JWT token
            String jwtToken = jwtService.generateToken(userResponse.getEmail(), userRoleString);
            String refreshToken = jwtService.generateRefreshToken(userResponse.getEmail(), userRoleString);
            
            response.put("success", true);
            response.put("message", "Inscription réussie !");
            response.put("userId", userResponse.getId());
            response.put("nom", userResponse.getNom());
            response.put("email", userResponse.getEmail());
            response.put("role", userRoleString);
            response.put("token", jwtToken);
            response.put("refreshToken", refreshToken);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            System.out.println("❌ Register error: " + e.getMessage());
            e.printStackTrace();
            
            response.put("success", false);
            response.put("message", "Erreur serveur: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    // ============ LOGIN ============
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody AuthRequest request) {
        System.out.println("🔵 Login attempt for: " + request.getEmail());
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // ============ VALIDATION RENFORCÉE ============
            if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Email requis !");
                return ResponseEntity.badRequest().body(response);
            }
            
            // ⭐⭐ CORRECTION : utilisez getMotDePasse() ⭐⭐
            String rawPassword = request.getMotDePasse();
            
            if (rawPassword == null || rawPassword.trim().isEmpty()) {
                System.out.println("❌ Password is null or empty!");
                response.put("success", false);
                response.put("message", "Mot de passe requis !");
                return ResponseEntity.badRequest().body(response);
            }
            
            String email = request.getEmail().trim();
            rawPassword = rawPassword.trim();
            System.out.println("🔵 Raw password length: " + rawPassword.length());
            System.out.println("🔵 Raw password (masked): " + rawPassword.charAt(0) + "****" + rawPassword.charAt(rawPassword.length() - 1));
            // ============================================
            
            // Vérifier les credentials via user-service
            VerifyCredentialsRequest verifyRequest = new VerifyCredentialsRequest();
            verifyRequest.setEmail(email);
            
            // ⭐ ENVOYER LE MOT DE PASSE EN CLAIR (user-service fera la vérification)
            verifyRequest.setPassword(rawPassword); 
            
            System.out.println("🔵 [Auth] Sending verification request to user-service");
            System.out.println("🔵 Email: " + verifyRequest.getEmail());
            System.out.println("🔵 Password present: " + (verifyRequest.getPassword() != null));
            System.out.println("🔵 Password length: " + (verifyRequest.getPassword() != null ? verifyRequest.getPassword().length() : 0));
            
            VerifyCredentialsResponse verifyResponse = userServiceClient.verifyCredentials(verifyRequest);
            
            if (!verifyResponse.isValid()) {
                response.put("success", false);
                response.put("message", "Email ou mot de passe incorrect !");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
            
            System.out.println("✅ User authenticated: " + verifyResponse.getEmail());
            System.out.println("🔵 User role from verifyResponse: " + verifyResponse.getRole());
            
            // Vérifier que le rôle n'est pas null avant conversion
            String userRoleString = verifyResponse.getRole();
            if (userRoleString == null || userRoleString.isEmpty()) {
                System.out.println("❌ User role is null or empty in verifyResponse");
                System.out.println("❌ Check database for user: " + verifyResponse.getEmail());
                response.put("success", false);
                response.put("message", "Erreur de rôle utilisateur !");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
            
            // Nettoyer le rôle (enlever espaces, standardiser)
            userRoleString = userRoleString.trim().toUpperCase();
            System.out.println("🔵 User role after cleaning: '" + userRoleString + "'");
            
            // Générer les tokens JWT
            String jwtToken = jwtService.generateToken(verifyResponse.getEmail(), userRoleString);
            String refreshToken = jwtService.generateRefreshToken(verifyResponse.getEmail(), userRoleString);
            
            // Créer réponse AuthResponse
            AuthResponse authResponse = new AuthResponse();
            authResponse.setEmail(verifyResponse.getEmail());
            
            try {
                // Tenter la conversion String -> RoleType
                authResponse.setRole(RoleType.valueOf(userRoleString));
                System.out.println("✅ Role converted successfully: " + userRoleString);
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️ Role conversion failed for value: '" + userRoleString + "'");
                System.out.println("⚠️ Available roles: " + java.util.Arrays.toString(RoleType.values()));
                // Si conversion échoue, utiliser un rôle par défaut (CLIENT)
                authResponse.setRole(RoleType.CLIENT);
                userRoleString = RoleType.CLIENT.name(); // Mettre à jour pour cohérence
            }
            
            authResponse.setToken(jwtToken);
            authResponse.setRefreshToken(refreshToken);
            
            response.put("success", true);
            response.put("message", "Login réussi !");
            response.put("data", authResponse);
            response.put("userId", verifyResponse.getUserId());
            response.put("email", verifyResponse.getEmail());
            response.put("role", userRoleString);
            response.put("token", jwtToken);
            response.put("refreshToken", refreshToken);
            
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            // Cas où le rôle n'est pas valide pour RoleType.valueOf()
            System.out.println("❌ Role conversion error: " + e.getMessage());
            e.printStackTrace();
            
            response.put("success", false);
            response.put("message", "Erreur de rôle utilisateur !");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        } catch (Exception e) {
            System.out.println("❌ Login error: " + e.getMessage());
            e.printStackTrace();
            
            // Message plus précis
            String errorMessage = "Erreur d'authentification";
            if (e.getMessage() != null) {
                if (e.getMessage().contains("rawPassword")) {
                    errorMessage = "Erreur : mot de passe invalide";
                } else if (e.getMessage().contains("Feign") || e.getMessage().contains("Connection")) {
                    errorMessage = "Erreur de connexion au service utilisateur";
                } else if (e.getMessage().contains("404") || e.getMessage().contains("Not Found")) {
                    errorMessage = "Service utilisateur non disponible";
                }
            }
            
            response.put("success", false);
            response.put("message", errorMessage);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    // ============ REFRESH TOKEN ============
    @PostMapping("/refresh-token")
    public ResponseEntity<Map<String, Object>> refreshToken(@RequestBody Map<String, String> request) {
        String refreshToken = request.get("refreshToken");
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            if (refreshToken == null || refreshToken.isEmpty()) {
                response.put("success", false);
                response.put("message", "Refresh token requis !");
                return ResponseEntity.badRequest().body(response);
            }
            
            // Extraire l'email et rôle du token
            String userEmail = jwtService.extractUsername(refreshToken);
            String userRole = jwtService.extractRole(refreshToken);
            
            if (userEmail != null && userRole != null) {
                // Vérifier si le token est valide
                if (jwtService.isTokenValid(refreshToken, userEmail)) {
                    String newAccessToken = jwtService.generateToken(userEmail, userRole);
                    
                    response.put("success", true);
                    response.put("token", newAccessToken);
                    response.put("refreshToken", refreshToken);
                    response.put("email", userEmail);
                    response.put("role", userRole);
                    return ResponseEntity.ok(response);
                }
            }
            
            response.put("success", false);
            response.put("message", "Refresh token invalide !");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
            
        } catch (Exception e) {
            System.out.println("❌ Refresh token error: " + e.getMessage());
            
            response.put("success", false);
            response.put("message", "Token invalide ou expiré !");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
        }
    }

    // ============ VALIDATE TOKEN ============
    @PostMapping("/validate-token")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            if (token == null || token.isEmpty()) {
                response.put("success", false);
                response.put("message", "Token requis !");
                return ResponseEntity.badRequest().body(response);
            }
            
            String userEmail = jwtService.extractUsername(token);
            String userRole = jwtService.extractRole(token);
            
            if (userEmail != null && jwtService.isTokenValid(token, userEmail)) {
                response.put("success", true);
                response.put("valid", true);
                response.put("email", userEmail);
                response.put("role", userRole);
                response.put("message", "Token valide !");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", true);
                response.put("valid", false);
                response.put("message", "Token invalide ou expiré !");
                return ResponseEntity.ok(response);
            }
            
        } catch (Exception e) {
            System.out.println("❌ Validate token error: " + e.getMessage());
            
            response.put("success", false);
            response.put("valid", false);
            response.put("message", "Erreur lors de la validation du token");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}