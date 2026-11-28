package fr.mmi.mediatheque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fr.mmi.mediatheque.entity.Mediatheque;

public interface MediathequeRepo extends JpaRepository<Mediatheque, Long>{
    
}
