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
public class Realisateur {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String nationalite;
    private String email;
    
    @ManyToMany(mappedBy = "realisateurs")
    @JsonIgnore // on pourra donc accéder a films par appel , et sera pas mis automatiquement dans le Json de Realisateur
    private List<Film> films = new ArrayList<>();
    
    public Realisateur() {}
    
    public Long getId() { return id;}
    public String getNom() { return nom;}
    public String getPrenom() { return prenom;}
    public String getNationalite() { return nationalite;}
    public String getEmail() { return email;}
    public List<Film> getFilms() {return films;}
    
    public void setNom(String nom) { this.nom = nom;}
    public void setPrenom(String prenom) { this.prenom = prenom;}
    public void setNationalite(String nationalite) { this.nationalite = nationalite;}
    public void setEmail(String email) { this.email = email;}
    public void setFilms(List<Film> films) { this.films = films;}
    
    public Integer getNbFilms() { 
        return films.size();
    } 
}
