package fr.mmi.mediatheque.config;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import fr.mmi.mediatheque.entity.*;
import fr.mmi.mediatheque.repository.*;

/*
 * Jeu de données chargé au démarrage (ddl-auto=create vide la base à chaque lancement).
 * Ordre de sauvegarde : d'abord ce qui est pointé (médiathèques, genres, réalisateurs, acteurs),
 * puis les films, une fois toutes leurs relations ajoutées côté Film (le côté propriétaire).
 * Les affiches sont des liens vers les images de Wikipédia : il faut internet pour les voir.
 */
@Component 
public class DataLoader implements CommandLineRunner{
    
    private final MediathequeRepo mediathequeRepo;
    private final ActeurRepo acteurRepo;
    private final FilmRepo filmRepo;
    private final GenreRepo genreRepo;
    private final RealisateurRepo realisateurRepo;
    
    private final List<Film> films = new ArrayList<>();
    
    public DataLoader(MediathequeRepo mediathequeRepo, ActeurRepo acteurRepo, FilmRepo filmRepo, GenreRepo genreRepo, RealisateurRepo realisateurRepo) {
        this.mediathequeRepo = mediathequeRepo;
        this.acteurRepo = acteurRepo;
        this.filmRepo = filmRepo;
        this.genreRepo = genreRepo;
        this.realisateurRepo = realisateurRepo;
    }
    
