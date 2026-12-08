import { useRef } from 'react'
import Affiche from './Affiche'

// Une rangée horizontale de films, comme sur les plateformes de streaming.
// "classement" : ajoute le nombre d'oscars sous chaque affiche (pour le top des oscars).
export default function Rangee({ titre, films, classement = false, onOuvrir, onToutVoir }) {
  const piste = useRef(null)

  if (films.length === 0) return null

  function defiler(sens) {
    const el = piste.current
    el.scrollBy({ left: sens * el.clientWidth * 0.8, behavior: 'smooth' })
  }

  return (
    <section className="rangee">
      <div className="rangee-tete">
        <h2>{titre}</h2>
        {onToutVoir && (
          <button className="tout-voir" onClick={onToutVoir}>
            Tout voir
          </button>
        )}
        <div className="fleches">
          <button aria-label={`Films précédents : ${titre}`} onClick={() => defiler(-1)}>‹</button>
          <button aria-label={`Films suivants : ${titre}`} onClick={() => defiler(1)}>›</button>
        </div>
      </div>
      <ol ref={piste} className="piste">
        {films.map((f) => (
          <li key={f.id}>
            <button className="carte" onClick={() => onOuvrir(f.id)}>
              <Affiche film={f} />
              <span className="carte-titre">{f.titre}</span>
              <span className="carte-info">
                {f.anneeSortie}
                {classement && f.nbOscars != null && `, ${f.nbOscars} oscars`}
              </span>
            </button>
          </li>
        ))}
      </ol>
    </section>
  )
}
