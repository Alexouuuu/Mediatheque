package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Realisateur {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String nationalite;
    private String email;
    
    public Realisateur() {}
    
    public Long getId() { return id;}
    public String getNom() { return nom;}
    public String getPrenom() { return prenom;}
    public String getNationalite() { return nationalite;}
    public String getEmail() { return email;}
    
    public void setNom(String nom) { this.nom = nom;}
    public void setPrenom(String prenom) { this.prenom = prenom;}
    public void setNationalite(String nationalite) { this.nationalite = nationalite;}
    public void setEmail(String email) { this.email = email;}
    
}
