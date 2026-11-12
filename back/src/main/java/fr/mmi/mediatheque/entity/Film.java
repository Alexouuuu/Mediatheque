package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity 
public class Film {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String titre;
    private int anneeSortie;
    private int longueur;
    private String nationalite;
    private int nbOscars;
    
    public Film() {}
    
    public Long getId() { return id;}
    public void setId(Long id) { this.id = id;}
    
    public String getTitre() { return titre;}
    public void setTitre(String titre) { this.titre = titre;}
    
    public int getAnneeSortie() { return anneeSortie;}
    public void setAnneeSortie(int anneeSortie) { this.anneeSortie = anneeSortie;}
    
    public int getLongueur() { return longueur;}
    public void setLongueur(int longueur) { this.longueur = longueur;}
    
    public String getNationalite() { return nationalite;}
    public void setNationalite(String nationalite) { this.nationalite = nationalite;}
    
    public int getNbOscars() { return nbOscars;}
    public void setNbOscars(int nbOscars) { this.nbOscars = nbOscars;}
}
