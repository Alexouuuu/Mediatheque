package fr.mmi.mediatheque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.mmi.mediatheque.entity.Acteur;
import fr.mmi.mediatheque.repository.ActeurRepo;

@Service 
public class ActeurService {
    private final ActeurRepo acteurRepo;
    
    public ActeurService(ActeurRepo acteurRepo) {
        this.acteurRepo = acteurRepo;
    }
    
    public List<Acteur> getAllActeurs() {
        return acteurRepo.findAll();
    }
    
    // renvoie des acteurs, donc rangé dans ActeurService (même si on part d'un film)
    public List<Acteur> findByIdFilm(Long idFilm) {
        return acteurRepo.findByIdFilm(idFilm);
    }
}
