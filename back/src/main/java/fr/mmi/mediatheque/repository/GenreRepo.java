package fr.mmi.mediatheque.repository;

import fr.mmi.mediatheque.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepo extends JpaRepository<Genre, Long>{
    
}
