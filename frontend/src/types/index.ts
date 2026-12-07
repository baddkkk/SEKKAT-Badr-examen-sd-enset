export type TypePersonne = 'PHYSIQUE' | 'MORALE'
export type VirementType = 'NORMAL' | 'INSTANTANE'
export type VirementStatut = 'PENDING' | 'EXECUTED' | 'REJECTED' | 'CANCELED'

export interface Beneficiaire {
  id: string
  nom: string
  prenom: string
  rib: string
  typePersonne: TypePersonne
}

export interface Virement {
  id: string
  beneficiaireId: string
  ribDebit: string
  montant: number
  description: string
  date: string
  type: VirementType
  statut: VirementStatut
}

export interface ChatMessage {
  role: 'user' | 'assistant'
  content: string
}
