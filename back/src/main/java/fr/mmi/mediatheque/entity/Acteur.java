package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Acteur {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;
    
    private String nom;
    private String prenom;
    private int age;
    private String genre;
    private String nationalite;
    private String email;
    private String maisonEdition;
    
    public Acteur() {}
    
    public Long getCode() { return code;}
    public void setCode(Long code) { this.code = code;}
    
    public String getNom() { return nom;}
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom;}
    public void setPrenom(String prenom) { this.prenom = prenom;}
    
    public int getAge() { return age;}
    public void setAge(int age) { this.age = age;}
    
    public String getGenre() { return genre;}
    public void setGenre(String genre) {this.genre = genre;}
    
    public String getNationalite() { return nationalite;}
    public void setNationalite(String nationalite) { this.nationalite = nationalite;}
    
    public String getEmail() { return email;}
    public void setEmail(String email) {this.email = email;}
    
    public String getMaisonEdition() { return maisonEdition; }
    public void setMaisonEdition(String maisonEdition) { this.maisonEdition = maisonEdition;}
}
