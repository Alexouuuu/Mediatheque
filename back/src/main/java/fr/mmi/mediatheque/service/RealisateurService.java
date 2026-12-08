package fr.mmi.mediatheque.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.mmi.mediatheque.entity.Realisateur;
import fr.mmi.mediatheque.repository.RealisateurRepo;

@Service 
public class RealisateurService {
    private final RealisateurRepo realisateurRepo;
    
    public RealisateurService(RealisateurRepo realisateurRepo) {
        this.realisateurRepo = realisateurRepo;
    }
    
    public List<Realisateur> getAllRealisateurs() {
        return realisateurRepo.findAll();
    }
    
    // classement complet, du réalisateur qui a le plus de films au moins
    public List<Realisateur> triParNbFilms() {
        return realisateurRepo.triParNbFilms();
    }
    
    // le ou les réalisateurs avec le plus de films (gestion des ex aequo) :
    // 1. on prend le nombre de films du premier de la liste triée (le meilleur score)
    // 2. on garde tous ceux qui ont ce même nombre
    public List<Realisateur> plusDeFilms() {
        List<Realisateur> classement = realisateurRepo.triParNbFilms();
        List<Realisateur> premiers = new ArrayList<>();
        if (classement.isEmpty()) {
            return premiers;
        }
        int meilleurScore = classement.get(0).getNbFilms();
        for (Realisateur r : classement) {
            if (r.getNbFilms() == meilleurScore) {
                premiers.add(r);
            }
        }
        return premiers;
    }
}
