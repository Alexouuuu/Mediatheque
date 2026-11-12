package fr.mmi.mediatheque.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.List;
import java.util.ArrayList;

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
    @JsonIgnore 
    private List<Film> films = new ArrayList<>();
    
    public Realisateur() {}
    
    public Long getId() { return id;}
    public void setId(Long id) { this.id = id;}
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    
    public String getNationalite() { return nationalite; }
    public void setNationalite(String nationalite) { this.nationalite = nationalite; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public List<Film> getFilms() { return films;}
    public void setFilms(List<Film> films) { this.films = films;}
    
    
    public int getNombreFilms() {
        return films.size();
    }
}
