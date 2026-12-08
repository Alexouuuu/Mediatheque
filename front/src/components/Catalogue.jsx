import { useEffect, useState } from 'react'
import { api } from '../api'
import Rayons from './Rayons'
import ListeFilms from './ListeFilms'
import Fiche from './Fiche'

// Pour chaque type de filtre, la route du back à appeler.
function chargerFilms(source) {
  switch (source.type) {
    case 'mediatheque': return api.filmsDeMediatheque(source.id)
    case 'genre': return api.filmsDuGenre(source.id)
    case 'realisateur': return api.filmsDuRealisateur(source.id)
    case 'acteur': return api.filmsDeLActeur(source.id)
    case 'oscars': return api.palmaresOscars()
    case 'multi': return api.filmsMultiRealisateurs()
    default: return api.tousLesFilms()
  }
}

function sousTitre(source, nb) {
  const films = nb === 0 ? 'aucun film' : nb === 1 ? '1 film' : `${nb} films`
  switch (source.type) {
    case 'mediatheque': return `${films} dans cette médiathèque`
    case 'genre': return `${films} classés dans ce genre`
    case 'realisateur': return `${films} réalisés par cette personne`
    case 'acteur': return `${films} avec cet acteur ou cette actrice`
    case 'oscars': return 'Classés du plus récompensé au moins récompensé. À égalité, le plus récent passe devant.'
    case 'multi': return `${films} signés par au moins deux réalisateurs`
    default: return `${films} dans l’ensemble du réseau`
  }
}

// Met en minuscules et retire les accents, pour que « amelie » trouve « Amélie ».
function normaliser(texte) {
  return texte.normalize('NFD').replace(/\p{Diacritic}/gu, '').toLowerCase()
}

// Le texte dans lequel on cherche : titre, réalisateurs et acteurs du film.
function texteDuFilm(f) {
  const personnes = [...(f.realisateurs ?? []), ...(f.acteurs ?? [])].map((p) => `${p.prenom} ${p.nom}`)
  return normaliser([f.titre, ...personnes].join(' '))
}

// La page catalogue : les filtres à gauche, le tableau des films, la fiche du film choisi.
export default function Catalogue({ mediatheques, genres, classement, champions, source, onChoisir }) {
  const [films, setFilms] = useState([])
  const [filmId, setFilmId] = useState(null)
  const [erreur, setErreur] = useState(null)
  const [recherche, setRecherche] = useState('')
  const [sourcePrecedente, setSourcePrecedente] = useState(source)

  // Quand on change de filtre, on vide la recherche.
  if (source !== sourcePrecedente) {
    setSourcePrecedente(source)
    setRecherche('')
  }

  // Le rang est calculé avant la recherche, pour que le palmarès garde les vrais rangs.
  const mots = normaliser(recherche).split(/\s+/).filter(Boolean)
  const filmsAffiches = films
    .map((f, i) => ({ ...f, rang: i + 1 }))
    .filter((f) => {
      const texte = texteDuFilm(f)
      return mots.every((mot) => texte.includes(mot))
    })

  useEffect(() => {
    let annule = false
    chargerFilms(source)
      .then((f) => {
        if (annule) return
        setFilms(f)
        setErreur(null)
      })
      .catch(() => !annule && setErreur('Le serveur ne répond pas. Lancez le back sur le port 8080, puis rechargez la page.'))
    return () => {
      annule = true
    }
  }, [source])

  return (
    <div className="page-catalogue">
      <Rayons
        mediatheques={mediatheques}
        genres={genres}
        classement={classement}
        champions={champions}
        source={source}
        onChoisir={onChoisir}
      />
      <main className="contenu">
        {erreur ? (
          <p className="erreur" role="alert">{erreur}</p>
        ) : (
          <>
            <div className="intitule">
              <h1>{source.titre}</h1>
              <p>{sousTitre(source, films.length)}</p>
            </div>
            <div className="recherche">
              <label htmlFor="recherche">Rechercher un film, un réalisateur ou un acteur</label>
              <div className="recherche-champ">
                <input
                  id="recherche"
                  type="search"
                  value={recherche}
                  onChange={(e) => setRecherche(e.target.value)}
                  placeholder="Ex. : Nolan, Titanic, DiCaprio"
                  autoComplete="off"
                />
                {mots.length > 0 && (
                  <span className="recherche-compte" aria-live="polite">
                    {filmsAffiches.length} sur {films.length}
                  </span>
                )}
              </div>
            </div>
            <div className="catalogue">
              <ListeFilms
                films={filmsAffiches}
                recherche={mots.length > 0}
                palmares={source.type === 'oscars'}
                selectionId={filmId}
                onSelect={setFilmId}
              />
              <Fiche filmId={filmId} onChoisir={onChoisir} />
            </div>
          </>
        )}
      </main>
    </div>
  )
}
