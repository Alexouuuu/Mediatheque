package fr.mmi.mediatheque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.mmi.mediatheque.entity.Genre;
import fr.mmi.mediatheque.repository.GenreRepo;

@Service 
public class GenreService {
    private final GenreRepo genreRepo;
    
    public GenreService(GenreRepo genreRepo) {
        this.genreRepo = genreRepo;
    }
    
    public List<Genre> getAllGenres() {
        return genreRepo.findAll();
    }
}
