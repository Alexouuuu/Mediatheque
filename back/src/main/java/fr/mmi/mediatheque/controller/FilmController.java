package fr.mmi.mediatheque.controller;

import java.util.List;
import fr.mmi.mediatheque.entity.*;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public List<Film> findById(@PathVariable Long idFilm) {
        return filmService.findById(idFilm).orElse(null);
    }
    
    @GetMapping("/genre/{codeGenre}")
    public List<Film> findByGenre(@PathVariable Long codeGenre) {
        return filmService.findByGenre(codeGenre).orElse(null);
    }
    
    @GetMapping("/realisateur/{idRealisateur}")
    public List<Film> findByRealisateur(@PathVariable Long idRealisateur) {
        return filmService.findByRealisateur(idRealisateur).orElse(null);
    }
    
    @GetMapping("/{idFilm}/acteurs")
    public List<Film> findByIdFilm(@PathVariable Long idFilm) {
        return acteurService.findByIdFilm(idFilm).orElse(null);
    }
    
    @GetMapping("/films/multi-realisateurs")
    public List<Film> filmsMultiRealisateurs() {
        return filmService.filmsMultiRealisateurs();
    }
    
    @GetMapping("/films/oscars")
    public List<Film> filmsParNbOscars() {
        return filmService.filmsParNbOscars();
    }
}
