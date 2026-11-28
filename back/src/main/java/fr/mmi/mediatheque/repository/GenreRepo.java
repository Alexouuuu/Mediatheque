package fr.mmi.mediatheque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fr.mmi.mediatheque.entity.Genre;

public interface GenreRepo extends JpaRepository<Genre, Long>{
    
}
