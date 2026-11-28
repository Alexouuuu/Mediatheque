package fr.mmi.mediatheque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fr.mmi.mediatheque.entity.Realisateur;

public interface RealisateurRepo extends JpaRepository<Realisateur, Long>{
    
}
