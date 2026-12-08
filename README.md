# TP JPA : films des médiathèques

Application web qui présente les films d'un réseau de médiathèques.
Back : Spring Boot + JPA + MySQL. Front : React (Vite).
Le diagramme de classes est dans `docs/`.

## Lancer le projet

1. Démarrer MySQL (XAMPP). La base `tp_jpa` est créée automatiquement.
2. Lancer le back depuis IntelliJ (`MediathequeApplication`), sur le port 8080.
   Le `DataLoader` remplit la base au démarrage : 3 médiathèques, 40 films, 10 genres, 34 réalisateurs, 68 acteurs.
   Les affiches sont des liens vers les images de Wikipédia : il faut une connexion internet pour les voir
   (sinon, un aplat de couleur avec le titre les remplace).
3. Lancer le front :
   ```
   cd front
   npm install
   npm run dev
   ```
   puis ouvrir http://localhost:5173

## Routes de l'API

| Fonctionnalité | URL | Requête JPQL utilisée |
|---|---|---|
| Liste des médiathèques | `GET /api/mediatheques` | `findAll` |
| Films d'une médiathèque | `GET /api/mediatheques/{idMediatheque}/films` | `FilmRepo.findByMediatheque` |
| Liste des genres | `GET /api/genres` | `findAll` |
| Films d'un genre | `GET /api/films/genre/{codeGenre}` | `FilmRepo.findByGenre` (JOIN) |
| Classement des réalisateurs | `GET /api/realisateurs/classement` | `RealisateurRepo.triParNbFilms` (SIZE) |
| Réalisateur(s) avec le plus de films | `GET /api/realisateurs/plus-de-films` | `triParNbFilms`, puis ex aequo gérés dans le service |
| Films d'un réalisateur | `GET /api/films/realisateur/{idRealisateur}` | `FilmRepo.findByRealisateur` (JOIN) |
| Tous les films | `GET /api/films` | `findAll` |
| Un film | `GET /api/films/{idFilm}` | `findById` (404 s'il n'existe pas) |
| Acteurs d'un film | `GET /api/films/{idFilm}/acteurs` | `ActeurRepo.findByIdFilm` (JOIN) |
| Films multi-réalisateurs | `GET /api/films/multi-realisateurs` | `FilmRepo.filmsMultiRealisateurs` (SIZE > 1) |
| Films les plus oscarisés | `GET /api/films/oscars` | `FilmRepo.filmsParNbOscars` (ORDER BY) |
| Films d'un acteur (bonus) | `GET /api/acteurs/{codeActeur}/films` | `FilmRepo.findByActeur` (JOIN) |

## Choix de conception

- **Mediatheque 1—n Film** : un film appartient à une seule médiathèque (simplification).
- **Film est le côté propriétaire** des trois `@ManyToMany` (tables `film_genre`, `film_acteur`, `film_realisateur`). Les listes côté `mappedBy` ont `@JsonIgnore` pour éviter une boucle infinie dans le JSON.
- **`Integer` plutôt que `int`** : `null` veut dire « inconnu » (les oscars d'Intouchables, par exemple).
- **Filtres par identifiant** plutôt que par nom : deux réalisateurs s'appellent Wachowski.
- **Ex aequo** : le palmarès des oscars départage par année (le plus récent d'abord) ; pour le réalisateur le plus présent, on renvoie tous ceux qui ont le meilleur score.

## Interface

- **Accueil** (`#/`) : le film le plus oscarisé en grand, puis des rangées d'affiches qui défilent :
  le top 10 des oscars, les films de chaque médiathèque, les films réalisés à plusieurs, les réalisateurs,
  et une rangée par genre. Un clic sur une affiche ouvre la fiche du film.
- **Catalogue** (`#/catalogue`) : les filtres à gauche, les films dans un tableau, la fiche du film choisi.
  Cliquer sur un genre, un réalisateur ou un acteur dans une fiche ouvre le catalogue filtré.

Thème sombre, une seule police (Public Sans) et un seul accent vert.
