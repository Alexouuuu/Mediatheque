import { useEffect, useRef } from 'react'
import Fiche from './Fiche'

// La fiche d'un film dans une fenêtre par-dessus la page d'accueil.
export default function FilmModal({ filmId, onFermer, onChoisir }) {
  const dialogue = useRef(null)

  useEffect(() => {
    const d = dialogue.current
    if (filmId != null && !d.open) d.showModal()
    if (filmId == null && d.open) d.close()
  }, [filmId])

  return (
    <dialog
      ref={dialogue}
      className="modal"
      onClose={onFermer}
      onClick={(e) => e.target === dialogue.current && onFermer()}
    >
      <button className="fermer" onClick={onFermer} aria-label="Fermer la fiche">×</button>
      {filmId != null && <Fiche filmId={filmId} onChoisir={onChoisir} avecAffiche />}
    </dialog>
  )
}
