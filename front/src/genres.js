// Une couleur repère par genre, affichée en petit carré à côté du libellé.
const COULEURS = {
  'Drame': '#8C3A45',
  'Romance': '#B5627F',
  'Action': '#C46A33',
  'Science-Fiction': '#3767A6',
  'Thriller': '#3A6355',
  'Comédie': '#C29A2E',
  'Aventure': '#5E8C3A',
  'Fantastique': '#6F4C9B',
  'Western': '#9A6A3C',
  'Animation': '#2E8FA0',
}

export function couleurGenre(libelle) {
  return COULEURS[libelle] ?? '#7A868D'
}

export function formatDuree(minutes) {
  if (minutes == null) return '—'
  const h = Math.floor(minutes / 60)
  const m = String(minutes % 60).padStart(2, '0')
  return `${h} h ${m}`
}

export function formatOscars(nb) {
  if (nb == null) return 'non renseigné'
  if (nb === 0) return 'aucun'
  return nb === 1 ? '1 oscar' : `${nb} oscars`
}

export function nomsRealisateurs(film) {
  return film.realisateurs.map((r) => `${r.prenom} ${r.nom}`).join(' et ')
}
