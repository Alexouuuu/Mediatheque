package fr.mmi.mediatheque.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.mmi.mediatheque.entity.*;
import fr.mmi.mediatheque.service.RealisateurService;

@RestController 
@RequestMapping("/api/realisateurs")
@CrossOrigin(origins = "http://localhost:5173")
public class RealisateurController {
    private final RealisateurService realisateurService;
    
    public RealisateurController(RealisateurService realisateurService) {
        this.realisateurService = realisateurService;
    }
    
    @GetMapping 
    public List<Realisateur> getAllRealisateurs() {
        return realisateurService.getAllRealisateurs();
    }
    
    // le ou les réalisateurs avec le plus de films (ex aequo inclus)
    @GetMapping("/plus-de-films")
    public List<Realisateur> plusDeFilms() {
        return realisateurService.plusDeFilms();
    }
    
    // le classement complet, pour l'afficher dans le front
    @GetMapping("/classement")
    public List<Realisateur> triParNbFilms() {
        return realisateurService.triParNbFilms();
    }
}
