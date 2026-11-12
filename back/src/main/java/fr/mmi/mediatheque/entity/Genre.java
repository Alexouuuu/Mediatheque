package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Genre {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;
    
    private String libelle;
    
    public Genre() {}
    
    public Long getCode() { return code; }
    public void setCode(Long code) { this.code = code;}
    
    public String getLibelle() { return libelle;}
    public void setLibelle(String libelle) { this.libelle = libelle;}
}
