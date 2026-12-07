import { BrowserRouter, Routes, Route, NavLink } from 'react-router-dom'
import BeneficiairesPage from './pages/BeneficiairesPage'
import VirementsPage from './pages/VirementsPage'
import ChatbotPage from './pages/ChatbotPage'

export default function App() {
  return (
    <BrowserRouter>
      <div className="min-h-screen bg-gray-50">
        <nav className="bg-blue-700 text-white px-6 py-4 flex gap-6 items-center shadow">
          <span className="font-bold text-lg mr-4">🏦 Banking App</span>
          <NavLink
            to="/beneficiaires"
            className={({ isActive }) => isActive ? 'underline font-semibold' : 'hover:underline'}
          >
            Bénéficiaires
          </NavLink>
          <NavLink
            to="/virements"
            className={({ isActive }) => isActive ? 'underline font-semibold' : 'hover:underline'}
          >
            Virements
          </NavLink>
          <NavLink
            to="/chatbot"
            className={({ isActive }) => isActive ? 'underline font-semibold' : 'hover:underline'}
          >
            Chatbot
          </NavLink>
        </nav>
        <main className="p-6 max-w-6xl mx-auto">
          <Routes>
            <Route path="/" element={<BeneficiairesPage />} />
            <Route path="/beneficiaires" element={<BeneficiairesPage />} />
            <Route path="/virements" element={<VirementsPage />} />
            <Route path="/chatbot" element={<ChatbotPage />} />
          </Routes>
        </main>
      </div>
    </BrowserRouter>
  )
}
