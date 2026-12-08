import { couleurGenre, formatDuree, nomsRealisateurs } from '../genres'
import Affiche from './Affiche'

// La liste des films sous forme de tableau. En mode palmarès, on ajoute le rang et le nombre d'oscars.
export default function ListeFilms({ films, palmares, recherche, selectionId, onSelect }) {
  if (films.length === 0) {
    return (
      <p className="vide">
        {recherche
          ? 'Aucun film ne correspond à cette recherche. Vérifiez l’orthographe ou effacez le champ.'
          : 'Aucun film ne correspond. Choisissez un autre filtre.'}
      </p>
    )
  }

  return (
    <table className={palmares ? 'films films-palmares' : 'films'}>
      <thead>
        <tr>
          {palmares && <th className="col-rang">Rang</th>}
          <th>Titre</th>
          <th className="col-real">Réalisation</th>
          <th className="col-num">Année</th>
          <th className="col-num col-duree">Durée</th>
          <th className="col-num">Oscars</th>
          <th className="col-lieu">Médiathèque</th>
        </tr>
      </thead>
      <tbody>
        {films.map((f, i) => (
          <tr key={f.id} aria-selected={f.id === selectionId} onClick={() => onSelect(f.id)}>
            {palmares && <td className="col-rang">{f.rang ?? i + 1}</td>}
            <td className="col-titre">
              <Affiche film={f} className="vignette" />
              <div>
              <button className="titre-film" onClick={() => onSelect(f.id)}>
                {f.titre}
              </button>
              <span className="genres-film">
                {f.genres.map((g) => (
                  <span key={g.code} className="avec-repere">
                    <span className="repere" style={{ background: couleurGenre(g.libelle) }} />
                    {g.libelle}
                  </span>
                ))}
              </span>
              </div>
            </td>
            <td className="col-real">{nomsRealisateurs(f)}</td>
            <td className="col-num">{f.anneeSortie ?? '—'}</td>
            <td className="col-num col-duree">{formatDuree(f.duree)}</td>
            <td className="col-num">{f.nbOscars ?? '—'}</td>
            <td className="col-lieu">{f.mediatheque?.ville ?? '—'}</td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}
