package fr.mmi.mediatheque.controller;

import java.util.List;
import fr.mmi.mediatheque.entity.*;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.mmi.mediatheque.service.FilmService;

@RestController 
@RequestMapping("/api/mediatheques")
@CrossOrigin(origins = "http://localhost:5173")
public class MediathequeController {
    private final FilmService filmService;
    
    public MediathequeController(FilmService filmService) {
        this.filmService = filmService;
    }
    
    @GetMapping
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }
    
    @GetMapping("/{id}")
    public Film getFilmById(Long id) {
        return filmService.getFilmById(id).orElse(null);
    }
    
}
