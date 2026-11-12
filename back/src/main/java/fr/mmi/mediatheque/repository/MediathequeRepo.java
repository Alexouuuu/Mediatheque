package fr.mmi.mediatheque.repository;

import fr.mmi.mediatheque.entity.Mediatheque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MediathequeRepo extends JpaRepository<Mediatheque, Long>{
    
}
