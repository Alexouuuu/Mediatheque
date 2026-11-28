package fr.mmi.mediatheque.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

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
    
    @ManyToMany(mappedBy = "acteurs")
    @JsonIgnore 
    private List<Film> films = new ArrayList<>();
    
    public Acteur() {}
    
    public Long getCode() { return code;}
    public String getNom() { return nom;}
    public String getPrenom() { return prenom;}
    public Integer getAge() { return age;}
    public String getSexe() { return sexe;}
    public String getNationalite() { return nationalite;}
    public String getEmail() { return email;}
    public String getMaisonEdition() { return maisonEdition;}
    public List<Film> getFilms() { return films;}
    
    public void setNom(String nom) {this.nom = nom;}
    public void setPrenom(String prenom) { this.prenom = prenom;}
    public void setAge(Integer age) { this.age = age;}
    public void setSexe(String sexe) { this.sexe = sexe;}
    public void setNationalite(String nationalite) { this.nationalite = nationalite;}
    public void setEmail(String email) { this.email = email;}
    public void setMaisonEdition(String maisonEdition) {this.maisonEdition = maisonEdition;}
    public void setFilms(List<Film> films) { this.films = films;}
}
