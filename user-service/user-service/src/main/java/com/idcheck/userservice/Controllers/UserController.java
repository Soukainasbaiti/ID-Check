package com.idcheck.userservice.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.idcheck.userservice.model.User;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private List<User> users = new ArrayList<>();
    private Long nextId = 1L; // Simule un auto-increment pour idUtilisateur

    // Ajouter un utilisateur
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        user.setIdUtilisateur(nextId++);  // ✅ setter
        users.add(user);
        return ResponseEntity.ok(user);
    }

    // Récupérer tous les utilisateurs
    @GetMapping
    public List<User> getAllUsers() {
        return users;
    }

    // Récupérer un utilisateur par id
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        for (User user : users) {
            if (user.getIdUtilisateur().equals(id)) {  // ✅ getter
                return ResponseEntity.ok(user);
            }
        }
        return ResponseEntity.notFound().build();
    }
}
