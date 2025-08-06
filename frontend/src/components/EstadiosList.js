import React, { useState, useEffect } from 'react';

function EstadiosList() {
  const [estadios, setEstadios] = useState([]);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchEstadios = async () => {
      try {
        const response = await fetch('http://localhost:8081/api/estadios');
        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`);
        }
        const data = await response.json();
        setEstadios(data);
      } catch (error) {
        console.error("Erro ao buscar estádios:", error);
        setError(error);
      } finally {
        setLoading(false);
      }
    };

    fetchEstadios();
  }, []);

  if (loading) {
    return <div>Carregando estádios...</div>;
  }

  if (error) {
    return <div>Erro: {error.message}. Verifique o console para mais detalhes.</div>;
  }

  return (
    <div>
      <h2>Estádios de Futebol</h2>
      {estadios.length > 0 ? (
        <ul>
          {estadios.map(estadio => (
            <li key={estadio.id}>
              <h3>{estadio.nome}</h3>
              <p>Cidade: {estadio.cidade}, {estadio.estado}</p>
              <p>Capacidade: {estadio.capacidade.toLocaleString()}</p>
              {estadio.times && estadio.times.length > 0 && (
                <p>Time(s): {estadio.times.map(time => time.nome).join(', ')}</p>
              )}
            </li>
          ))}
        </ul>
      ) : (
        <p>Nenhum estádio encontrado.</p>
      )}
    </div>
  );
}

export default EstadiosList;