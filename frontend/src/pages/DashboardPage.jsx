// src/pages/DashboardPage.jsx
import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';

function DashboardPage() {
  const [data, setData] = useState({
    times: 0,
    jogadores: 0,
    campeonatos: 0,
  });
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    async function fetchData() {
      try {
        const [timesResponse, jogadoresResponse, campeonatosResponse] = await Promise.all([
          fetch('http://localhost:8081/api/times/'),
          fetch('http://localhost:8081/api/jogadores/'),
          fetch('http://localhost:8081/api/campeonatos/'),
        ]);

        if (!timesResponse.ok || !jogadoresResponse.ok || !campeonatosResponse.ok) {
          throw new Error('Erro ao buscar dados da API.');
        }

        const timesData = await timesResponse.json();
        const jogadoresData = await jogadoresResponse.json();
        const campeonatosData = await campeonatosResponse.json();

        setData({
          times: timesData.length,
          jogadores: jogadoresData.length,
          campeonatos: campeonatosData.length,
        });
      } catch (e) {
        setError('Falha ao buscar dados da API.');
        console.error(e);
      } finally {
        setLoading(false);
      }
    }
    fetchData();
  }, []);

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-screen bg-bg-dark text-primary-neon">
        <h1 className="text-4xl font-bold">Carregando Dashboard...</h1>
      </div>
    );
  }

  if (error) {
    return (
      <div className="flex items-center justify-center min-h-screen bg-bg-dark text-secondary-neon">
        <h1 className="text-4xl font-bold">{error}</h1>
      </div>
    );
  }

  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-bg-dark text-primary-neon">
      <h1 className="text-5xl font-extrabold mb-10 text-primary-neon drop-shadow-neon">Dashboard do Gerenciador de Futebol</h1>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-8 w-full max-w-4xl">
        <Link to="/times" className="bg-bg-dark p-8 rounded-lg shadow-xl hover:shadow-2xl transform transition-transform hover:scale-105 text-center border-2 border-primary-neon drop-shadow-neon">
          <h2 className="text-2xl font-bold">Total de Times</h2>
          <p className="text-5xl font-extrabold text-primary-neon mt-4">{data.times}</p>
        </Link>
        <Link to="/jogadores" className="bg-bg-dark p-8 rounded-lg shadow-xl hover:shadow-2xl transform transition-transform hover:scale-105 text-center border-2 border-secondary-neon drop-shadow-neon">
          <h2 className="text-2xl font-bold">Total de Jogadores</h2>
          <p className="text-5xl font-extrabold text-secondary-neon mt-4">{data.jogadores}</p>
        </Link>
        <Link to="/campeonatos" className="bg-bg-dark p-8 rounded-lg shadow-xl hover:shadow-2xl transform transition-transform hover:scale-105 text-center border-2 border-primary-neon drop-shadow-neon">
          <h2 className="text-2xl font-bold">Total de Campeonatos</h2>
          <p className="text-5xl font-extrabold text-primary-neon mt-4">{data.campeonatos}</p>
        </Link>
      </div>
    </div>
  );
}

export default DashboardPage;