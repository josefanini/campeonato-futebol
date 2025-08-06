// src/components/AdicionarTimeForm.jsx
import React, { useState, useEffect } from 'react';

function AdicionarTimeForm({ onTimeAdicionado }) {
  const [nome, setNome] = useState('');
  const [abreviacao, setAbreviacao] = useState('');
  const [fundacao, setFundacao] = useState('');
  const [cidade, setCidade] = useState('');
  const [estado, setEstado] = useState('');
  const [estadioId, setEstadioId] = useState('');
  const [campeonatoIds, setCampeonatoIds] = useState([]);

  const [estadios, setEstadios] = useState([]);
  const [campeonatos, setCampeonatos] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [validationErrors, setValidationErrors] = useState({});

  useEffect(() => {
    async function fetchDadosSelect() {
      try {
        const [estadiosRes, campeonatosRes] = await Promise.all([
          fetch('http://localhost:8081/api/estadios'),
          fetch('http://localhost:8081/api/campeonatos'),
        ]);

        if (!estadiosRes.ok || !campeonatosRes.ok) {
          throw new Error('Erro ao carregar dados para os menus.');
        }

        const estadiosData = await estadiosRes.json();
        const campeonatosData = await campeonatosRes.json();

        setEstadios(estadiosData);
        setCampeonatos(campeonatosData);

        if (estadiosData.length > 0) {
          setEstadioId(String(estadiosData[0].id)); // Inicializa como string
        }

      } catch (e) {
        setError(e.message);
      } finally {
        setLoading(false);
      }
    }
    fetchDadosSelect();
  }, []);

  const handleCampeonatosChange = (event) => {
    const selectedOptions = Array.from(event.target.selectedOptions).map(option => parseInt(option.value, 10));
    setCampeonatoIds(selectedOptions);
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    setValidationErrors({}); // Limpa erros anteriores

    const novoTime = {
      nome,
      abreviacao,
      fundacao,
      cidade,
      estado,
      estadioId: parseInt(estadioId, 10),
      campeonatoIds,
    };

    try {
      const response = await fetch('http://localhost:8081/api/times', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(novoTime),
      });

      if (!response.ok) {
        const errorData = await response.json();
        // Se a resposta for 400 Bad Request, exibe o erro de validação
        if (response.status === 400 && errorData) {
          setValidationErrors(errorData);
          return;
        }
        throw new Error(errorData.message || 'Erro ao adicionar o time.');
      }

      onTimeAdicionado();

      // Limpa o formulário
      setNome('');
      setAbreviacao('');
      setFundacao('');
      setCidade('');
      setEstado('');
      setEstadioId(estadios.length > 0 ? String(estadios[0].id) : '');
      setCampeonatoIds([]);
    } catch (error) {
      console.error('Falha ao adicionar o time:', error);
      alert(`Erro: ${error.message}`);
    }
  };

  if (loading) {
    return <div className="text-primary-neon">Carregando formulário...</div>;
  }

  if (error) {
    return <div className="text-secondary-neon">Erro: {error}</div>;
  }

  return (
    <div className="p-6 bg-bg-dark border border-primary-neon rounded-lg shadow-lg mb-8">
      <h2 className="text-3xl font-bold text-primary-neon mb-4">Adicionar Novo Time</h2>
      <form onSubmit={handleSubmit} className="space-y-4">
        <div>
          <label htmlFor="nome" className="block text-primary-neon text-lg font-medium">Nome do Time</label>
          <input
            id="nome" type="text" value={nome} onChange={(e) => setNome(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
        </div>
        <div>
          <label htmlFor="abreviacao" className="block text-primary-neon text-lg font-medium">Abreviação</label>
          <input
            id="abreviacao" type="text" value={abreviacao} onChange={(e) => setAbreviacao(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
          {validationErrors.abreviacao && (
            <p className="mt-1 text-red-500 text-sm italic">{validationErrors.abreviacao}</p>
          )}
        </div>
        <div>
          <label htmlFor="fundacao" className="block text-primary-neon text-lg font-medium">Data de Fundação</label>
          <input
            id="fundacao" type="date" value={fundacao} onChange={(e) => setFundacao(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
        </div>
        <div>
          <label htmlFor="cidade" className="block text-primary-neon text-lg font-medium">Cidade</label>
          <input
            id="cidade" type="text" value={cidade} onChange={(e) => setCidade(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required />
        </div>
        <div>
          <label htmlFor="estado" className="block text-primary-neon text-lg font-medium">Estado (UF)</label>
          <input
            id="estado" type="text" value={estado} onChange={(e) => setEstado(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" maxLength="2" required />
        </div>
        <div>
          <label htmlFor="estadioId" className="block text-primary-neon text-lg font-medium">Estádio</label>
          <select
            id="estadioId" value={estadioId} onChange={(e) => setEstadioId(e.target.value)}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required>
            {estadios.map(estadio => (
              <option key={estadio.id} value={estadio.id}>{estadio.nome}</option>
            ))}
          </select>
        </div>
        <div>
          <label htmlFor="campeonatoIds" className="block text-primary-neon text-lg font-medium">Campeonatos</label>
          <select
            id="campeonatoIds" multiple value={campeonatoIds.map(String)} onChange={handleCampeonatosChange}
            className="mt-1 block w-full px-4 py-2 rounded-md bg-gray-800 text-white border-2 border-primary-neon focus:outline-none focus:ring-2 focus:ring-secondary-neon" required>
            {campeonatos.map(campeonato => (
              <option key={campeonato.id} value={campeonato.id}>{campeonato.nome}</option>
            ))}
          </select>
        </div>
        <button
          type="submit"
          className="w-full bg-primary-neon text-bg-dark font-bold py-3 px-4 rounded-md hover:bg-secondary-neon transition-colors duration-200"
        >
          Salvar Time
        </button>
      </form>
    </div>
  );
}

export default AdicionarTimeForm;