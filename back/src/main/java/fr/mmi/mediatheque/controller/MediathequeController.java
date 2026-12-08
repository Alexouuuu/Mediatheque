package fr.mmi.mediatheque.controller;

import java.util.List;
import fr.mmi.mediatheque.entity.*;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.mmi.mediatheque.service.FilmService;
import fr.mmi.mediatheque.service.MediathequeService;

@RestController 
@RequestMapping("/api/mediatheques")
@CrossOrigin(origins = "http://localhost:5173")
public class MediathequeController {
    private final FilmService filmService;
    private final MediathequeService mediathequeService;
    
    public MediathequeController(FilmService filmService, MediathequeService mediathequeService) {
        this.filmService = filmService;
        this.mediathequeService = mediathequeService;
    }
    
    @GetMapping
    public List<Mediatheque> getAllMediatheques() {
        return mediathequeService.getAllMediatheques();
    }
    
    @GetMapping("/{idMediatheque}/films")
    public List<Film> getFilmsByIdMediatheque(@PathVariable Long idMediatheque) {
        return filmService.getFilmsByIdMediatheque(idMediatheque);
    }
    
}
