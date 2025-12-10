package com.idcheck.userservice.service;

import com.idcheck.userservice.model.User;
import com.idcheck.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    // ============ CRÉER USER ============
    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Un utilisateur avec cet email existe déjà");
        }
        
        // HASHEZ ICI
        String hashedPassword = passwordEncoder.encode(user.getMotDePasse());
        user.setMotDePasse(hashedPassword);
        
        return userRepository.save(user);
    }
    
    // ============ VÉRIFIER CREDENTIALS ============
    public Optional<User> verifyCredentials(String email, String inputPassword) {
        return userRepository.findByEmail(email)
            .filter(user -> passwordEncoder.matches(inputPassword, user.getMotDePasse()));
    }
    
    // ============ TROUVER PAR EMAIL ============
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    // ============ EMAIL EXISTE ? ============
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
    
    // ============ LISTER TOUS ============
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
    
    // ============ SUPPRIMER ============
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}