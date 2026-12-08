package fr.mmi.mediatheque.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.mmi.mediatheque.entity.Acteur;
import fr.mmi.mediatheque.entity.Film;
import fr.mmi.mediatheque.service.ActeurService;
import fr.mmi.mediatheque.service.FilmService;

@RestController 
@RequestMapping("/api/acteurs")
@CrossOrigin(origins = "http://localhost:5173")
public class ActeurController {
    private final ActeurService acteurService;
    private final FilmService filmService;
    
    public ActeurController(ActeurService acteurService, FilmService filmService) {
        this.acteurService = acteurService;
        this.filmService = filmService;
    }
    
    @GetMapping 
    public List<Acteur> getAllActeurs() {
        return acteurService.getAllActeurs();
    }
    
    // bonus : les films d'un acteur (l'inverse de "acteurs d'un film")
    @GetMapping("/{codeActeur}/films")
    public List<Film> findFilmsByActeur(@PathVariable Long codeActeur) {
        return filmService.findByActeur(codeActeur);
    }
}
