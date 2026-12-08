import { useEffect, useRef, useState } from 'react'
import { api } from '../api'
import { couleurGenre, formatDuree, formatOscars } from '../genres'
import Affiche from './Affiche'

// La fiche d'un film : on recharge le film (route n°12) et ses acteurs (route n°4).
export default function Fiche({ filmId, onChoisir, avecAffiche = false }) {
  const [film, setFilm] = useState(null)
  const [acteurs, setActeurs] = useState([])
  const [erreur, setErreur] = useState(null)
  const ref = useRef(null)

  useEffect(() => {
    if (filmId == null) return
    let annule = false
    Promise.all([api.film(filmId), api.acteursDuFilm(filmId)])
      .then(([f, a]) => {
        if (annule) return
        setFilm(f)
        setActeurs(a)
        setErreur(null)
        // dans le catalogue, on fait défiler jusqu'à la fiche si elle est sous l'écran
        if (!avecAffiche) {
          const doux = !window.matchMedia('(prefers-reduced-motion: reduce)').matches
          requestAnimationFrame(() =>
            ref.current?.scrollIntoView({ block: 'nearest', behavior: doux ? 'smooth' : 'auto' }),
          )
        }
      })
      .catch((e) => !annule && setErreur(e.message))
    return () => {
      annule = true
    }
  }, [filmId, avecAffiche])

  if (filmId == null) {
    return (
      <article className="fiche fiche-vide">
        <p>Sélectionnez un film dans la liste pour voir sa fiche : réalisation, distribution, oscars.</p>
      </article>
    )
  }
  if (erreur) {
    return (
      <article className="fiche fiche-vide">
        <p>Impossible de charger ce film. {erreur}</p>
      </article>
    )
  }
  if (!film || film.id !== filmId) {
    return <article className="fiche fiche-vide" aria-busy="true" />
  }

  return (
    <article ref={ref} className={avecAffiche ? 'fiche fiche-large' : 'fiche'} aria-live="polite">
      {avecAffiche ? <Affiche film={film} className="fiche-affiche" /> : <Affiche film={film} className="fiche-vignette" />}
      <div className="fiche-texte">
      <h2>{film.titre}</h2>

      <div className="fiche-corps">
        <dl className="infos">
          <div>
            <dt>Sortie</dt>
            <dd>{film.anneeSortie ?? 'inconnue'}</dd>
          </div>
          <div>
            <dt>Durée</dt>
            <dd>{formatDuree(film.duree)}</dd>
          </div>
          <div>
            <dt>Nationalité</dt>
            <dd>{film.nationalite ?? 'inconnue'}</dd>
          </div>
          <div>
            <dt>Oscars</dt>
            <dd>{formatOscars(film.nbOscars)}</dd>
          </div>
          <div>
            <dt>Disponible à</dt>
            <dd>{film.mediatheque?.nom ?? 'aucune médiathèque'}</dd>
          </div>
        </dl>

        <div className="fiche-colonne">
          <h3>Genres</h3>
          <ul className="personnes">
            {film.genres.map((g) => (
              <li key={g.code}>
                <button
                  className="lien avec-repere"
                  onClick={() => onChoisir({ type: 'genre', id: g.code, titre: g.libelle })}
                >
                  <span className="repere" style={{ background: couleurGenre(g.libelle) }} />
                  {g.libelle}
                </button>
              </li>
            ))}
          </ul>

          <h3>{film.realisateurs.length > 1 ? 'Réalisation à plusieurs' : 'Réalisation'}</h3>
          <ul className="personnes">
            {film.realisateurs.map((r) => (
              <li key={r.id}>
                <button
                  className="lien"
                  onClick={() =>
                    onChoisir({ type: 'realisateur', id: r.id, titre: `${r.prenom} ${r.nom}` })
                  }
                >
                  {r.prenom} {r.nom}
                </button>
                <span className="detail">{r.nationalite}</span>
              </li>
            ))}
          </ul>

          <h3>Distribution</h3>
          <ul className="personnes">
            {acteurs.map((a) => (
              <li key={a.code}>
                <button
                  className="lien"
                  onClick={() =>
                    onChoisir({ type: 'acteur', id: a.code, titre: `${a.prenom} ${a.nom}` })
                  }
                >
                  {a.prenom} {a.nom}
                </button>
                <span className="detail">
                  {a.age != null ? `${a.age} ans, ` : ''}
                  {a.nationalite}
                </span>
              </li>
            ))}
          </ul>
        </div>
      </div>
      </div>
    </article>
  )
}
