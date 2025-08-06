package edu.ifma.dcomp.lpweb.futmanager.service;

import edu.ifma.dcomp.lpweb.futmanager.dto.campeonato.CampeonatoRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.exception.NotFoundException;
import edu.ifma.dcomp.lpweb.futmanager.model.Campeonato;
import edu.ifma.dcomp.lpweb.futmanager.model.Partida;
import edu.ifma.dcomp.lpweb.futmanager.model.Time;
import edu.ifma.dcomp.lpweb.futmanager.repository.CampeonatoRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.PartidaRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.TimeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CampeonatoService {

    private final CampeonatoRepository campeonatoRepository;
    private final TimeRepository timeRepository; // Injetar TimeRepository para buscar times
    private final PartidaRepository partidaRepository; // Injetar PartidaRepository para buscar partidas

    public CampeonatoService(CampeonatoRepository campeonatoRepository,
                             TimeRepository timeRepository,
                             PartidaRepository partidaRepository) {
        this.campeonatoRepository = campeonatoRepository;
        this.timeRepository = timeRepository;
        this.partidaRepository = partidaRepository;
    }

    // NOVO MÉTODO: Para listar todos os campeonatos com paginação
    public Page<Campeonato> buscarTodos(Pageable pageable) {
        return campeonatoRepository.findAll(pageable);
    }

    @Transactional
    public Campeonato salvar(CampeonatoRequestDTO campeonatoRequestDTO) {
        Campeonato campeonato = new Campeonato();
        campeonato.setNome(campeonatoRequestDTO.nome());
        campeonato.setAno(campeonatoRequestDTO.ano());

        // Associar Times
        if (campeonatoRequestDTO.timeIds() != null && !campeonatoRequestDTO.timeIds().isEmpty()) {
            Set<Time> times = new HashSet<>();
            for (Integer timeId : campeonatoRequestDTO.timeIds()) {
                Time time = timeRepository.findById(timeId)
                        .orElseThrow(() -> new NotFoundException("Time não encontrado com ID: " + timeId));
                times.add(time);
            }
            campeonato.setTimes(times);
        } else {
            campeonato.setTimes(new HashSet<>()); // Garante que a coleção não seja nula
        }

        // Associar Partidas (se houver IDs fornecidos e se a partida não estiver já associada a outro campeonato)
        if (campeonatoRequestDTO.partidaIds() != null && !campeonatoRequestDTO.partidaIds().isEmpty()) {
            Set<Partida> partidas = new HashSet<>();
            for (Integer partidaId : campeonatoRequestDTO.partidaIds()) {
                Partida partida = partidaRepository.findById(partidaId)
                        .orElseThrow(() -> new NotFoundException("Partida não encontrada com ID: " + partidaId));

                // Validação para garantir que a partida não está vinculada a outro campeonato
                if (partida.getCampeonato() != null && !partida.getCampeonato().getId().equals(campeonato.getId())) {
                    throw new IllegalArgumentException("A partida com ID " + partidaId + " já está associada ao campeonato ID " + partida.getCampeonato().getId() + ".");
                }
                partida.setCampeonato(campeonato); // Vincula a partida a este campeonato
                partidas.add(partida);
            }
            campeonato.setPartidas(partidas);
        } else {
            campeonato.setPartidas(new HashSet<>()); // Garante que a coleção não seja nula
        }

        return campeonatoRepository.save(campeonato);
    }

    // Método já existente: buscarTodos(Pageable pageable) acima

    public Campeonato buscarPorId(Integer id) {
        return campeonatoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Campeonato não encontrado com ID: " + id));
    }

    @Transactional
    public Campeonato atualizar(Integer id, CampeonatoRequestDTO campeonatoRequestDTO) {
        Campeonato campeonatoExistente = buscarPorId(id);

        campeonatoExistente.setNome(campeonatoRequestDTO.nome());
        campeonatoExistente.setAno(campeonatoRequestDTO.ano());

        // Atualizar Times (Many-to-Many)
        // Coleta os IDs dos times atuais para facilitar a comparação
        Set<Integer> currentTeamIds = campeonatoExistente.getTimes().stream()
                .map(Time::getId)
                .collect(Collectors.toSet());

        // Times a adicionar
        Set<Integer> teamIdsToAdd = new HashSet<>(Optional.ofNullable(campeonatoRequestDTO.timeIds()).orElse(new HashSet<>()));
        teamIdsToAdd.removeAll(currentTeamIds); // Remove os que já existem

        for (Integer timeId : teamIdsToAdd) {
            Time time = timeRepository.findById(timeId)
                    .orElseThrow(() -> new NotFoundException("Time para adicionar não encontrado com ID: " + timeId));
            campeonatoExistente.getTimes().add(time); // Adiciona o time ao campeonato
            time.getCampeonatos().add(campeonatoExistente); // Atualiza o outro lado do Many-to-Many
        }

        // Times a remover
        Set<Integer> teamIdsToRemove = new HashSet<>(currentTeamIds);
        teamIdsToRemove.removeAll(Optional.ofNullable(campeonatoRequestDTO.timeIds()).orElse(new HashSet<>())); // Remove os que devem permanecer

        for (Integer timeId : teamIdsToRemove) {
            Time time = timeRepository.findById(timeId)
                    .orElseThrow(() -> new NotFoundException("Time para remover não encontrado com ID: " + timeId));
            campeonatoExistente.getTimes().remove(time); // Remove o time do campeonato
            time.getCampeonatos().remove(campeonatoExistente); // Atualiza o outro lado do Many-to-Many
        }


        // Atualizar Partidas (One-to-Many)
        // Coleta os IDs das partidas atuais
        Set<Integer> currentPartidaIds = campeonatoExistente.getPartidas().stream()
                .map(Partida::getId)
                .collect(Collectors.toSet());

        // Partidas a adicionar
        Set<Integer> partidaIdsToAdd = new HashSet<>(Optional.ofNullable(campeonatoRequestDTO.partidaIds()).orElse(new HashSet<>()));
        partidaIdsToAdd.removeAll(currentPartidaIds);

        for (Integer partidaId : partidaIdsToAdd) {
            Partida partida = partidaRepository.findById(partidaId)
                    .orElseThrow(() -> new NotFoundException("Partida para adicionar não encontrada com ID: " + partidaId));
            // Validação para garantir que a partida não está vinculada a outro campeonato
            if (partida.getCampeonato() != null && !partida.getCampeonato().getId().equals(campeonatoExistente.getId())) {
                throw new IllegalArgumentException("A partida com ID " + partidaId + " já está associada ao campeonato ID " + partida.getCampeonato().getId() + ".");
            }
            campeonatoExistente.getPartidas().add(partida); // Adiciona a partida ao campeonato
            partida.setCampeonato(campeonatoExistente); // Vincula a partida a este campeonato
        }

        // Partidas a remover (desassociar)
        Set<Integer> partidaIdsToRemove = new HashSet<>(currentPartidaIds);
        partidaIdsToRemove.removeAll(Optional.ofNullable(campeonatoRequestDTO.partidaIds()).orElse(new HashSet<>()));

        for (Integer partidaId : partidaIdsToRemove) {
            Partida partida = partidaRepository.findById(partidaId)
                    .orElseThrow(() -> new NotFoundException("Partida para remover não encontrada com ID: " + partidaId));
            campeonatoExistente.getPartidas().remove(partida); // Remove a partida da coleção do campeonato
            partida.setCampeonato(null); // Desvincula a partida do campeonato (importante para One-to-Many)
        }

        return campeonatoRepository.save(campeonatoExistente);
    }

    @Transactional
    public void excluir(Integer id) {
        Campeonato campeonato = buscarPorId(id);

        // Desvincular partidas antes de excluir o campeonato
        campeonato.getPartidas().forEach(partida -> partida.setCampeonato(null));
        campeonato.getPartidas().clear(); // Limpa a coleção para garantir que a cascata funcione corretamente, se houver.

        // Desvincular times do relacionamento Many-to-Many
        // É importante que o outro lado do relacionamento (Time.campeonatos) também seja atualizado.
        for (Time time : campeonato.getTimes()) {
            time.getCampeonatos().remove(campeonato);
        }
        campeonato.getTimes().clear(); // Limpa a coleção de times do campeonato

        campeonatoRepository.delete(campeonato);
    }
}