package fr.mmi.mediatheque.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.mmi.mediatheque.entity.Film;
import fr.mmi.mediatheque.repository.FilmRepo;

@Service 
public class FilmService {
    private final FilmRepo filmRepo;
    
    public FilmService(FilmRepo filmRepo){
        this.filmRepo = filmRepo;
    }
    
    public List<Film> getAllFilms() {
        return filmRepo.findAll();
    }
    
    public Optional<Film> findById(Long id) {
        return filmRepo.findById(id);
    }
    
    public List<Film> getFilmsByIdMediatheque(Long idMediatheque) {
        return filmRepo.findByMediatheque(idMediatheque);
    }
    
    public List<Film> findByGenre(Long code) {
        return filmRepo.findByGenre(code);
    }
    
    public List<Film> findByRealisateur(Long id) {
        return filmRepo.findByRealisateur(id);
    }
    
    public List<Film> findByActeur(Long code) {
        return filmRepo.findByActeur(code);
    }
    
    public List<Film> filmsMultiRealisateurs() {
        return filmRepo.filmsMultiRealisateurs();
    }
    
    public List<Film> filmsParNbOscars() {
        return filmRepo.filmsParNbOscars();
    }
}
