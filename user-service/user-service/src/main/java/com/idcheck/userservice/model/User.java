package com.idcheck.userservice.model;

public class User {

    private Long idUtilisateur;
    private String nom;
    private String email;
    private String motDePasse;
    private Long roleId;

    // Constructeur vide
    public User() {}

    // Constructeur avec tous les champs
    public User(Long idUtilisateur, String nom, String email, String motDePasse, Long roleId) {
        this.idUtilisateur = idUtilisateur;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.roleId = roleId;
    }

    // Getters et Setters
    public Long getIdUtilisateur() { return idUtilisateur; }
    public void setIdUtilisateur(Long idUtilisateur) { this.idUtilisateur = idUtilisateur; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public Long getRoleId() { return roleId; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }
}
