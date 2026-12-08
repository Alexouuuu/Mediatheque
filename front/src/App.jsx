import { useEffect, useState } from 'react'
import { api } from './api'
import Accueil from './components/Accueil'
import Catalogue from './components/Catalogue'
import FilmModal from './components/FilmModal'

// Deux pages : l'accueil (#/) et le catalogue (#/catalogue). On lit la page dans l'adresse.
function pageCourante() {
  return window.location.hash === '#/catalogue' ? 'catalogue' : 'accueil'
}

export default function App() {
  const [page, setPage] = useState(pageCourante)
  const [mediatheques, setMediatheques] = useState([])
  const [genres, setGenres] = useState([])
  const [classement, setClassement] = useState([])
  const [champions, setChampions] = useState(new Set())
  const [source, setSource] = useState({ type: 'tout', id: null, titre: 'Tout le réseau' })
  const [filmOuvert, setFilmOuvert] = useState(null)
  const [erreur, setErreur] = useState(null)

  useEffect(() => {
    const suivre = () => setPage(pageCourante())
    window.addEventListener('hashchange', suivre)
    return () => window.removeEventListener('hashchange', suivre)
  }, [])

  // Les listes communes aux deux pages, chargées une seule fois.
  useEffect(() => {
    Promise.all([
      api.mediatheques(),
      api.genres(),
      api.classementRealisateurs(),
      api.realisateursPlusDeFilms(),
    ])
      .then(([m, g, c, p]) => {
        setMediatheques(m)
        setGenres(g)
        setClassement(c)
        setChampions(new Set(p.map((r) => r.id)))
      })
      .catch(() => setErreur('Le serveur ne répond pas. Lancez le back sur le port 8080, puis rechargez la page.'))
  }, [])

  // Choisir un filtre (genre, réalisateur, acteur...) ouvre le catalogue filtré.
  function voirDansLeCatalogue(nouvelleSource) {
    setFilmOuvert(null)
    setSource(nouvelleSource)
    window.location.hash = '#/catalogue'
    window.scrollTo(0, 0)
  }

  return (
    <>
      <header className="entete">
        <a className="marque" href="#/">Films des médiathèques</a>
        <nav aria-label="Pages">
          <a href="#/" aria-current={page === 'accueil' ? 'page' : undefined}>Accueil</a>
          <a href="#/catalogue" aria-current={page === 'catalogue' ? 'page' : undefined}>Catalogue</a>
        </nav>
      </header>

      {erreur ? (
        <p className="erreur erreur-page" role="alert">{erreur}</p>
      ) : page === 'accueil' ? (
        <Accueil
          mediatheques={mediatheques}
          genres={genres}
          classement={classement}
          champions={champions}
          onOuvrir={setFilmOuvert}
          onToutVoir={voirDansLeCatalogue}
        />
      ) : (
        <Catalogue
          mediatheques={mediatheques}
          genres={genres}
          classement={classement}
          champions={champions}
          source={source}
          onChoisir={setSource}
        />
      )}

      <FilmModal
        filmId={filmOuvert}
        onFermer={() => setFilmOuvert(null)}
        onChoisir={voirDansLeCatalogue}
      />
    </>
  )
}
