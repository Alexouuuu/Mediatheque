package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity 
public class Genre {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;
    
    private String libelle;
    
    @ManyToMany(mappedBy = "genres") 
    @JsonIgnore 
    private List<Film> films = new ArrayList<>();
    
    public Genre() {}
    
    public Long getCode() { return code; }
    public void setCode(Long code) { this.code = code;}
    
    public String getLibelle() { return libelle;}
    public void setLibelle(String libelle) { this.libelle = libelle;}
    
    public List<Film> getFilms() { return films;}
    public void setFilms (List<Film> films) { this.films = films;}
}
