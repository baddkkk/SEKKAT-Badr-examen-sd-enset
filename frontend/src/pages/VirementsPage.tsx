import { useEffect, useState } from 'react'
import api from '../api/axios'
import { Virement, VirementType, VirementStatut, Beneficiaire } from '../types'

const emptyForm = {
  beneficiaireId: '',
  ribDebit: '',
  montant: '',
  description: '',
  type: 'NORMAL' as VirementType,
}

const statutColors: Record<VirementStatut, string> = {
  PENDING: 'bg-yellow-100 text-yellow-700',
  EXECUTED: 'bg-green-100 text-green-700',
  REJECTED: 'bg-red-100 text-red-700',
  CANCELED: 'bg-gray-100 text-gray-500',
}

export default function VirementsPage() {
  const [virements, setVirements] = useState<Virement[]>([])
  const [beneficiaires, setBeneficiaires] = useState<Beneficiaire[]>([])
  const [form, setForm] = useState(emptyForm)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const fetchAll = async () => {
    try {
      const [vRes, bRes] = await Promise.all([
        api.get<Virement[]>('/virements'),
        api.get<Beneficiaire[]>('/beneficiaires'),
      ])
      setVirements(vRes.data)
      setBeneficiaires(bRes.data)
    } catch {
      setError('Erreur lors du chargement')
    }
  }

  useEffect(() => { fetchAll() }, [])

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setLoading(true)
    setError(null)
    try {
      await api.post('/virements', { ...form, montant: parseFloat(form.montant) })
      setForm(emptyForm)
      await fetchAll()
    } catch {
      setError('Erreur lors de la création du virement')
    } finally {
      setLoading(false)
    }
  }

  const handleCancel = async (id: string) => {
    if (!confirm('Annuler ce virement ?')) return
    try {
      await api.patch(`/virements/${id}/cancel`)
      await fetchAll()
    } catch {
      setError('Erreur lors de l\'annulation')
    }
  }

  const handleStatut = async (id: string, statut: VirementStatut) => {
    try {
      await api.patch(`/virements/${id}/statut`, { statut })
      await fetchAll()
    } catch {
      setError('Erreur lors de la mise à jour du statut')
    }
  }

  const getBeneficiaireName = (id: string) => {
    const b = beneficiaires.find(b => b.id === id)
    return b ? `${b.nom} ${b.prenom}` : id
  }

  return (
    <div>
      <h1 className="text-2xl font-bold mb-6 text-blue-800">Virements</h1>

      {error && <div className="bg-red-100 text-red-700 p-3 rounded mb-4">{error}</div>}

      <form onSubmit={handleSubmit} className="bg-white p-6 rounded-lg shadow mb-8 grid grid-cols-2 gap-4">
        <h2 className="col-span-2 font-semibold text-lg">Nouveau virement</h2>
        <div>
          <label className="block text-sm font-medium mb-1">Bénéficiaire</label>
          <select className="border rounded w-full p-2" value={form.beneficiaireId}
            onChange={e => setForm(f => ({ ...f, beneficiaireId: e.target.value }))} required>
            <option value="">-- Sélectionner --</option>
            {beneficiaires.map(b => (
              <option key={b.id} value={b.id}>{b.nom} {b.prenom} — {b.rib}</option>
            ))}
          </select>
        </div>
        <div>
          <label className="block text-sm font-medium mb-1">RIB débiteur</label>
          <input className="border rounded w-full p-2" value={form.ribDebit}
            onChange={e => setForm(f => ({ ...f, ribDebit: e.target.value }))} required />
        </div>
        <div>
          <label className="block text-sm font-medium mb-1">Montant (€)</label>
          <input type="number" step="0.01" min="0.01" className="border rounded w-full p-2"
            value={form.montant} onChange={e => setForm(f => ({ ...f, montant: e.target.value }))} required />
        </div>
        <div>
          <label className="block text-sm font-medium mb-1">Type</label>
          <select className="border rounded w-full p-2" value={form.type}
            onChange={e => setForm(f => ({ ...f, type: e.target.value as VirementType }))}>
            <option value="NORMAL">Normal</option>
            <option value="INSTANTANE">Instantané</option>
          </select>
        </div>
        <div className="col-span-2">
          <label className="block text-sm font-medium mb-1">Description</label>
          <input className="border rounded w-full p-2" value={form.description}
            onChange={e => setForm(f => ({ ...f, description: e.target.value }))} />
        </div>
        <div className="col-span-2">
          <button type="submit" disabled={loading}
            className="bg-blue-600 text-white px-6 py-2 rounded hover:bg-blue-700 disabled:opacity-50">
            Envoyer le virement
          </button>
        </div>
      </form>

      <div className="bg-white rounded-lg shadow overflow-hidden">
        <table className="w-full text-sm">
          <thead className="bg-blue-50 text-blue-800">
            <tr>
              <th className="p-3 text-left">Bénéficiaire</th>
              <th className="p-3 text-left">RIB débit</th>
              <th className="p-3 text-left">Montant</th>
              <th className="p-3 text-left">Type</th>
              <th className="p-3 text-left">Date</th>
              <th className="p-3 text-left">Statut</th>
              <th className="p-3 text-left">Actions</th>
            </tr>
          </thead>
          <tbody>
            {virements.length === 0 && (
              <tr><td colSpan={7} className="p-4 text-center text-gray-400">Aucun virement</td></tr>
            )}
            {virements.map(v => (
              <tr key={v.id} className="border-t hover:bg-gray-50">
                <td className="p-3">{getBeneficiaireName(v.beneficiaireId)}</td>
                <td className="p-3 font-mono text-xs">{v.ribDebit}</td>
                <td className="p-3 font-semibold">{v.montant.toFixed(2)} €</td>
                <td className="p-3">
                  <span className={`px-2 py-1 rounded text-xs ${v.type === 'INSTANTANE' ? 'bg-blue-100 text-blue-700' : 'bg-gray-100 text-gray-700'}`}>
                    {v.type}
                  </span>
                </td>
                <td className="p-3 text-xs">{new Date(v.date).toLocaleString('fr-FR')}</td>
                <td className="p-3">
                  <span className={`px-2 py-1 rounded text-xs ${statutColors[v.statut]}`}>
                    {v.statut}
                  </span>
                </td>
                <td className="p-3 flex gap-1 flex-wrap">
                  {v.statut === 'PENDING' && (
                    <>
                      <button onClick={() => handleStatut(v.id, 'EXECUTED')}
                        className="text-green-600 hover:underline text-xs">Exécuter</button>
                      <button onClick={() => handleStatut(v.id, 'REJECTED')}
                        className="text-orange-600 hover:underline text-xs">Rejeter</button>
                      <button onClick={() => handleCancel(v.id)}
                        className="text-red-600 hover:underline text-xs">Annuler</button>
                    </>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  )
}
