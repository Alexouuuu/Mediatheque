import { useEffect, useState } from 'react'
import { api } from '../api'
import { formatDuree, nomsRealisateurs } from '../genres'
import Affiche from './Affiche'
import Rangee from './Rangee'

// La page d'accueil : le film le plus oscarisé en grand, puis des rangées de films.
// Chaque rangée utilise une route du back.
export default function Accueil({ mediatheques, genres, classement, champions, onOuvrir, onToutVoir }) {
  const [palmares, setPalmares] = useState([])
  const [multi, setMulti] = useState([])
  const [parMediatheque, setParMediatheque] = useState({})
  const [parGenre, setParGenre] = useState({})

  useEffect(() => {
    api.palmaresOscars().then(setPalmares).catch(() => {})
    api.filmsMultiRealisateurs().then(setMulti).catch(() => {})
  }, [])

  useEffect(() => {
    Promise.all(mediatheques.map((m) => api.filmsDeMediatheque(m.id)))
      .then((listes) => setParMediatheque(Object.fromEntries(mediatheques.map((m, i) => [m.id, listes[i]]))))
      .catch(() => {})
  }, [mediatheques])

  useEffect(() => {
    Promise.all(genres.map((g) => api.filmsDuGenre(g.code)))
      .then((listes) => setParGenre(Object.fromEntries(genres.map((g, i) => [g.code, listes[i]]))))
      .catch(() => {})
  }, [genres])

  const vedette = palmares[0]

  return (
    <div className="accueil">
      {vedette && (
        <section className="vedette">
          <div className="vedette-contenu">
            <p className="vedette-surtitre">
              Le film le plus oscarisé du réseau, avec {vedette.nbOscars} oscars
            </p>
            {/* espace insécable avant les deux-points, pour qu'ils ne commencent jamais une ligne */}
            <h1>{vedette.titre.replaceAll(' :', '\u00a0:')}</h1>
            <ul className="vedette-infos">
              <li>{vedette.anneeSortie}</li>
              <li>{formatDuree(vedette.duree)}</li>
              <li>{vedette.genres.map((g) => g.libelle).join(', ')}</li>
            </ul>
            <p className="vedette-texte">
              Réalisé par {nomsRealisateurs(vedette)}, avec{' '}
              {vedette.acteurs.map((a) => `${a.prenom} ${a.nom}`).join(', ')}.
              Disponible à la {vedette.mediatheque?.nom ?? 'médiathèque'}.
            </p>
            <div className="vedette-actions">
              <button className="bouton bouton-principal" onClick={() => onOuvrir(vedette.id)}>
                Voir la fiche
              </button>
              <button
                className="bouton"
                onClick={() => onToutVoir({ type: 'oscars', id: null, titre: 'Les plus oscarisés' })}
              >
                Voir tout le palmarès
              </button>
            </div>
          </div>
          <Affiche film={vedette} className="vedette-affiche" />
        </section>
      )}

      <div className="rangees">
        <Rangee
          titre="Les 10 films les plus oscarisés"
          films={palmares.slice(0, 10)}
          classement
          onOuvrir={onOuvrir}
          onToutVoir={() => onToutVoir({ type: 'oscars', id: null, titre: 'Les plus oscarisés' })}
        />

        {mediatheques.map((m) => (
          <Rangee
            key={`m${m.id}`}
            titre={`Disponibles à ${m.ville}`}
            films={parMediatheque[m.id] ?? []}
            onOuvrir={onOuvrir}
            onToutVoir={() => onToutVoir({ type: 'mediatheque', id: m.id, titre: m.nom })}
          />
        ))}

        <Rangee
          titre="Réalisés à plusieurs"
          films={multi}
          onOuvrir={onOuvrir}
          onToutVoir={() => onToutVoir({ type: 'multi', id: null, titre: 'Réalisés à plusieurs' })}
        />

        <section className="rangee">
          <div className="rangee-tete">
            <h2>Les réalisateurs du réseau</h2>
          </div>
          <ol className="piste piste-realisateurs">
            {classement.map((r) => (
              <li key={r.id}>
                <button
                  className="carte-real"
                  onClick={() =>
                    onToutVoir({ type: 'realisateur', id: r.id, titre: `${r.prenom} ${r.nom}` })
                  }
                >
                  <span className="carte-real-nombre">{r.nbFilms}</span>
                  <span className="carte-real-nom">
                    {r.prenom} {r.nom}
                  </span>
                  <span className="carte-real-info">
                    {r.nbFilms > 1 ? 'films' : 'film'}
                    {champions.has(r.id) && ', le plus présent'}
                  </span>
                </button>
              </li>
            ))}
          </ol>
        </section>

        {genres.map((g) => (
          <Rangee
            key={`g${g.code}`}
            titre={g.libelle}
            films={parGenre[g.code] ?? []}
            onOuvrir={onOuvrir}
            onToutVoir={() => onToutVoir({ type: 'genre', id: g.code, titre: g.libelle })}
          />
        ))}
      </div>
    </div>
  )
}
