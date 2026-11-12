package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Mediatheque {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nom;
    private String ville;
    
    @OneToMany(mappedBy = "mediatheque")
    @JsonIgnore 
    private List<Film> films = new ArrayList<>();
    
    public Mediatheque() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}
    
    public String getNom() { return nom;}
    public void setNom(String nom) { this.nom = nom;}
    
    public String getVille() { return ville;}
    public void setVille(String ville) { this.ville = ville;}
    
    public List<Film> getFilms() { return films; }
    public void setFilms(List<Film> films) { this.films = films;}
}
