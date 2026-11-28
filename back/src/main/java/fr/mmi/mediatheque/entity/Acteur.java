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
    private Integer age;
    private String sexe;
    private String nationalite;
    private String email;
    private String maisonEdition;
    
    public Acteur() {}
    
    public Long getCode() { return code;}
    public String getNom() { return nom;}
    public String getPrenom() { return prenom;}
    public Integer getAge() { return age;}
    public String getSexe() { return sexe;}
    public String getNationalite() { return nationalite;}
    public String getEmail() { return email;}
    public String getMaisonEdition() { return maisonEdition;}
    
    public void setNom(String nom) {this.nom = nom;}
    public void setPrenom(String prenom) { this.prenom = prenom;}
    public void setAge(Integer age) { this.age = age;}
    public void setSexe(String sexe) { this.sexe = sexe;}
    public void setNationalite(String nationalite) { this.nationalite = nationalite;}
    public void setEmail(String email) { this.email = email;}
    public void setMaisonEdition(String maisonEdition) {this.maisonEdition = maisonEdition;}
}
