package fr.mmi.mediatheque.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import fr.mmi.mediatheque.entity.*;
import fr.mmi.mediatheque.repository.*;

@Component 
public class DataLoader implements CommandLineRunner{
    
    private final MediathequeRepo mediathequeRepo;
    private final ActeurRepo acteurRepo;
    private final FilmRepo filmRepo;
    private final GenreRepo genreRepo;
    private final RealisateurRepo realisateurRepo;
    
    public DataLoader(MediathequeRepo mediathequeRepo, ActeurRepo acteurRepo, FilmRepo filmRepo, GenreRepo genreRepo, RealisateurRepo realisateurRepo) {
        this.mediathequeRepo = mediathequeRepo;
        this.acteurRepo = acteurRepo;
        this.filmRepo = filmRepo;
        this.genreRepo = genreRepo;
        this.realisateurRepo = realisateurRepo;
    }
    
    @Override 
    public void run(String... args) {
        
        //  Initialisation des objets
        //  --- Mediatheques ---
        Mediatheque paris = new Mediatheque();
        paris.setNom("Médiathèque de Paris");
        paris.setVille("Paris");
        mediathequeRepo.save(paris);
        
        Mediatheque marseille = new Mediatheque();
        marseille.setNom("Médiathèque de Marseille");
        marseille.setVille("Marseille");
        mediathequeRepo.save(marseille);
        
        Mediatheque toulouse = new Mediatheque();
        toulouse.setNom("Médiathèque de Toulouse");
        toulouse.setVille("Toulouse");
        mediathequeRepo.save(toulouse);
        
        //  --- Genres ---
        Genre drame = new Genre();
        drame.setLibelle("Drame");
        genreRepo.save(drame);
        
        Genre action = new Genre();
        action.setLibelle("Action");
        genreRepo.save(action);
        
        Genre romance = new Genre();
        romance.setLibelle("Romance");
        genreRepo.save(romance);
        
        Genre scienceFiction = new Genre();
        scienceFiction.setLibelle("Science-Fiction");
        genreRepo.save(scienceFiction);
        
        Genre thriller = new Genre();
        thriller.setLibelle("Thriller");
        genreRepo.save(thriller);
        
        Genre comedie = new Genre();
        comedie.setLibelle("Comédie");
        genreRepo.save(comedie);
        
        //  --- Réalisateurs ---
        Realisateur jamesCameron = new Realisateur();
        jamesCameron.setNom("Cameron");
        jamesCameron.setPrenom("James");
        jamesCameron.setNationalite("Canada");
        jamesCameron.setEmail("james.cameron@example.com");
        realisateurRepo.save(jamesCameron);
        
        Realisateur davidFincher = new Realisateur();
        davidFincher.setNom("Fincher");
        davidFincher.setPrenom("David");
        davidFincher.setNationalite("États-Unis");
        davidFincher.setEmail("david.fincher@example.com");
        realisateurRepo.save(davidFincher);
        
        Realisateur lanaWachowski = new Realisateur();
        lanaWachowski.setNom("Wachowski");
        lanaWachowski.setPrenom("Lana");
        lanaWachowski.setNationalite("États-Unis");
        lanaWachowski.setEmail("lana.wachowski@example.com");
        realisateurRepo.save(lanaWachowski);
        
        Realisateur lillyWachowski = new Realisateur();
        lillyWachowski.setNom("Wachowski");
        lillyWachowski.setPrenom("Lilly");
        lillyWachowski.setNationalite("États-Unis");
        lillyWachowski.setEmail("lilly.wachowski@example.com");
        realisateurRepo.save(lillyWachowski);
        
        Realisateur christopherNolan = new Realisateur();
        christopherNolan.setNom("Nolan");
        christopherNolan.setPrenom("Christopher");
        christopherNolan.setNationalite("Grande-Bretagne");
        christopherNolan.setEmail("christopher.nolan@example.com");
        realisateurRepo.save(christopherNolan);
        
        Realisateur olivierNakache = new Realisateur();
        olivierNakache.setNom("Nakache");
        olivierNakache.setPrenom("Olivier");
        olivierNakache.setNationalite("France");
        olivierNakache.setEmail("olivier.nakache@example.com");
        realisateurRepo.save(olivierNakache);
        
        Realisateur ericToledano = new Realisateur();
        ericToledano.setNom("Toledano");
        ericToledano.setPrenom("Éric");
        ericToledano.setNationalite("France");
        ericToledano.setEmail("eric.toledano@example.com");
        realisateurRepo.save(ericToledano);
        
        // --- Acteurs ---
        Acteur leoDicaprio = new Acteur();
        leoDicaprio.setNom("DiCaprio");
        leoDicaprio.setPrenom("Leonardo");
        leoDicaprio.setAge(52);
        leoDicaprio.setSexe("Homme");
        leoDicaprio.setNationalite("États-Unis");
        leoDicaprio.setEmail("leonardo.dicaprio@example.com");
        leoDicaprio.setMaisonEdition("Studio A");
        acteurRepo.save(leoDicaprio);
        
        Acteur kateWinslet = new Acteur();
        kateWinslet.setNom("Winslet");
        kateWinslet.setPrenom("Kate");
        kateWinslet.setAge(51);
        kateWinslet.setSexe("Femme");
        kateWinslet.setNationalite("Grande-Bretagne");
        kateWinslet.setEmail("kate.winslet@example.com");
        kateWinslet.setMaisonEdition("Studio A");
        acteurRepo.save(kateWinslet);
        
        Acteur samWorthington = new Acteur();
        samWorthington.setNom("Worthington");
        samWorthington.setPrenom("Sam");
        samWorthington.setAge(50);
        samWorthington.setSexe("Homme");
        samWorthington.setNationalite("Australie");
        samWorthington.setEmail("sam.worthington@example.com");
        samWorthington.setMaisonEdition("Studio B");
        acteurRepo.save(samWorthington);
        
        Acteur zoeSaldana = new Acteur();
        zoeSaldana.setNom("Saldana");
        zoeSaldana.setPrenom("Zoe");
        zoeSaldana.setAge(48);
        zoeSaldana.setSexe("Femme");
        zoeSaldana.setNationalite("États-Unis");
        zoeSaldana.setEmail("zoe.saldana@example.com");
        zoeSaldana.setMaisonEdition("Studio B");
        acteurRepo.save(zoeSaldana);
        
        Acteur arnoldSchwarzenegger = new Acteur();
        arnoldSchwarzenegger.setNom("Schwarzenegger");
        arnoldSchwarzenegger.setPrenom("Arnold");
        arnoldSchwarzenegger.setAge(79);
        arnoldSchwarzenegger.setSexe("Homme");
        arnoldSchwarzenegger.setNationalite("États-Unis");
        arnoldSchwarzenegger.setEmail("arnold.schwarzenegger@example.com");
        arnoldSchwarzenegger.setMaisonEdition("Studio C");
        acteurRepo.save(arnoldSchwarzenegger);
        
        Acteur lindaHamilton = new Acteur();
        lindaHamilton.setNom("Hamilton");
        lindaHamilton.setPrenom("Linda");
        lindaHamilton.setAge(70);
        lindaHamilton.setSexe("Femme");
        lindaHamilton.setNationalite("États-Unis");
        lindaHamilton.setEmail("linda.hamilton@example.com");
        lindaHamilton.setMaisonEdition("Studio C");
        acteurRepo.save(lindaHamilton);
        
        Acteur bradPitt = new Acteur();
        bradPitt.setNom("Pitt");
        bradPitt.setPrenom("Brad");
        bradPitt.setAge(62);
        bradPitt.setSexe("Homme");
        bradPitt.setNationalite("États-Unis");
        bradPitt.setEmail("brad.pitt@example.com");
        bradPitt.setMaisonEdition("Studio D");
        acteurRepo.save(bradPitt);
        
        Acteur edwardNorton = new Acteur();
        edwardNorton.setNom("Norton");
        edwardNorton.setPrenom("Edward");
        edwardNorton.setAge(57);
        edwardNorton.setSexe("Homme");
        edwardNorton.setNationalite("États-Unis");
        edwardNorton.setEmail("edward.norton@example.com");
        edwardNorton.setMaisonEdition("Studio D");
        acteurRepo.save(edwardNorton);
        
        Acteur keanuReeves = new Acteur();
        keanuReeves.setNom("Reeves");
        keanuReeves.setPrenom("Keanu");
        keanuReeves.setAge(62);
        keanuReeves.setSexe("Homme");
        keanuReeves.setNationalite("Canada");
        keanuReeves.setEmail("keanu.reeves@example.com");
        keanuReeves.setMaisonEdition("Studio A");
        acteurRepo.save(keanuReeves);
        
        Acteur carrieanneMoss = new Acteur();
        carrieanneMoss.setNom("Moss");
        carrieanneMoss.setPrenom("Carrie-Anne");
        carrieanneMoss.setAge(59);
        carrieanneMoss.setSexe("Femme");
        carrieanneMoss.setNationalite("Canada");
        carrieanneMoss.setEmail("carrieanne.moss@example.com");
        carrieanneMoss.setMaisonEdition("Studio B");
        acteurRepo.save(carrieanneMoss);
        
        Acteur marionCotillard = new Acteur();
        marionCotillard.setNom("Cotillard");
        marionCotillard.setPrenom("Marion");
        marionCotillard.setAge(51);
        marionCotillard.setSexe("Femme");
        marionCotillard.setNationalite("France");
        marionCotillard.setEmail("marion.cotillard@example.com");
        marionCotillard.setMaisonEdition("Studio C");
        acteurRepo.save(marionCotillard);
        
        Acteur omarSy = new Acteur();
        omarSy.setNom("Sy");
        omarSy.setPrenom("Omar");
        omarSy.setAge(48);
        omarSy.setSexe("Homme");
        omarSy.setNationalite("France");
        omarSy.setEmail("omar.sy@example.com");
        omarSy.setMaisonEdition("Studio D");
        acteurRepo.save(omarSy);
        
        Acteur francoisCluzet = new Acteur();
        francoisCluzet.setNom("Cluzet");
        francoisCluzet.setPrenom("François");
        francoisCluzet.setAge(71);
        francoisCluzet.setSexe("Homme");
        francoisCluzet.setNationalite("France");
        francoisCluzet.setEmail("francois.cluzet@example.com");
        francoisCluzet.setMaisonEdition("Studio D");
        acteurRepo.save(francoisCluzet);
        
        // --- Films --- 
        Film titanic = new Film();
        titanic.setTitre("Titanic");
        titanic.setAnneeSortie(1997);
        titanic.setDuree(194); //durée en minutes
        titanic.setNationalite("États-Unis");
        titanic.setNbOscars(11);
        
        Film avatar = new Film();
        avatar.setTitre("Avatar");
        avatar.setAnneeSortie(2009);
        avatar.setDuree(162);
        avatar.setNationalite("États-Unis");
        avatar.setNbOscars(3);
        
        Film terminator2 = new Film();
        terminator2.setTitre("Terminator 2");
        terminator2.setAnneeSortie(1991);
        terminator2.setDuree(137);
        terminator2.setNationalite("États-Unis");
        terminator2.setNbOscars(4);
        
        Film fightClub = new Film();
        fightClub.setTitre("Fight Club");
        fightClub.setAnneeSortie(1999);
        fightClub.setDuree(139);
        fightClub.setNationalite("États-Unis");
        fightClub.setNbOscars(0);
        
        Film matrix = new Film();
        matrix.setTitre("Matrix");
        matrix.setAnneeSortie(1999);
        matrix.setDuree(136);
        matrix.setNationalite("États-Unis");
        matrix.setNbOscars(4);
        
        Film inception = new Film();
        inception.setTitre("Inception");
        inception.setAnneeSortie(2010);
        inception.setDuree(148);
        inception.setNationalite("États-Unis");
        inception.setNbOscars(4);
        
        Film intouchables = new Film();
        intouchables.setTitre("Intouchables");
        intouchables.setAnneeSortie(2011);
        intouchables.setDuree(112);
        intouchables.setNationalite("France");
        intouchables.setNbOscars(null);
        
        // --- Relations ---
        
        titanic.setMediatheque(toulouse);
        titanic.getGenres().add(drame);
        titanic.getGenres().add(romance);
        titanic.getRealisateurs().add(jamesCameron);
        titanic.getActeurs().add(leoDicaprio);
        titanic.getActeurs().add(kateWinslet);
        
        avatar.setMediatheque(paris);
        avatar.getGenres().add(scienceFiction);
        avatar.getGenres().add(action);
        avatar.getRealisateurs().add(jamesCameron);
        avatar.getActeurs().add(samWorthington);
        avatar.getActeurs().add(zoeSaldana);
        
        terminator2.setMediatheque(marseille);
        terminator2.getGenres().add(action);
        terminator2.getGenres().add(scienceFiction);
        terminator2.getRealisateurs().add(jamesCameron);
        terminator2.getActeurs().add(arnoldSchwarzenegger);
        terminator2.getActeurs().add(lindaHamilton);
        
        fightClub.setMediatheque(paris);
        fightClub.getGenres().add(drame);
        fightClub.getGenres().add(thriller);
        fightClub.getRealisateurs().add(davidFincher);
        fightClub.getActeurs().add(bradPitt);
        fightClub.getActeurs().add(edwardNorton);
        
        matrix.setMediatheque(toulouse);
        matrix.getGenres().add(action);
        matrix.getGenres().add(scienceFiction);
        matrix.getRealisateurs().add(lanaWachowski);
        matrix.getRealisateurs().add(lillyWachowski);
        matrix.getActeurs().add(keanuReeves);
        matrix.getActeurs().add(carrieanneMoss);
        
        inception.setMediatheque(marseille);
        inception.getGenres().add(scienceFiction);
        inception.getGenres().add(thriller);
        inception.getRealisateurs().add(christopherNolan);
        inception.getActeurs().add(leoDicaprio);
        inception.getActeurs().add(marionCotillard);
        
        intouchables.setMediatheque(paris);
        intouchables.getGenres().add(comedie);
        intouchables.getGenres().add(drame);
        intouchables.getRealisateurs().add(olivierNakache);
        intouchables.getRealisateurs().add(ericToledano);
        intouchables.getActeurs().add(omarSy);
        intouchables.getActeurs().add(francoisCluzet);
        
        filmRepo.saveAll(List.of(titanic, avatar, terminator2, fightClub, matrix, inception, intouchables));
        
        // --- Tests pour respecter les consignes ---
        
        System.out.println(" --- Test films par Nombre d'oscars ---");
        for (Film f : filmRepo.filmsParNbOscars()) {
            System.out.println(f.getTitre() + " : " + f.getNbOscars() + " Oscars. ");
        }
        
        System.out.println(" --- Test films multi-realisateurs ---");
        for (Film f : filmRepo.filmsMultiRealisateurs()) {
            System.out.println(f.getTitre());
        }
        
        System.out.println(" --- Test tri Realisateurs par Nombre de films ---");
        for (Realisateur r : realisateurRepo.triParNbFilms()) {
            System.out.println(r.getNom());
        }
    }
}
