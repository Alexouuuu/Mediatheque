package fr.mmi.mediatheque.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.mmi.mediatheque.entity.Genre;
import fr.mmi.mediatheque.service.GenreService;

@RestController 
@RequestMapping("/api/genres")
@CrossOrigin(origins = "http://localhost:5173")
public class GenreController {
    private final GenreService genreService;
    
    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }
    
    @GetMapping 
    public List<Genre> getAllGenres() {
        return genreService.getAllGenres();
    }
}
