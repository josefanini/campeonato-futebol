// src/pages/JogadoresListPage.jsx
import React, { useState, useEffect } from 'react';
import AdicionarJogadorForm from '../components/AdicionarJogadorForm';

function JogadoresListPage() {
  const [jogadores, setJogadores] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const fetchJogadores = async () => {
    try {
      setLoading(true);
      const response = await fetch('http://localhost:8081/api/jogadores');
      if (!response.ok) {
        throw new Error('Erro ao buscar jogadores');
      }
      const data = await response.json();
      setJogadores(data);
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchJogadores();
  }, []);

  if (loading) {
    return <div className="text-primary-neon">Carregando jogadores...</div>;
  }

  if (error) {
    return <div className="text-secondary-neon">Erro: {error}</div>;
  }

  return (
    <div className="container mx-auto p-4 bg-bg-dark text-white min-h-screen">
      <AdicionarJogadorForm onJogadorAdicionado={fetchJogadores} />
      <h1 className="text-3xl font-bold mb-6 text-primary-neon">Lista de Jogadores</h1>
      <ul className="space-y-2">
        {jogadores.map(jogador => (
          <li key={jogador.id} className="p-4 border border-primary-neon rounded-md shadow-sm bg-gray-800">
            <h2 className="text-xl font-semibold text-white">{jogador.nome}</h2>
            <p className="text-gray-400"><strong>Posição:</strong> {jogador.posicao}</p>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default JogadoresListPage;