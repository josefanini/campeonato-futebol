package edu.ifma.dcomp.lpweb.futmanager.service;

import edu.ifma.dcomp.lpweb.futmanager.dto.partida.PartidaRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.exception.NotFoundException; // Certifique-se que esta classe existe
import edu.ifma.dcomp.lpweb.futmanager.model.Campeonato;
import edu.ifma.dcomp.lpweb.futmanager.model.Estadio;
import edu.ifma.dcomp.lpweb.futmanager.model.Partida;
import edu.ifma.dcomp.lpweb.futmanager.model.Time;
import edu.ifma.dcomp.lpweb.futmanager.repository.CampeonatoRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.EstadioRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.PartidaRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.TimeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class PartidaService {

    private final PartidaRepository partidaRepository;
    private final TimeRepository timeRepository;
    private final EstadioRepository estadioRepository;
    private final CampeonatoRepository campeonatoRepository;

    // Injeção de dependência via construtor (melhor prática)
    public PartidaService(PartidaRepository partidaRepository,
                          TimeRepository timeRepository,
                          EstadioRepository estadioRepository,
                          CampeonatoRepository campeonatoRepository) {
        this.partidaRepository = partidaRepository;
        this.timeRepository = timeRepository;
        this.estadioRepository = estadioRepository;
        this.campeonatoRepository = campeonatoRepository;
    }

    // NOVO MÉTODO: Para listar todas as partidas com paginação
    public Page<Partida> buscarTodos(Pageable pageable) {
        return partidaRepository.findAll(pageable);
    }

    @Transactional
    public Partida salvar(PartidaRequestDTO partidaRequestDTO) {
        Time timeMandante = timeRepository.findById(partidaRequestDTO.timeMandanteId())
                .orElseThrow(() -> new NotFoundException("Time mandante não encontrado com ID: " + partidaRequestDTO.timeMandanteId()));

        Time timeVisitante = timeRepository.findById(partidaRequestDTO.timeVisitanteId())
                .orElseThrow(() -> new NotFoundException("Time visitante não encontrado com ID: " + partidaRequestDTO.timeVisitanteId()));

        Estadio estadio = estadioRepository.findById(partidaRequestDTO.estadioId())
                .orElseThrow(() -> new NotFoundException("Estádio não encontrado com ID: " + partidaRequestDTO.estadioId()));

        Campeonato campeonato = campeonatoRepository.findById(partidaRequestDTO.campeonatoId())
                .orElseThrow(() -> new NotFoundException("Campeonato não encontrado com ID: " + partidaRequestDTO.campeonatoId()));

        // Validação: Times não podem ser iguais
        if (timeMandante.equals(timeVisitante)) {
            throw new IllegalArgumentException("Time mandante e time visitante não podem ser o mesmo time.");
        }

        // Validação: Verifique se o estádio pertence a um dos times (regra de negócio opcional, mas comum)
        // Isso pode ser uma regra mais flexível, se o estádio for "neutro"
        // if (!timeMandante.getEstadio().equals(estadio) && !timeVisitante.getEstadio().equals(estadio)) {
        //     throw new IllegalArgumentException("A partida deve ser jogada no estádio de um dos times envolvidos ou em um estádio neutro pré-definido.");
        // }

        Partida partida = new Partida();
        partida.setData(partidaRequestDTO.data());
        partida.setHora(partidaRequestDTO.hora());
        partida.setTimeMandante(timeMandante);
        partida.setTimeVisitante(timeVisitante);
        partida.setEstadio(estadio);
        partida.setCampeonato(campeonato); // Vincula a partida ao campeonato

        // Adiciona a partida às coleções do campeonato, times e estádio
        // O mapeamento @ManyToOne já gerencia a FK na tabela 'partidas',
        // mas atualizar as coleções no lado @OneToMany/@ManyToMany garante a consistência bidirecional
        campeonato.getPartidas().add(partida);
        timeMandante.getPartidasMandante().add(partida);
        timeVisitante.getPartidasVisitante().add(partida);
        estadio.getPartidas().add(partida); // Se você tiver uma coleção de partidas em Estadio

        return partidaRepository.save(partida);
    }

    public Partida buscarPorId(Integer id) {
        return partidaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Partida não encontrada com ID: " + id));
    }

    @Transactional
    public Partida atualizar(Integer id, PartidaRequestDTO partidaRequestDTO) {
        Partida partidaExistente = buscarPorId(id);

        Time novoTimeMandante = timeRepository.findById(partidaRequestDTO.timeMandanteId())
                .orElseThrow(() -> new NotFoundException("Novo time mandante não encontrado com ID: " + partidaRequestDTO.timeMandanteId()));

        Time novoTimeVisitante = timeRepository.findById(partidaRequestDTO.timeVisitanteId())
                .orElseThrow(() -> new NotFoundException("Novo time visitante não encontrado com ID: " + partidaRequestDTO.timeVisitanteId()));

        Estadio novoEstadio = estadioRepository.findById(partidaRequestDTO.estadioId())
                .orElseThrow(() -> new NotFoundException("Novo estádio não encontrado com ID: " + partidaRequestDTO.estadioId()));

        Campeonato novoCampeonato = campeonatoRepository.findById(partidaRequestDTO.campeonatoId())
                .orElseThrow(() -> new NotFoundException("Novo campeonato não encontrado com ID: " + partidaRequestDTO.campeonatoId()));


        // Validação: Times não podem ser iguais
        if (novoTimeMandante.equals(novoTimeVisitante)) {
            throw new IllegalArgumentException("Time mandante e time visitante não podem ser o mesmo time.");
        }

        // Se houver mudanças nos relacionamentos, atualize as coleções antigas
        if (!partidaExistente.getTimeMandante().equals(novoTimeMandante)) {
            partidaExistente.getTimeMandante().getPartidasMandante().remove(partidaExistente);
        }
        if (!partidaExistente.getTimeVisitante().equals(novoTimeVisitante)) {
            partidaExistente.getTimeVisitante().getPartidasVisitante().remove(partidaExistente);
        }
        if (!partidaExistente.getEstadio().equals(novoEstadio)) {
            // Se Estadio tiver uma lista de Partidas, remova de lá também
            // partidaExistente.getEstadio().getPartidas().remove(partidaExistente);
        }
        if (!partidaExistente.getCampeonato().equals(novoCampeonato)) {
            partidaExistente.getCampeonato().getPartidas().remove(partidaExistente);
        }


        partidaExistente.setData(partidaRequestDTO.data());
        partidaExistente.setHora(partidaRequestDTO.hora());
        partidaExistente.setTimeMandante(novoTimeMandante);
        partidaExistente.setTimeVisitante(novoTimeVisitante);
        partidaExistente.setEstadio(novoEstadio);
        partidaExistente.setCampeonato(novoCampeonato); // Atualiza o campeonato

        // Adiciona a partida às novas coleções
        novoTimeMandante.getPartidasMandante().add(partidaExistente);
        novoTimeVisitante.getPartidasVisitante().add(partidaExistente);
        // novoEstadio.getPartidas().add(partidaExistente); // Se Estadio tiver uma lista de Partidas
        novoCampeonato.getPartidas().add(partidaExistente);


        return partidaRepository.save(partidaExistente);
    }

    @Transactional
    public void excluir(Integer id) {
        Partida partida = buscarPorId(id);

        // Desvincula a partida do resultado antes de excluir (se houver)
        if (partida.getResultado() != null) {
            partida.getResultado().setPartida(null); // Desvincula o resultado
        }

        // Desvincular de outros relacionamentos Many-to-One
        if (partida.getTimeMandante() != null) {
            partida.getTimeMandante().getPartidasMandante().remove(partida);
        }
        if (partida.getTimeVisitante() != null) {
            partida.getTimeVisitante().getPartidasVisitante().remove(partida);
        }
        if (partida.getEstadio() != null) {
            // Se Estadio tiver uma coleção de partidas, desvincule aqui
            // partida.getEstadio().getPartidas().remove(partida);
        }
        if (partida.getCampeonato() != null) {
            partida.getCampeonato().getPartidas().remove(partida);
        }

        partidaRepository.delete(partida);
    }
}