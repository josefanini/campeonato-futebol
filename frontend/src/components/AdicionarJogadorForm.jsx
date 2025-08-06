// src/components/AdicionarJogadorForm.jsx
import React, { useState, useEffect } from 'react';

function AdicionarJogadorForm({ onJogadorAdicionado }) {
  const [nome, setNome] = useState('');
  const [dataNascimento, setDataNascimento] = useState('');
  const [posicao, setPosicao] = useState('');
  const [timeId, setTimeId] = useState('');

  const [genero, setGenero] = useState('');
  const [nacionalidade, setNacionalidade] = useState('');
  const [altura, setAltura] = useState('');

  const [times, setTimes] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [validationErrors, setValidationErrors] = useState({});

  useEffect(() => {
    async function fetchTimes() {
      try {
        const response = await fetch('http://localhost:8081/api/times');
        if (!response.ok) {
          throw new Error('Erro ao carregar times.');
        }
        const data = await response.json();
        setTimes(data);
        if (data.length > 0) {
          setTimeId(String(data[0].id));
        }
      } catch (e) {
        setError(e.message);
      } finally {
        setLoading(false);
      }
    }
    fetchTimes();
  }, []);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setValidationErrors({}); // Limpa erros anteriores

    const novoJogador = {
      nome,
      dataNascimento,
      posicao,
      genero,
      nacionalidade,
      altura: altura ? parseFloat(altura) : null,
      timeId: parseInt(timeId, 10),
    };

    console.log('Dados do jogador a serem enviados:', novoJogador);

    try {
      const response = await fetch('http://localhost:8081/api/jogadores', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(novoJogador),
      });

      if (!response.ok) {
        let errorBody;
        try {
          errorBody = await response.json();
        } catch (jsonError) {
          errorBody = await response.text();
        }

        if (response.status === 400) {
          const newErrors = {};
          if (typeof errorBody === 'string') {
            // Regex aprimorado para capturar mensagens e campos de erro
            // O padrão [^,]* é mais robusto para capturar o nome do campo
            const regex = /ConstraintViolationImpl\{interpolatedMessage='([^']*)', propertyPath=([^,]*)/g;
            let match;
            while ((match = regex.exec(errorBody)) !== null) {
              // Log para depuração para ver o que a regex está capturando
              console.log('Regex match:', match);
              if (match.length >= 3) {
                const message = match[1];
                const field = match[2].trim();
                newErrors[field] = message;
              }
            }
          } else if (errorBody && errorBody.errors) {
            // Caso o backend passe a retornar um JSON estruturado no futuro
            errorBody.errors.forEach(err => {
              const fieldName = err.propertyPath.split('.').pop();
              newErrors[fieldName] = err.message;
            });
          }
          setValidationErrors(newErrors);
          return;
        }

        const errorMessage = (errorBody && errorBody.message) || 'Erro desconhecido ao adicionar o jogador.';
        throw new Error(errorMessage);
      }

      onJogadorAdicionado();

      // Limpa o formulário após o sucesso
      setNome('');
      setDataNascimento('');
      setPosicao('');
      setGenero('');
      setNacionalidade('');
      setAltura('');
      setTimeId(times.length > 0 ? String(times[0].id) : '');
    } catch (error) {
      console.error('Falha ao adicionar o jogador:', error);
      alert(`Erro: ${error.message}`);
    }
  };

  if (loading) {
    return <div className="text-primary-neon">Carregando formulário de jogador...</div>;
  }

  if (error) {
    return <div className="text-secondary-neon">Erro: {error}</div>;
  }

  return (
    <div className="p-6 bg-bg-dark border border-primary-neon rounded-lg shadow-lg mb-8">
      <h2 className="text-3xl font-bold text-primary-neon mb-4">Adicionar Novo Jogador</h2>
      <form onSubmit={handleSubmit} className="space-y-4">
        <div>
          <label htmlFor="nome" className="block text-primary-neon text-lg font-medium">Nome do Jogador</label>
          <input
            id="nome" type="text" value={nome} onChange={(e) => setNome(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
        </div>
        <div>
          <label htmlFor="dataNascimento" className="block text-primary-neon text-lg font-medium">Data de Nascimento</label>
          <input
            id="dataNascimento" type="date" value={dataNascimento} onChange={(e) => setDataNascimento(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
        </div>
        <div>
          <label htmlFor="posicao" className="block text-primary-neon text-lg font-medium">Posição</label>
          <input
            id="posicao" type="text" value={posicao} onChange={(e) => setPosicao(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
        </div>
        <div>
          <label htmlFor="genero" className="block text-primary-neon text-lg font-medium">Gênero</label>
          <input
            id="genero" type="text" value={genero} onChange={(e) => setGenero(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
          {validationErrors.genero && (
            <p className="mt-1 text-red-500 text-sm italic">{validationErrors.genero}</p>
          )}
        </div>
        <div>
          <label htmlFor="nacionalidade" className="block text-primary-neon text-lg font-medium">Nacionalidade</label>
          <input
            id="nacionalidade" type="text" value={nacionalidade} onChange={(e) => setNacionalidade(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
          {validationErrors.nacionalidade && (
            <p className="mt-1 text-red-500 text-sm italic">{validationErrors.nacionalidade}</p>
          )}
        </div>
        <div>
          <label htmlFor="altura" className="block text-primary-neon text-lg font-medium">Altura (em metros)</label>
          <input
            id="altura" type="number" step="0.01" value={altura} onChange={(e) => setAltura(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
          {validationErrors.altura && (
            <p className="mt-1 text-red-500 text-sm italic">{validationErrors.altura}</p>
          )}
        </div>
        <div>
          <label htmlFor="timeId" className="block text-primary-neon text-lg font-medium">Time</label>
          <select
            id="timeId" value={timeId} onChange={(e) => setTimeId(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required>
            {times.map(time => (
              <option key={time.id} value={time.id}>{time.nome}</option>
            ))}
          </select>
        </div>
        <button
          type="submit"
          className="w-full bg-primary-neon text-bg-dark font-bold py-3 px-4 rounded-md hover:bg-secondary-neon transition-colors duration-200"
        >
          Salvar Jogador
        </button>
      </form>
    </div>
  );
}

export default AdicionarJogadorForm;

