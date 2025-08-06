// src/pages/TimesListPage.jsx
import React, { useState, useEffect } from 'react';
import AdicionarTimeForm from '../components/AdicionarTimeForm';

function TimesListPage() {
  const [times, setTimes] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const fetchTimes = async () => {
    try {
      setLoading(true);
      const response = await fetch('http://localhost:8081/api/times');
      if (!response.ok) {
        throw new Error('Erro ao buscar times');
      }
      const data = await response.json();
      setTimes(data);
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchTimes();
  }, []);

  if (loading) {
    return <div className="text-primary-neon">Carregando times...</div>;
  }

  if (error) {
    return <div className="text-secondary-neon">Erro: {error}</div>;
  }

  return (
    <div className="container mx-auto p-4 bg-bg-dark text-white min-h-screen">
      <AdicionarTimeForm onTimeAdicionado={fetchTimes} />
      <h1 className="text-3xl font-bold mb-6 text-primary-neon">Lista de Times</h1>
      <ul className="space-y-2">
        {times.map(time => (
          <li key={time.id} className="p-4 border border-primary-neon rounded-md shadow-sm bg-gray-800">
            <h2 className="text-xl font-semibold text-white">{time.nome}</h2>
            <p className="text-gray-400"><strong>Apelido:</strong> {time.apelido}</p>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default TimesListPage;