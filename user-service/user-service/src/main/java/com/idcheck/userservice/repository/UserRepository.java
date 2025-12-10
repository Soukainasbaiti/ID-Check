package com.idcheck.userservice.repository;

import com.idcheck.userservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring Data JPA génère automatiquement cette requête
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    // Méthode optionnelle si tu veux une requête explicite
    // Optional<User> findByEmailAndMotDePasse(String email, String motDePasse);
}