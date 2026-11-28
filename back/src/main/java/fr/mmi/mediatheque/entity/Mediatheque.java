package fr.mmi.mediatheque.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity 
public class Mediatheque {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String ville;
    
    @OneToMany(mappedBy = "mediatheque")  //toujours celui du côté "One" qui prend le mappedBy et la liste
    private List<Film> films = new ArrayList<>();
    
    public Mediatheque() {}
    
    public Long getId() { return id;}
    public String getNom() { return nom;}
    public String getVille() { return ville;} 
    
    public void setNom(String nom) { this.nom = nom;}
    public void setVille(String ville) { this.ville = ville;}
}
