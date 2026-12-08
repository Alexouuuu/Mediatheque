// Tous les appels au back Spring Boot.
// Une fonction par route du back : c'est la liste des URL qu'on a définies à l'étape 8.
const BASE = 'http://localhost:8080/api'

async function get(chemin) {
  const reponse = await fetch(BASE + chemin)
  // fetch ne lève pas d'erreur sur une 404 ou une 500 : il faut tester response.ok
  if (!reponse.ok) {
    throw new Error(`Le serveur a répondu ${reponse.status} pour ${chemin}`)
  }
  return reponse.json()
}

export const api = {
  mediatheques: () => get('/mediatheques'),                            // n°8
  filmsDeMediatheque: (id) => get(`/mediatheques/${id}/films`),         // n°1
  genres: () => get('/genres'),                                         // n°9
  filmsDuGenre: (code) => get(`/films/genre/${code}`),                  // n°2
  classementRealisateurs: () => get('/realisateurs/classement'),        // classement complet
  realisateursPlusDeFilms: () => get('/realisateurs/plus-de-films'),   // n°7 (ex aequo inclus)
  filmsDuRealisateur: (id) => get(`/films/realisateur/${id}`),          // n°3
  tousLesFilms: () => get('/films'),                                    // n°11
  film: (id) => get(`/films/${id}`),                                    // n°12
  acteursDuFilm: (id) => get(`/films/${id}/acteurs`),                   // n°4
  filmsDeLActeur: (code) => get(`/acteurs/${code}/films`),              // bonus
  filmsMultiRealisateurs: () => get('/films/multi-realisateurs'),       // n°5
  palmaresOscars: () => get('/films/oscars'),                           // n°6
}
