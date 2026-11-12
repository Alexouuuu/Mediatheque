package fr.mmi.mediatheque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import java.util.List;
import java.util.ArrayList;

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
    
    @ManyToOne 
    @JoinColumn(name = "mediatheque_id")
    private Mediatheque mediatheque;
    
    @ManyToMany 
    @JoinTable( name= "film_genres", joinColumns = @JoinColumn(name="film_id"), inverseJoinColumns = @JoinColumn(name="genre_code"))
    private List<Genre> genres = new ArrayList<>();
    
    @ManyToMany 
    @JoinTable( name= "film_acteurs", joinColumns= @JoinColumn(name="film_id"), inverseJoinColumns = @JoinColumn(name="acteur_code"))
    private List<Acteur> acteurs = new ArrayList<>();
    
    @ManyToMany 
    @JoinTable( name= "film_realisateurs", joinColumns= @JoinColumn(name="film_id"), inverseJoinColumns = @JoinColumn(name="realisateur_id"))
    private List<Realisateur> realisateurs = new ArrayList<>();
    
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
    
    public Mediatheque getMediatheque() { return mediatheque;}
    public void setMediatheque(Mediatheque mediatheque) { this.mediatheque = mediatheque;}
    
    public List<Genre> getGenres() { return genres;}
    public void setGenres(List<Genre> genres) { this.genres = genres;}
    
    public List<Acteur> getActeurs() { return acteurs;}
    public void setActeurs(List<Acteur> acteurs) { this.acteurs = acteurs;}
    
    public List<Realisateur> getRealisateurs() { return realisateurs;}
    public void setRealisateurs(List<Realisateur> realisateurs) { this.realisateurs = realisateurs;}
}
