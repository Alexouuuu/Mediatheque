package fr.mmi.mediatheque.repository;

import fr.mmi.mediatheque.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmRepo extends JpaRepository<Film, Long>{
    
}
