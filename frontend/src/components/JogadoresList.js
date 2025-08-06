import React, { useState, useEffect } from 'react'; // <-- Correção aqui!

function JogadoresList() {
  const [jogadores, setJogadores] = useState([]);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchJogadores = async () => {
      try {
        const response = await fetch('http://localhost:8081/api/jogadores');
        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`);
        }
        const data = await response.json();
        setJogadores(data);
      } catch (error) {
        console.error("Erro ao buscar jogadores:", error);
        setError(error);
      } finally {
        setLoading(false);
      }
    };

    fetchJogadores();
  }, []);

  if (loading) {
    return <div>Carregando jogadores...</div>;
  }

  if (error) {
    return <div>Erro: {error.message}. Verifique o console para mais detalhes.</div>;
  }

  return (
    <div>
      <h2>Jogadores de Futebol</h2>
      {jogadores.length > 0 ? (
        <ul>
          {jogadores.map(jogador => (
            <li key={jogador.id}>
              <h3>{jogador.nome}</h3>
              <p>Posição: {jogador.posicao}</p>
              <p>Data de nascimento: {jogador.dataNascimento}</p>
              {jogador.nacionalidade && <p>Nacionalidade: {jogador.nacionalidade}</p>}
              {jogador.genero && <p>Gênero: {jogador.genero}</p>}
              {jogador.altura && <p>Altura: {jogador.altura}</p>}
              {jogador.time && <p>Time: {jogador.time.nome} ({jogador.time.abreviacao})</p>}
            </li>
          ))}
        </ul>
      ) : (
        <p>Nenhum jogador encontrado.</p>
      )}
    </div>
  );
}

export default JogadoresList;