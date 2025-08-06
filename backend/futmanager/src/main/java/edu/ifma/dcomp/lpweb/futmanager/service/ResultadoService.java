package edu.ifma.dcomp.lpweb.futmanager.service;

import edu.ifma.dcomp.lpweb.futmanager.dto.resultado.ResultadoRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.exception.NotFoundException; // Certifique-se que esta classe existe
import edu.ifma.dcomp.lpweb.futmanager.model.Partida;
import edu.ifma.dcomp.lpweb.futmanager.model.Resultado;
import edu.ifma.dcomp.lpweb.futmanager.repository.PartidaRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.ResultadoRepository;
import org.springframework.data.domain.Page; // Importar Page
import org.springframework.data.domain.Pageable; // Importar Pageable
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ResultadoService {

    private final ResultadoRepository resultadoRepository;
    private final PartidaRepository partidaRepository;

    public ResultadoService(ResultadoRepository resultadoRepository, PartidaRepository partidaRepository) {
        this.resultadoRepository = resultadoRepository;
        this.partidaRepository = partidaRepository;
    }

    // NOVO MÉTODO: Para listar todos os resultados com paginação
    public Page<Resultado> buscarTodos(Pageable pageable) {
        return resultadoRepository.findAll(pageable);
    }

    @Transactional
    public Resultado salvar(ResultadoRequestDTO resultadoRequestDTO) {
        Partida partida = partidaRepository.findById(resultadoRequestDTO.partidaId())
                .orElseThrow(() -> new NotFoundException("Partida não encontrada com ID: " + resultadoRequestDTO.partidaId()));

        // Validação adicional: garante que o resultado não esteja sendo criado para uma partida que já tem resultado
        if (partida.getResultado() != null) {
            throw new IllegalArgumentException("A partida com ID " + resultadoRequestDTO.partidaId() + " já possui um resultado associado.");
        }

        Resultado resultado = new Resultado();
        resultado.setPartida(partida);
        resultado.setNumGolsMandante(resultadoRequestDTO.golsTimeCasa());
        resultado.setNumGolsVisitante(resultadoRequestDTO.golsTimeVisitante());

        return resultadoRepository.save(resultado);
    }

    public Resultado buscarPorId(Integer id) {
        return resultadoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Resultado não encontrado com ID: " + id));
    }

    @Transactional
    public Resultado atualizar(Integer id, ResultadoRequestDTO resultadoRequestDTO) {
        Resultado resultadoExistente = buscarPorId(id);

        Partida novaPartida = partidaRepository.findById(resultadoRequestDTO.partidaId())
                .orElseThrow(() -> new NotFoundException("Partida não encontrada com ID: " + resultadoRequestDTO.partidaId()));

        // Se a partida do resultado for alterada, devemos verificar se a nova partida já tem resultado
        if (!resultadoExistente.getPartida().getId().equals(novaPartida.getId())) {
            if (novaPartida.getResultado() != null) {
                throw new IllegalArgumentException("A nova partida com ID " + resultadoRequestDTO.partidaId() + " já possui um resultado associado.");
            }
            // Desvincular do resultado antigo e vincular ao novo
            resultadoExistente.getPartida().setResultado(null); // Desvincula o OneToOne no lado da Partida antiga
            resultadoExistente.setPartida(novaPartida); // Seta a nova partida
            novaPartida.setResultado(resultadoExistente); // Seta o resultado na nova partida
        }

        resultadoExistente.setNumGolsMandante(resultadoRequestDTO.golsTimeCasa());
        resultadoExistente.setNumGolsVisitante(resultadoRequestDTO.golsTimeVisitante());

        return resultadoRepository.save(resultadoExistente);
    }

    @Transactional
    public void excluir(Integer id) {
        Resultado resultado = buscarPorId(id);
        // Ao excluir o resultado, também desvinculamos da partida para evitar problemas no OneToOne
        if (resultado.getPartida() != null) {
            resultado.getPartida().setResultado(null);
        }
        resultadoRepository.delete(resultado);
    }
}