    @Override 
    public void run(String... args) {
        
        //  --- Médiathèques ---
        Mediatheque paris = mediatheque("Médiathèque de Paris", "Paris");
        Mediatheque marseille = mediatheque("Médiathèque de Marseille", "Marseille");
        Mediatheque toulouse = mediatheque("Médiathèque de Toulouse", "Toulouse");
        
        //  --- Genres ---
        Genre drame = genre("Drame");
        Genre action = genre("Action");
        Genre romance = genre("Romance");
        Genre scienceFiction = genre("Science-Fiction");
        Genre thriller = genre("Thriller");
        Genre comedie = genre("Comédie");
        Genre aventure = genre("Aventure");
        Genre fantastique = genre("Fantastique");
        Genre western = genre("Western");
        Genre animation = genre("Animation");
        
        //  --- Réalisateurs ---
        Realisateur jamesCameron = realisateur("James", "Cameron", "Canada");
        Realisateur davidFincher = realisateur("David", "Fincher", "États-Unis");
        Realisateur lanaWachowski = realisateur("Lana", "Wachowski", "États-Unis");
        Realisateur lillyWachowski = realisateur("Lilly", "Wachowski", "États-Unis");
        Realisateur christopherNolan = realisateur("Christopher", "Nolan", "Grande-Bretagne");
        Realisateur olivierNakache = realisateur("Olivier", "Nakache", "France");
        Realisateur ericToledano = realisateur("Éric", "Toledano", "France");
        Realisateur jeanPierreJeunet = realisateur("Jean-Pierre", "Jeunet", "France");
        Realisateur peterJackson = realisateur("Peter", "Jackson", "Nouvelle-Zélande");
        Realisateur williamWyler = realisateur("William", "Wyler", "États-Unis");
        Realisateur ridleyScott = realisateur("Ridley", "Scott", "Grande-Bretagne");
        Realisateur toddPhillips = realisateur("Todd", "Phillips", "États-Unis");
        Realisateur bongJoonHo = realisateur("Joon-ho", "Bong", "Corée du Sud");
        Realisateur damienChazelle = realisateur("Damien", "Chazelle", "États-Unis");
        Realisateur quentinTarantino = realisateur("Quentin", "Tarantino", "États-Unis");
        Realisateur martinScorsese = realisateur("Martin", "Scorsese", "États-Unis");
        Realisateur alejandroInarritu = realisateur("Alejandro", "González Iñárritu", "Mexique");
        Realisateur georgeMiller = realisateur("George", "Miller", "Australie");
        Realisateur anthonyRusso = realisateur("Anthony", "Russo", "États-Unis");
        Realisateur joeRusso = realisateur("Joe", "Russo", "États-Unis");
        Realisateur danielKwan = realisateur("Daniel", "Kwan", "États-Unis");
        Realisateur danielScheinert = realisateur("Daniel", "Scheinert", "États-Unis");
        Realisateur sergioLeone = realisateur("Sergio", "Leone", "Italie");
        Realisateur hayaoMiyazaki = realisateur("Hayao", "Miyazaki", "Japon");
        Realisateur leeUnkrich = realisateur("Lee", "Unkrich", "États-Unis");
        Realisateur adrianMolina = realisateur("Adrian", "Molina", "États-Unis");
        Realisateur denisVilleneuve = realisateur("Denis", "Villeneuve", "Canada");
        Realisateur francisFordCoppola = realisateur("Francis Ford", "Coppola", "États-Unis");
        Realisateur robertZemeckis = realisateur("Robert", "Zemeckis", "États-Unis");
        Realisateur michelHazanavicius = realisateur("Michel", "Hazanavicius", "France");
        Realisateur alainChabat = realisateur("Alain", "Chabat", "France");
        Realisateur francisVeber = realisateur("Francis", "Veber", "France");
        Realisateur frankDarabont = realisateur("Frank", "Darabont", "États-Unis");
        Realisateur stevenSpielberg = realisateur("Steven", "Spielberg", "États-Unis");
        
        // --- Acteurs (âge en 2026, null si l'acteur est décédé) ---
        Acteur leoDicaprio = acteur("Leonardo", "DiCaprio", 52, "Homme", "États-Unis", "Studio A");
        Acteur kateWinslet = acteur("Kate", "Winslet", 51, "Femme", "Grande-Bretagne", "Studio A");
        Acteur samWorthington = acteur("Sam", "Worthington", 50, "Homme", "Australie", "Studio B");
        Acteur zoeSaldana = acteur("Zoe", "Saldana", 48, "Femme", "États-Unis", "Studio B");
        Acteur arnoldSchwarzenegger = acteur("Arnold", "Schwarzenegger", 79, "Homme", "États-Unis", "Studio C");
        Acteur lindaHamilton = acteur("Linda", "Hamilton", 70, "Femme", "États-Unis", "Studio C");
        Acteur bradPitt = acteur("Brad", "Pitt", 62, "Homme", "États-Unis", "Studio D");
        Acteur edwardNorton = acteur("Edward", "Norton", 57, "Homme", "États-Unis", "Studio D");
        Acteur keanuReeves = acteur("Keanu", "Reeves", 62, "Homme", "Canada", "Studio A");
        Acteur carrieanneMoss = acteur("Carrie-Anne", "Moss", 59, "Femme", "Canada", "Studio B");
        Acteur marionCotillard = acteur("Marion", "Cotillard", 51, "Femme", "France", "Studio C");
        Acteur omarSy = acteur("Omar", "Sy", 48, "Homme", "France", "Studio D");
        Acteur francoisCluzet = acteur("François", "Cluzet", 71, "Homme", "France", "Studio D");
        Acteur audreyTautou = acteur("Audrey", "Tautou", 50, "Femme", "France", "Studio A");
        Acteur mathieuKassovitz = acteur("Mathieu", "Kassovitz", 59, "Homme", "France", "Studio A");
        Acteur matthewMcConaughey = acteur("Matthew", "McConaughey", 57, "Homme", "États-Unis", "Studio B");
        Acteur anneHathaway = acteur("Anne", "Hathaway", 44, "Femme", "États-Unis", "Studio B");
        Acteur christianBale = acteur("Christian", "Bale", 52, "Homme", "Grande-Bretagne", "Studio C");
        Acteur heathLedger = acteur("Heath", "Ledger", null, "Homme", "Australie", "Studio C");
        Acteur elijahWood = acteur("Elijah", "Wood", 45, "Homme", "États-Unis", "Studio D");
        Acteur viggoMortensen = acteur("Viggo", "Mortensen", 68, "Homme", "États-Unis", "Studio D");
        Acteur charltonHeston = acteur("Charlton", "Heston", null, "Homme", "États-Unis", "Studio A");
        Acteur russellCrowe = acteur("Russell", "Crowe", 62, "Homme", "Nouvelle-Zélande", "Studio A");
        Acteur joaquinPhoenix = acteur("Joaquin", "Phoenix", 52, "Homme", "États-Unis", "Studio B");
        Acteur songKangHo = acteur("Kang-ho", "Song", 59, "Homme", "Corée du Sud", "Studio B");
        Acteur ryanGosling = acteur("Ryan", "Gosling", 46, "Homme", "Canada", "Studio C");
        Acteur emmaStone = acteur("Emma", "Stone", 38, "Femme", "États-Unis", "Studio C");
        Acteur milesTeller = acteur("Miles", "Teller", 39, "Homme", "États-Unis", "Studio D");
        Acteur jkSimmons = acteur("J. K.", "Simmons", 71, "Homme", "États-Unis", "Studio D");
        Acteur johnTravolta = acteur("John", "Travolta", 72, "Homme", "États-Unis", "Studio A");
        Acteur umaThurman = acteur("Uma", "Thurman", 56, "Femme", "États-Unis", "Studio A");
        Acteur samuelJackson = acteur("Samuel L.", "Jackson", 78, "Homme", "États-Unis", "Studio B");
        Acteur jamieFoxx = acteur("Jamie", "Foxx", 59, "Homme", "États-Unis", "Studio B");
        Acteur christophWaltz = acteur("Christoph", "Waltz", 70, "Homme", "Autriche", "Studio C");
        Acteur margotRobbie = acteur("Margot", "Robbie", 36, "Femme", "Australie", "Studio C");
        Acteur markRuffalo = acteur("Mark", "Ruffalo", 59, "Homme", "États-Unis", "Studio D");
        Acteur mattDamon = acteur("Matt", "Damon", 56, "Homme", "États-Unis", "Studio D");
        Acteur tomHardy = acteur("Tom", "Hardy", 49, "Homme", "Grande-Bretagne", "Studio A");
        Acteur charlizeTheron = acteur("Charlize", "Theron", 51, "Femme", "Afrique du Sud", "Studio A");
        Acteur robertDowneyJr = acteur("Robert", "Downey Jr.", 61, "Homme", "États-Unis", "Studio B");
        Acteur scarlettJohansson = acteur("Scarlett", "Johansson", 42, "Femme", "États-Unis", "Studio B");
        Acteur michelleYeoh = acteur("Michelle", "Yeoh", 64, "Femme", "Malaisie", "Studio C");
        Acteur keHuyQuan = acteur("Ke Huy", "Quan", 55, "Homme", "États-Unis", "Studio C");
        Acteur cillianMurphy = acteur("Cillian", "Murphy", 50, "Homme", "Irlande", "Studio D");
        Acteur emilyBlunt = acteur("Emily", "Blunt", 43, "Femme", "Grande-Bretagne", "Studio D");
        Acteur lilyGladstone = acteur("Lily", "Gladstone", 40, "Femme", "États-Unis", "Studio A");
        Acteur clintEastwood = acteur("Clint", "Eastwood", 96, "Homme", "États-Unis", "Studio A");
        Acteur rumiHiiragi = acteur("Rumi", "Hiiragi", 39, "Femme", "Japon", "Studio B");
        Acteur anthonyGonzalez = acteur("Anthony", "Gonzalez", 22, "Homme", "États-Unis", "Studio B");
        Acteur gaelGarciaBernal = acteur("Gael", "García Bernal", 48, "Homme", "Mexique", "Studio C");
        Acteur timotheeChalamet = acteur("Timothée", "Chalamet", 31, "Homme", "États-Unis", "Studio C");
        Acteur zendaya = acteur("Zendaya", "Coleman", 30, "Femme", "États-Unis", "Studio D");
        Acteur marlonBrando = acteur("Marlon", "Brando", null, "Homme", "États-Unis", "Studio D");
        Acteur alPacino = acteur("Al", "Pacino", 86, "Homme", "États-Unis", "Studio A");
        Acteur tomHanks = acteur("Tom", "Hanks", 70, "Homme", "États-Unis", "Studio A");
        Acteur robinWright = acteur("Robin", "Wright", 60, "Femme", "États-Unis", "Studio B");
        Acteur jeanDujardin = acteur("Jean", "Dujardin", 54, "Homme", "France", "Studio B");
        Acteur bereniceBejo = acteur("Bérénice", "Bejo", 50, "Femme", "France", "Studio C");
        Acteur gerardDepardieu = acteur("Gérard", "Depardieu", 78, "Homme", "France", "Studio C");
        Acteur jamelDebbouze = acteur("Jamel", "Debbouze", 51, "Homme", "France", "Studio D");
        Acteur jacquesVilleret = acteur("Jacques", "Villeret", null, "Homme", "France", "Studio D");
        Acteur thierryLhermitte = acteur("Thierry", "Lhermitte", 74, "Homme", "France", "Studio A");
        Acteur timRobbins = acteur("Tim", "Robbins", 68, "Homme", "États-Unis", "Studio A");
        Acteur morganFreeman = acteur("Morgan", "Freeman", 89, "Homme", "États-Unis", "Studio B");
        Acteur sigourneyWeaver = acteur("Sigourney", "Weaver", 77, "Femme", "États-Unis", "Studio B");
        Acteur samNeill = acteur("Sam", "Neill", 79, "Homme", "Nouvelle-Zélande", "Studio C");
        Acteur lauraDern = acteur("Laura", "Dern", 59, "Femme", "États-Unis", "Studio C");
        
        // --- Films : film(titre, année, durée en minutes, nationalité, oscars, médiathèque, affiche) ---
        Film titanic = film("Titanic", 1997, 194, "États-Unis", 11, toulouse, "https://upload.wikimedia.org/wikipedia/en/1/18/Titanic_%281997_film%29_poster.png");
        lier(titanic, List.of(drame, romance), List.of(jamesCameron), List.of(leoDicaprio, kateWinslet));
        
        Film avatar = film("Avatar", 2009, 162, "États-Unis", 3, paris, "https://upload.wikimedia.org/wikipedia/en/d/d6/Avatar_%282009_film%29_poster.jpg");
        lier(avatar, List.of(scienceFiction, action), List.of(jamesCameron), List.of(samWorthington, zoeSaldana, sigourneyWeaver));
        
        Film terminator2 = film("Terminator 2", 1991, 137, "États-Unis", 4, marseille, "https://upload.wikimedia.org/wikipedia/en/5/5e/Terminator_2-Judgment_Day.png");
        lier(terminator2, List.of(action, scienceFiction), List.of(jamesCameron), List.of(arnoldSchwarzenegger, lindaHamilton));
        
        Film fightClub = film("Fight Club", 1999, 139, "États-Unis", 0, paris, "https://upload.wikimedia.org/wikipedia/en/f/fc/Fight_Club_poster.jpg");
        lier(fightClub, List.of(drame, thriller), List.of(davidFincher), List.of(bradPitt, edwardNorton));
        
        Film matrix = film("Matrix", 1999, 136, "États-Unis", 4, toulouse, "https://upload.wikimedia.org/wikipedia/en/d/db/The_Matrix.png");
        lier(matrix, List.of(action, scienceFiction), List.of(lanaWachowski, lillyWachowski), List.of(keanuReeves, carrieanneMoss));
        
        Film inception = film("Inception", 2010, 148, "États-Unis", 4, marseille, "https://upload.wikimedia.org/wikipedia/en/2/2e/Inception_%282010%29_theatrical_poster.jpg");
        lier(inception, List.of(scienceFiction, thriller), List.of(christopherNolan), List.of(leoDicaprio, marionCotillard));
        
        Film intouchables = film("Intouchables", 2011, 112, "France", null, paris, "https://upload.wikimedia.org/wikipedia/en/9/93/The_Intouchables.jpg");
        lier(intouchables, List.of(comedie, drame), List.of(olivierNakache, ericToledano), List.of(omarSy, francoisCluzet));
        
        Film amelie = film("Le Fabuleux Destin d'Amélie Poulain", 2001, 122, "France", 0, paris, "https://upload.wikimedia.org/wikipedia/en/5/53/Amelie_poster.jpg");
        lier(amelie, List.of(comedie, romance), List.of(jeanPierreJeunet), List.of(audreyTautou, mathieuKassovitz));
        
        Film interstellar = film("Interstellar", 2014, 169, "États-Unis", 1, toulouse, "https://upload.wikimedia.org/wikipedia/en/b/bc/Interstellar_film_poster.jpg");
        lier(interstellar, List.of(scienceFiction, drame), List.of(christopherNolan), List.of(matthewMcConaughey, anneHathaway));
        
        Film darkKnight = film("The Dark Knight", 2008, 152, "États-Unis", 2, marseille, "https://upload.wikimedia.org/wikipedia/en/1/1c/The_Dark_Knight_%282008_film%29.jpg");
        lier(darkKnight, List.of(action, thriller), List.of(christopherNolan), List.of(christianBale, heathLedger));
        
        Film retourDuRoi = film("Le Seigneur des anneaux : Le Retour du roi", 2003, 201, "Nouvelle-Zélande", 11, toulouse, "https://upload.wikimedia.org/wikipedia/en/4/48/Lord_Rings_Return_King.jpg");
        lier(retourDuRoi, List.of(fantastique, aventure), List.of(peterJackson), List.of(elijahWood, viggoMortensen));
        
        Film benHur = film("Ben-Hur", 1959, 212, "États-Unis", 11, marseille, "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/27/Ben_Hur_1959_film_Poster.jpg/500px-Ben_Hur_1959_film_Poster.jpg");
        lier(benHur, List.of(drame, aventure), List.of(williamWyler), List.of(charltonHeston));
        
        Film gladiator = film("Gladiator", 2000, 155, "États-Unis", 5, paris, "https://upload.wikimedia.org/wikipedia/en/f/fb/Gladiator_%282000_film_poster%29.png");
        lier(gladiator, List.of(action, drame), List.of(ridleyScott), List.of(russellCrowe, joaquinPhoenix));
        
        Film joker = film("Joker", 2019, 122, "États-Unis", 2, marseille, "https://upload.wikimedia.org/wikipedia/en/e/e1/Joker_%282019_film%29_poster.jpg");
        lier(joker, List.of(drame, thriller), List.of(toddPhillips), List.of(joaquinPhoenix));
        
        Film parasite = film("Parasite", 2019, 132, "Corée du Sud", 4, paris, "https://upload.wikimedia.org/wikipedia/en/5/53/Parasite_%282019_film%29.png");
        lier(parasite, List.of(thriller, comedie), List.of(bongJoonHo), List.of(songKangHo));
        
        Film laLaLand = film("La La Land", 2016, 128, "États-Unis", 6, toulouse, "https://upload.wikimedia.org/wikipedia/en/a/ab/La_La_Land_%28film%29.png");
        lier(laLaLand, List.of(romance, comedie), List.of(damienChazelle), List.of(ryanGosling, emmaStone, jkSimmons));
        
        Film whiplash = film("Whiplash", 2014, 106, "États-Unis", 3, paris, "https://upload.wikimedia.org/wikipedia/en/0/01/Whiplash_poster.jpg");
        lier(whiplash, List.of(drame), List.of(damienChazelle), List.of(milesTeller, jkSimmons));
        
        Film pulpFiction = film("Pulp Fiction", 1994, 154, "États-Unis", 1, marseille, "https://upload.wikimedia.org/wikipedia/en/3/3b/Pulp_Fiction_%281994%29_poster.jpg");
        lier(pulpFiction, List.of(thriller, comedie), List.of(quentinTarantino), List.of(johnTravolta, umaThurman, samuelJackson));
        
        Film django = film("Django Unchained", 2012, 165, "États-Unis", 2, toulouse, "https://upload.wikimedia.org/wikipedia/en/8/8b/Django_Unchained_Poster.jpg");
        lier(django, List.of(western, drame), List.of(quentinTarantino), List.of(jamieFoxx, leoDicaprio, christophWaltz, samuelJackson));
        
        Film loupDeWallStreet = film("Le Loup de Wall Street", 2013, 180, "États-Unis", 0, paris, "https://upload.wikimedia.org/wikipedia/en/d/d8/The_Wolf_of_Wall_Street_%282013%29.png");
        lier(loupDeWallStreet, List.of(comedie, drame), List.of(martinScorsese), List.of(leoDicaprio, margotRobbie));
        
        Film shutterIsland = film("Shutter Island", 2010, 138, "États-Unis", 0, marseille, "https://upload.wikimedia.org/wikipedia/en/7/76/Shutterislandposter.jpg");
        lier(shutterIsland, List.of(thriller), List.of(martinScorsese), List.of(leoDicaprio, markRuffalo));
        
        Film infiltres = film("Les Infiltrés", 2006, 151, "États-Unis", 4, toulouse, "https://upload.wikimedia.org/wikipedia/en/5/50/Departed234.jpg");
        lier(infiltres, List.of(thriller, drame), List.of(martinScorsese), List.of(leoDicaprio, mattDamon));
        
        Film revenant = film("The Revenant", 2015, 156, "États-Unis", 3, marseille, "https://upload.wikimedia.org/wikipedia/en/b/b6/The_Revenant_2015_film_poster.jpg");
        lier(revenant, List.of(aventure, drame), List.of(alejandroInarritu), List.of(leoDicaprio, tomHardy));
        
        Film madMax = film("Mad Max: Fury Road", 2015, 120, "Australie", 6, paris, "https://upload.wikimedia.org/wikipedia/en/6/6e/Mad_Max_Fury_Road.jpg");
        lier(madMax, List.of(action, scienceFiction), List.of(georgeMiller), List.of(tomHardy, charlizeTheron));
        
        Film endgame = film("Avengers: Endgame", 2019, 181, "États-Unis", 0, toulouse, "https://upload.wikimedia.org/wikipedia/en/0/0d/Avengers_Endgame_poster.jpg");
        lier(endgame, List.of(action, scienceFiction), List.of(anthonyRusso, joeRusso), List.of(robertDowneyJr, scarlettJohansson, markRuffalo));
        
        Film everything = film("Everything Everywhere All at Once", 2022, 139, "États-Unis", 7, marseille, "https://upload.wikimedia.org/wikipedia/en/1/1e/Everything_Everywhere_All_at_Once.jpg");
        lier(everything, List.of(scienceFiction, comedie), List.of(danielKwan, danielScheinert), List.of(michelleYeoh, keHuyQuan));
        
        Film oppenheimer = film("Oppenheimer", 2023, 180, "États-Unis", 7, paris, "https://upload.wikimedia.org/wikipedia/en/4/4a/Oppenheimer_%28film%29.jpg");
        lier(oppenheimer, List.of(drame), List.of(christopherNolan), List.of(cillianMurphy, emilyBlunt));
        
        Film killersFlowerMoon = film("Killers of the Flower Moon", 2023, 206, "États-Unis", 0, toulouse, "https://upload.wikimedia.org/wikipedia/en/8/88/Killers_of_the_Flower_Moon_film_poster.jpg");
        lier(killersFlowerMoon, List.of(western, drame), List.of(martinScorsese), List.of(leoDicaprio, lilyGladstone));
        
        Film bonBruteTruand = film("Le Bon, la Brute et le Truand", 1966, 178, "Italie", 0, marseille, "https://upload.wikimedia.org/wikipedia/en/4/45/Good_the_bad_and_the_ugly_poster.jpg");
        lier(bonBruteTruand, List.of(western, aventure), List.of(sergioLeone), List.of(clintEastwood));
        
        Film chihiro = film("Le Voyage de Chihiro", 2001, 125, "Japon", 1, paris, "https://upload.wikimedia.org/wikipedia/en/d/db/Spirited_Away_Japanese_poster.png");
        lier(chihiro, List.of(animation, fantastique), List.of(hayaoMiyazaki), List.of(rumiHiiragi));
        
        Film coco = film("Coco", 2017, 105, "États-Unis", 2, toulouse, "https://upload.wikimedia.org/wikipedia/en/9/98/Coco_%282017_film%29_poster.jpg");
        lier(coco, List.of(animation, aventure), List.of(leeUnkrich, adrianMolina), List.of(anthonyGonzalez, gaelGarciaBernal));
        
        Film dune = film("Dune", 2021, 155, "États-Unis", 6, marseille, "https://upload.wikimedia.org/wikipedia/en/8/8e/Dune_%282021_film%29.jpg");
        lier(dune, List.of(scienceFiction, aventure), List.of(denisVilleneuve), List.of(timotheeChalamet, zendaya));
        
        Film parrain = film("Le Parrain", 1972, 175, "États-Unis", 3, paris, "https://upload.wikimedia.org/wikipedia/en/1/1c/Godfather_ver1.jpg");
        lier(parrain, List.of(drame, thriller), List.of(francisFordCoppola), List.of(marlonBrando, alPacino));
        
        Film forrestGump = film("Forrest Gump", 1994, 142, "États-Unis", 6, toulouse, "https://upload.wikimedia.org/wikipedia/en/6/67/Forrest_Gump_poster.jpg");
        lier(forrestGump, List.of(drame, comedie), List.of(robertZemeckis), List.of(tomHanks, robinWright));
        
        Film theArtist = film("The Artist", 2011, 100, "France", 5, paris, "https://upload.wikimedia.org/wikipedia/en/a/a4/The_Artist_Poster.jpg");
        lier(theArtist, List.of(comedie, romance), List.of(michelHazanavicius), List.of(jeanDujardin, bereniceBejo));
        
        Film missionCleopatre = film("Astérix & Obélix : Mission Cléopâtre", 2002, 107, "France", 0, marseille, "https://upload.wikimedia.org/wikipedia/en/1/18/Mission_cleopatre_affiche.jpg");
        lier(missionCleopatre, List.of(comedie, aventure), List.of(alainChabat), List.of(gerardDepardieu, jamelDebbouze, alainChabatActeur()));
        
        Film dinerDeCons = film("Le Dîner de cons", 1998, 80, "France", 0, toulouse, "https://upload.wikimedia.org/wikipedia/en/2/25/Le_d%C3%AEner_de_cons_%28Poster%29.jpg");
        lier(dinerDeCons, List.of(comedie), List.of(francisVeber), List.of(jacquesVilleret, thierryLhermitte));
        
        Film evades = film("Les Évadés", 1994, 142, "États-Unis", 0, paris, "https://upload.wikimedia.org/wikipedia/en/8/81/ShawshankRedemptionMoviePoster.jpg");
        lier(evades, List.of(drame), List.of(frankDarabont), List.of(timRobbins, morganFreeman));
        
        Film alien = film("Alien", 1979, 117, "États-Unis", 1, marseille, "https://upload.wikimedia.org/wikipedia/en/c/c3/Alien_movie_poster.jpg");
        lier(alien, List.of(scienceFiction, thriller), List.of(ridleyScott), List.of(sigourneyWeaver));
        
        Film jurassicPark = film("Jurassic Park", 1993, 127, "États-Unis", 3, toulouse, "https://upload.wikimedia.org/wikipedia/en/e/e7/Jurassic_Park_poster.jpg");
        lier(jurassicPark, List.of(aventure, scienceFiction), List.of(stevenSpielberg), List.of(samNeill, lauraDern));
        
        // Les films en dernier : leurs relations sont toutes ajoutées, on peut "prendre la photo"
        filmRepo.saveAll(films);
        
        // --- Tests pour respecter les consignes (simulations) ---
        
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
    
    // ---------- Petites méthodes pour éviter de répéter les setters ----------
    
    private Mediatheque mediatheque(String nom, String ville) {
        Mediatheque m = new Mediatheque();
        m.setNom(nom);
        m.setVille(ville);
        return mediathequeRepo.save(m);
    }
    
    private Genre genre(String libelle) {
        Genre g = new Genre();
        g.setLibelle(libelle);
        return genreRepo.save(g);
    }
    
    private Realisateur realisateur(String prenom, String nom, String nationalite) {
        Realisateur r = new Realisateur();
        r.setPrenom(prenom);
        r.setNom(nom);
        r.setNationalite(nationalite);
        r.setEmail(email(prenom, nom));
        return realisateurRepo.save(r);
    }
    
    private Acteur acteur(String prenom, String nom, Integer age, String sexe, String nationalite, String maisonEdition) {
        Acteur a = new Acteur();
        a.setPrenom(prenom);
        a.setNom(nom);
        a.setAge(age);
        a.setSexe(sexe);
        a.setNationalite(nationalite);
        a.setEmail(email(prenom, nom));
        a.setMaisonEdition(maisonEdition);
        return acteurRepo.save(a);
    }
    
    // Alain Chabat réalise Mission Cléopâtre et y joue aussi (César) : il est à la fois réalisateur et acteur
    private Acteur alainChabatActeur() {
        return acteur("Alain", "Chabat", 68, "Homme", "France", "Studio D");
    }
    
    // Le film n'est pas sauvegardé ici : on le garde dans la liste "films", sauvegardée à la fin
    private Film film(String titre, int annee, Integer duree, String nationalite, Integer nbOscars, Mediatheque mediatheque, String affiche) {
        Film f = new Film();
        f.setTitre(titre);
        f.setAnneeSortie(annee);
        f.setDuree(duree);
        f.setNationalite(nationalite);
        f.setNbOscars(nbOscars);
        f.setMediatheque(mediatheque);
        f.setAffiche(affiche);
        films.add(f);
        return f;
    }
    
    // Les relations sont ajoutées côté Film, le côté propriétaire (sinon Hibernate ne les enregistre pas)
    private void lier(Film f, List<Genre> genres, List<Realisateur> realisateurs, List<Acteur> acteurs) {
        f.getGenres().addAll(genres);
        f.getRealisateurs().addAll(realisateurs);
        f.getActeurs().addAll(acteurs);
    }
    
    // prenom.nom@example.com, sans accents ni espaces
    private String email(String prenom, String nom) {
        String brut = (prenom + "." + nom).toLowerCase().replace(" ", "");
        String sansAccents = Normalizer.normalize(brut, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return sansAccents.replaceAll("[^a-z.\\-]", "") + "@example.com";
    }
}
