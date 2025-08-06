import React, { useState, useEffect } from 'react'; // <-- Apenas este import!

function TimesList() {
  const [times, setTimes] = useState([]);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchTimes = async () => {
      try {
        const response = await fetch('http://localhost:8081/api/times');
        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`);
        }
        const data = await response.json();
        setTimes(data);
      } catch (error) {
        console.error("Erro ao buscar times:", error);
        setError(error);
      } finally {
        setLoading(false);
      }
    };

    fetchTimes();
  }, []);

  if (loading) {
    return <div>Carregando times...</div>;
  }

  if (error) {
    return <div>Erro: {error.message}. Verifique o console para mais detalhes.</div>;
  }

  return (
    <div>
      <h2>Times de Futebol</h2>
      {times.length > 0 ? (
        <ul>
          {times.map(time => (
            <li key={time.id}>
              <h3>{time.nome} ({time.abreviacao})</h3>
              {time.estadio && <p>Estádio: {time.estadio.nome}</p>}
            </li>
          ))}
        </ul>
      ) : (
        <p>Nenhum time encontrado.</p>
      )}
    </div>
  );
}

export default TimesList;