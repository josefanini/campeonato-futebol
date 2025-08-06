// src/pages/CampeonatosListPage.jsx
import React, { useState, useEffect } from 'react';

function CampeonatosListPage() {
  const [campeonatos, setCampeonatos] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    async function fetchCampeonatos() {
      try {
        const response = await fetch('http://localhost:8081/api/campeonatos');
        if (!response.ok) {
          throw new Error('Erro ao buscar campeonatos');
        }
        const data = await response.json();
        setCampeonatos(data);
      } catch (e) {
        setError(e.message);
      } finally {
        setLoading(false);
      }
    }
    fetchCampeonatos();
  }, []);

  if (loading) {
    return <div>Carregando campeonatos...</div>;
  }

  if (error) {
    return <div>Erro: {error}</div>;
  }

  return (
    <div className="container mx-auto p-4">
      <h1 className="text-3xl font-bold mb-6">Lista de Campeonatos</h1>
      <ul className="space-y-2">
        {campeonatos.map(campeonato => (
          <li key={campeonato.id} className="p-4 border rounded-md shadow-sm bg-white">
            <h2 className="text-xl font-semibold">{campeonato.nome}</h2>
            <p><strong>Ano:</strong> {campeonato.ano}</p>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default CampeonatosListPage;