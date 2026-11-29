package fr.mmi.mediatheque.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import fr.mmi.mediatheque.entity.Realisateur;

public interface RealisateurRepo extends JpaRepository<Realisateur, Long>{
    @Query("SELECT r FROM Realisateur r ORDER BY SIZE(r.films) DESC")
    List<Realisateur> triParNbFilms();
}
