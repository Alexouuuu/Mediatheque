package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity 
public class Film {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private Integer anneeSortie;
    private Integer duree;
    private String nationalite;
    private Integer nbOscars;
    
    @ManyToOne   //toujours la partie Many qui prend le JoinColumn 
    @JoinColumn(name = "mediatheque_id")
    private Mediatheque mediatheque;
    
    public Film() {}
    
    public Long getId() {return id;}
    public String getTitre() { return titre;}
    public Integer getAnneeSortie() { return anneeSortie;}
    public Integer getDuree() { return duree;}
    public String getNationalite() { return nationalite;}
    public Integer getNbOscars() { return nbOscars;}
    
    public void setTitre(String titre) { this.titre = titre;}
    public void setAnneeSortie(Integer anneeSortie) { this.anneeSortie = anneeSortie;}
    public void setDuree(Integer duree) { this.duree = duree;}
    public void setNationalite(String nationalite) { this.nationalite = nationalite;}
    public void setNbOscars(Integer nbOscars) { this.nbOscars = nbOscars;}
}
