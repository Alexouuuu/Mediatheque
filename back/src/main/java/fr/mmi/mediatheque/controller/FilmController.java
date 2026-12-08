package fr.mmi.mediatheque.controller;

import java.util.List;
import fr.mmi.mediatheque.entity.*;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import fr.mmi.mediatheque.service.FilmService;
import fr.mmi.mediatheque.service.ActeurService;

@RestController 
@RequestMapping("/api/films")
@CrossOrigin(origins = "http://localhost:5173")
public class FilmController {
    private final FilmService filmService;
    private final ActeurService acteurService;
    
    public FilmController(FilmService filmService, ActeurService acteurService) {
        this.filmService = filmService;
        this.acteurService = acteurService;
    }
    
    @GetMapping 
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }
    
    @GetMapping("/{idFilm}")
    public Film findById(@PathVariable Long idFilm) {
        // findById renvoie un Optional : si le film n'existe pas, on répond 404 au lieu d'une page vide en 200
        return filmService.findById(idFilm)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Le film " + idFilm + " n'existe pas."));
    }
    
    @GetMapping("/genre/{codeGenre}")
    public List<Film> findByGenre(@PathVariable Long codeGenre) {
        return filmService.findByGenre(codeGenre);
    }
    
    @GetMapping("/realisateur/{idRealisateur}")
    public List<Film> findByRealisateur(@PathVariable Long idRealisateur) {
        return filmService.findByRealisateur(idRealisateur);
    }
    
    @GetMapping("/{idFilm}/acteurs")
    public List<Acteur> findByIdFilm(@PathVariable Long idFilm) {
        return acteurService.findByIdFilm(idFilm);
    }
    
    @GetMapping("/multi-realisateurs")
    public List<Film> filmsMultiRealisateurs() {
        return filmService.filmsMultiRealisateurs();
    }
    
    @GetMapping("/oscars")
    public List<Film> filmsParNbOscars() {
        return filmService.filmsParNbOscars();
    }
}
