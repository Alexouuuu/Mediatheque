package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Mediatheque {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String ville;
    
    public Mediatheque() {}
    
    public Long getId() { return id;}
    public String getNom() { return nom;}
    public String getVille() { return ville;} 
    
    public void setNom(String nom) { this.nom = nom;}
    public void setVille(String ville) { this.ville = ville;}
}
