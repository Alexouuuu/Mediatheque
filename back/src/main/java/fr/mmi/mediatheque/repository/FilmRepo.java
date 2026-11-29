package fr.mmi.mediatheque.repository;

import fr.mmi.mediatheque.entity.Film;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FilmRepo extends JpaRepository<Film, Long>{
    @Query("SELECT DISTINCT f FROM Film f WHERE f.mediatheque.id = :mediatheque")
    List<Film> findByMediatheque(@Param("mediatheque") Long idMediatheque);
    
    @Query("SELECT DISTINCT f FROM Film f JOIN f.realisateurs r WHERE r.id = :idRealisateur")
    List<Film> findByRealisateur(@Param("idRealisateur") Long id);
    
    @Query("SELECT DISTINCT f FROM Film f JOIN f.genres g WHERE g.code = :codeGenre")
    List<Film> findByGenre(@Param("codeGenre") Long code);
    
    @Query("SELECT DISTINCT f FROM Film f JOIN f.acteurs a WHERE a.code = :codeActeur")
    List<Film> findByActeur(@Param("codeActeur") Long code);
    
    @Query("SELECT f FROM Film f ORDER BY f.nbOscars DESC , f.anneeSortie DESC")
    List<Film> filmsParNbOscars();
    
    @Query("SELECT f FROM Film f WHERE SIZE(f.realisateurs) > 1")
    List<Film> filmsMultiRealisateurs();
}
