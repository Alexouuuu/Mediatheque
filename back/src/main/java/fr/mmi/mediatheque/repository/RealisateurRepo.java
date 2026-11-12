package fr.mmi.mediatheque.repository;

import fr.mmi.mediatheque.entity.Realisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RealisateurRepo extends JpaRepository<Realisateur, Long>{
    
}
