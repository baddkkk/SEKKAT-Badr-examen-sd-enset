import { useEffect, useState } from 'react'
import api from '../api/axios'
import { Beneficiaire, TypePersonne } from '../types'

const emptyForm = { nom: '', prenom: '', rib: '', typePersonne: 'PHYSIQUE' as TypePersonne }

export default function BeneficiairesPage() {
  const [beneficiaires, setBeneficiaires] = useState<Beneficiaire[]>([])
  const [form, setForm] = useState(emptyForm)
  const [editId, setEditId] = useState<string | null>(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const fetchAll = async () => {
    try {
      const res = await api.get<Beneficiaire[]>('/beneficiaires')
      setBeneficiaires(res.data)
    } catch {
      setError('Erreur lors du chargement des bénéficiaires')
    }
  }

  useEffect(() => { fetchAll() }, [])

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setLoading(true)
    setError(null)
    try {
      if (editId) {
        await api.put(`/beneficiaires/${editId}`, form)
      } else {
        await api.post('/beneficiaires', form)
      }
      setForm(emptyForm)
      setEditId(null)
      await fetchAll()
    } catch {
      setError('Erreur lors de la sauvegarde')
    } finally {
      setLoading(false)
    }
  }

  const handleEdit = (b: Beneficiaire) => {
    setEditId(b.id)
    setForm({ nom: b.nom, prenom: b.prenom, rib: b.rib, typePersonne: b.typePersonne })
  }

  const handleDelete = async (id: string) => {
    if (!confirm('Supprimer ce bénéficiaire ?')) return
    try {
      await api.delete(`/beneficiaires/${id}`)
      await fetchAll()
    } catch {
      setError('Erreur lors de la suppression')
    }
  }

  return (
    <div>
      <h1 className="text-2xl font-bold mb-6 text-blue-800">Bénéficiaires</h1>

      {error && <div className="bg-red-100 text-red-700 p-3 rounded mb-4">{error}</div>}

      <form onSubmit={handleSubmit} className="bg-white p-6 rounded-lg shadow mb-8 grid grid-cols-2 gap-4">
        <h2 className="col-span-2 font-semibold text-lg">
          {editId ? 'Modifier le bénéficiaire' : 'Nouveau bénéficiaire'}
        </h2>
        <div>
          <label className="block text-sm font-medium mb-1">Nom</label>
          <input className="border rounded w-full p-2" value={form.nom}
            onChange={e => setForm(f => ({ ...f, nom: e.target.value }))} required />
        </div>
        <div>
          <label className="block text-sm font-medium mb-1">Prénom</label>
          <input className="border rounded w-full p-2" value={form.prenom}
            onChange={e => setForm(f => ({ ...f, prenom: e.target.value }))} required />
        </div>
        <div>
          <label className="block text-sm font-medium mb-1">RIB</label>
          <input className="border rounded w-full p-2" value={form.rib}
            onChange={e => setForm(f => ({ ...f, rib: e.target.value }))} required />
        </div>
        <div>
          <label className="block text-sm font-medium mb-1">Type de personne</label>
          <select className="border rounded w-full p-2" value={form.typePersonne}
            onChange={e => setForm(f => ({ ...f, typePersonne: e.target.value as TypePersonne }))}>
            <option value="PHYSIQUE">Physique</option>
            <option value="MORALE">Morale</option>
          </select>
        </div>
        <div className="col-span-2 flex gap-3">
          <button type="submit" disabled={loading}
            className="bg-blue-600 text-white px-6 py-2 rounded hover:bg-blue-700 disabled:opacity-50">
            {editId ? 'Mettre à jour' : 'Ajouter'}
          </button>
          {editId && (
            <button type="button" onClick={() => { setEditId(null); setForm(emptyForm) }}
              className="bg-gray-400 text-white px-6 py-2 rounded hover:bg-gray-500">
              Annuler
            </button>
          )}
        </div>
      </form>

      <div className="bg-white rounded-lg shadow overflow-hidden">
        <table className="w-full text-sm">
          <thead className="bg-blue-50 text-blue-800">
            <tr>
              <th className="p-3 text-left">Nom</th>
              <th className="p-3 text-left">Prénom</th>
              <th className="p-3 text-left">RIB</th>
              <th className="p-3 text-left">Type</th>
              <th className="p-3 text-left">Actions</th>
            </tr>
          </thead>
          <tbody>
            {beneficiaires.length === 0 && (
              <tr><td colSpan={5} className="p-4 text-center text-gray-400">Aucun bénéficiaire</td></tr>
            )}
            {beneficiaires.map(b => (
              <tr key={b.id} className="border-t hover:bg-gray-50">
                <td className="p-3">{b.nom}</td>
                <td className="p-3">{b.prenom}</td>
                <td className="p-3 font-mono text-xs">{b.rib}</td>
                <td className="p-3">
                  <span className={`px-2 py-1 rounded text-xs ${b.typePersonne === 'PHYSIQUE' ? 'bg-green-100 text-green-700' : 'bg-purple-100 text-purple-700'}`}>
                    {b.typePersonne}
                  </span>
                </td>
                <td className="p-3 flex gap-2">
                  <button onClick={() => handleEdit(b)}
                    className="text-blue-600 hover:underline text-xs">Modifier</button>
                  <button onClick={() => handleDelete(b.id)}
                    className="text-red-600 hover:underline text-xs">Supprimer</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  )
}
