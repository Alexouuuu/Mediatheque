import { useState } from 'react'
import { couleurGenre } from '../genres'

// L'affiche d'un film. Si l'image ne charge pas (pas d'internet, lien cassé),
// on affiche un aplat de la couleur du genre avec le titre.
export default function Affiche({ film, className = '' }) {
  const [enErreur, setEnErreur] = useState(false)

  if (!film.affiche || enErreur) {
    return (
      <div
        className={`affiche affiche-secours ${className}`}
        style={{ background: couleurGenre(film.genres?.[0]?.libelle) }}
        aria-hidden="true"
      >
        <span>{film.titre}</span>
      </div>
    )
  }

  return (
    <img
      className={`affiche ${className}`}
      src={film.affiche}
      alt=""
      loading="lazy"
      onError={() => setEnErreur(true)}
    />
  )
}
