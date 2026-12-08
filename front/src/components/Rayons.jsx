import { couleurGenre } from '../genres'

// Un bouton de filtre. "source" est le filtre actuellement choisi.
function Choix({ type, id, titre, source, onChoisir, children }) {
  return (
    <li>
      <button
        className="choix"
        aria-pressed={source.type === type && source.id === id}
        onClick={() => onChoisir({ type, id, titre })}
      >
        {children ?? titre}
      </button>
    </li>
  )
}

// Le panneau de gauche : chaque bouton choisit la liste de films affichée.
export default function Rayons({ mediatheques, genres, classement, champions, source, onChoisir }) {
  const etat = { source, onChoisir }

  return (
    <nav className="rayons" aria-label="Filtres">
      <section>
        <h2>Médiathèques</h2>
        <ul>
          <Choix {...etat} type="tout" id={null} titre="Tout le réseau" />
          {mediatheques.map((m) => (
            <Choix {...etat} key={m.id} type="mediatheque" id={m.id} titre={m.nom}>
              {m.ville}
            </Choix>
          ))}
        </ul>
      </section>

      <section>
        <h2>Genres</h2>
        <ul>
          {genres.map((g) => (
            <Choix {...etat} key={g.code} type="genre" id={g.code} titre={g.libelle}>
              <span className="avec-repere">
                <span className="repere" style={{ background: couleurGenre(g.libelle) }} />
                {g.libelle}
              </span>
            </Choix>
          ))}
        </ul>
      </section>

      <section>
        <h2>Réalisateurs</h2>
        <ul>
          {classement.map((r) => (
            <Choix {...etat} key={r.id} type="realisateur" id={r.id} titre={`${r.prenom} ${r.nom}`}>
              <span>
                {r.prenom} {r.nom}
                {champions.has(r.id) && <span className="mention">Le plus de films</span>}
              </span>
              <span className="nombre">{r.nbFilms}</span>
            </Choix>
          ))}
        </ul>
      </section>

      <section>
        <h2>Sélections</h2>
        <ul>
          <Choix {...etat} type="oscars" id={null} titre="Les plus oscarisés" />
          <Choix {...etat} type="multi" id={null} titre="Réalisés à plusieurs" />
        </ul>
      </section>
    </nav>
  )
}
