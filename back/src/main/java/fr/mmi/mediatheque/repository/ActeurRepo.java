package fr.mmi.mediatheque.repository;

import fr.mmi.mediatheque.entity.Acteur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActeurRepo extends JpaRepository<Acteur, Long>{
    
}
