package fr.mmi.mediatheque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.mmi.mediatheque.entity.Mediatheque;
import fr.mmi.mediatheque.repository.MediathequeRepo;

@Service 
public class MediathequeService {
    private final MediathequeRepo mediathequeRepo;
    
    public MediathequeService(MediathequeRepo mediathequeRepo){
        this.mediathequeRepo = mediathequeRepo;
    }
    
    public List<Mediatheque> getAllMediatheques() {
        return mediathequeRepo.findAll();
    }
}
