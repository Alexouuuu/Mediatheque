package fr.mmi.mediatheque.repository;

import fr.mmi.mediatheque.entity.Acteur;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ActeurRepo extends JpaRepository<Acteur, Long>{
    @Query("SELECT DISTINCT a FROM Acteur a JOIN a.films f WHERE f.id = :idFilm")
    List<Acteur> findByIdFilm(@Param("idFilm") Long id);
}
