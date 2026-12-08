package fr.mmi.mediatheque.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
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
    @Column(length = 500)
    private String affiche; // URL de l'affiche du film (image)
    
    @ManyToOne   //toujours la partie Many qui prend le JoinColumn 
    @JoinColumn(name = "mediatheque_id")
    private Mediatheque mediatheque;
    
    @ManyToMany  //ici , c'est celle qui est au centre des autres relations (si yen a) qui sera la classe propriétaire et qui aura les joinColumn , et l'autre les mappedBy, joinColumn c'est CETTE CLASSE LA et inverseJoinColumn c'est LA CLASSE CIBLE
    @JoinTable (name = "film_genre", joinColumns = @JoinColumn(name="film_id"), inverseJoinColumns = @JoinColumn(name="genre_code"))
    private List<Genre> genres = new ArrayList<>(); 
    
    @ManyToMany 
    @JoinTable (name = "film_acteur", joinColumns = @JoinColumn(name="film_id"), inverseJoinColumns = @JoinColumn (name="acteur_code"))
    private List<Acteur> acteurs = new ArrayList<>();
    
    @ManyToMany 
    @JoinTable (name = "film_realisateur", joinColumns = @JoinColumn (name = "film_id"), inverseJoinColumns = @JoinColumn (name="realisateur_id"))
    private List<Realisateur> realisateurs = new ArrayList<>();
    
    public Film() {}
    
    public Long getId() {return id;}
    public String getTitre() { return titre;}
    public Integer getAnneeSortie() { return anneeSortie;}
    public Integer getDuree() { return duree;}
    public String getNationalite() { return nationalite;}
    public Integer getNbOscars() { return nbOscars;}
    public String getAffiche() { return affiche;}
    
    public Mediatheque getMediatheque() { return mediatheque;}
    public List<Genre> getGenres() { return genres;}
    public List<Acteur> getActeurs() { return acteurs;}
    public List<Realisateur> getRealisateurs() { return realisateurs;}
    
    public void setTitre(String titre) { this.titre = titre;}
    public void setAnneeSortie(Integer anneeSortie) { this.anneeSortie = anneeSortie;}
    public void setDuree(Integer duree) { this.duree = duree;}
    public void setNationalite(String nationalite) { this.nationalite = nationalite;}
    public void setNbOscars(Integer nbOscars) { this.nbOscars = nbOscars;}
    public void setAffiche(String affiche) { this.affiche = affiche;}
    
    public void setMediatheque(Mediatheque mediatheque) { this.mediatheque = mediatheque;}
    public void setGenres(List<Genre> genres) { this.genres = genres;}
    public void setActeurs(List<Acteur> acteurs) {this.acteurs = acteurs;}
    public void setRealisateurs(List<Realisateur> realisateurs) { this.realisateurs = realisateurs;} 
}
