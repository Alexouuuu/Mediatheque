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
public class Genre {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;
    private String libelle;
    
    @ManyToMany(mappedBy = "genres") //optionnel mais toujours bon de le mettre au cas où
    @JsonIgnore 
    private List<Film> films = new ArrayList<>();
    
    public Genre() {}
    
    public Long getCode() { return code;}
    public String getLibelle() { return libelle; }
    public List<Film> getFilms() { return films;}
    
    public void setLibelle(String libelle) { this.libelle = libelle;}
    public void setFilms(List<Film> films) { this.films = films;}
}
