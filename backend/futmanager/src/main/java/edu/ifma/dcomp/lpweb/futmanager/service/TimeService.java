package edu.ifma.dcomp.lpweb.futmanager.service;

// Corrigido: pacotes de importação para 'dcomp' em vez de 'decomp'
import edu.ifma.dcomp.lpweb.futmanager.dto.time.TimeRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.time.TimeResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.model.Campeonato;
import edu.ifma.dcomp.lpweb.futmanager.model.Estadio;
import edu.ifma.dcomp.lpweb.futmanager.model.Jogador;
import edu.ifma.dcomp.lpweb.futmanager.model.Time;
import edu.ifma.dcomp.lpweb.futmanager.repository.CampeonatoRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.EstadioRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.TimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TimeService {

    @Autowired
    private TimeRepository timeRepository;

    @Autowired
    private EstadioRepository estadioRepository;

    @Autowired
    private CampeonatoRepository campeonatoRepository;

    // Métodos de conversão DTO <-> Entidade

    private Time toEntity(TimeRequestDTO dto) {
        Time time = new Time();
        time.setNome(dto.nome()); // Corrigido: dto.Nome() para dto.nome()
        time.setAbreviacao(dto.abreviacao()); // Corrigido: dto.Abreviacao() para dto.abreviacao()
        time.setFundacao(dto.fundacao()); // Corrigido: dto.Fundacao() para dto.fundacao()
        time.setCidade(dto.cidade()); // Corrigido: dto.Cidade() para dto.cidade()
        time.setEstado(dto.estado()); // Corrigido: dto.Estado() para dto.estado()

        // Buscar e setar o Estádio
        estadioRepository.findById(dto.estadioId()) // Corrigido: dto.EstadioId() para dto.estadioId()
                .ifPresentOrElse(time::setEstadio, () -> {
                    throw new RuntimeException("Estádio com ID " + dto.estadioId() + " não encontrado.");
                });

        // Buscar e setar os Campeonatos (ManyToMany)
        Set<Campeonato> campeonatos = new HashSet<>();
        if (dto.campeonatoIds() != null && !dto.campeonatoIds().isEmpty()) { // Corrigido: dto.getCampeonatoIds() para dto.campeonatoIds()
            for (Integer campeonatoId : dto.campeonatoIds()) { // Corrigido: dto.getCampeonatoIds() para dto.campeonatoIds()
                campeonatoRepository.findById(campeonatoId)
                        .ifPresentOrElse(campeonatos::add, () -> {
                            throw new RuntimeException("Campeonato com ID " + campeonatoId + " não encontrado para associação ao Time.");
                        });
            }
        }
        time.setCampeonatos(campeonatos); // Isso gerenciará a tabela de junção

        return time;
    }

    private TimeResponseDTO toResponseDTO(Time time) {
        // Corrigido: Instanciação do record usando construtor canônico e acesso a campos
        // Não use new TimeResponseDTO() e depois setters.

        // Mapear Estádio para EstadioInfoDTO
        TimeResponseDTO.EstadioInfoDTO estadioInfoDTO = null;
        if (time.getEstadio() != null) {
            estadioInfoDTO = new TimeResponseDTO.EstadioInfoDTO( // Corrigido: Usando TimeResponseDTO.EstadioInfoDTO
                    time.getEstadio().getId(),
                    time.getEstadio().getNome()
            );
        }

        // Mapear Jogadores para JogadorInfoDTO (evitar ciclo infinito)
        Set<TimeResponseDTO.JogadorInfoDTO> jogadorInfoDTOs = new HashSet<>();
        if (time.getJogadores() != null) {
            jogadorInfoDTOs = time.getJogadores().stream()
                    .map(jogador -> new TimeResponseDTO.JogadorInfoDTO( // Instanciação correta do record aninhado
                            jogador.getId(),
                            jogador.getNome(),
                            jogador.getPosicao()
                    ))
                    .collect(Collectors.toSet());
        }

        // Mapear Campeonatos para CampeonatoInfoDTO (evitar ciclo infinito)
        Set<TimeResponseDTO.CampeonatoInfoDTO> campeonatoInfoDTOs = new HashSet<>();
        if (time.getCampeonatos() != null) {
            campeonatoInfoDTOs = time.getCampeonatos().stream()
                    .map(campeonato -> new TimeResponseDTO.CampeonatoInfoDTO( // Instanciação correta do record aninhado
                            campeonato.getId(),
                            campeonato.getNome(),
                            campeonato.getAno()
                    ))
                    .collect(Collectors.toSet());
        }

        return new TimeResponseDTO( // Instanciação correta do record principal
                time.getId(),
                time.getNome(),
                time.getAbreviacao(),
                time.getFundacao(),
                time.getCidade(),
                time.getEstado(),
                estadioInfoDTO, // Passa a instância (ou null)
                jogadorInfoDTOs,
                campeonatoInfoDTOs
        );
    }


    // Métodos de Serviço (CRUD)

    public List<TimeResponseDTO> findAll() {
        return timeRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<TimeResponseDTO> findById(Integer id) {
        return timeRepository.findById(id)
                .map(this::toResponseDTO);
    }

    @Transactional
    public TimeResponseDTO save(TimeRequestDTO timeDTO) {
        Time time = toEntity(timeDTO);

        // Regra de negócio: Abreviacao deve ser única
        Optional<Time> existingTime = timeRepository.findByAbreviacao(time.getAbreviacao());
        if (existingTime.isPresent() && (time.getId() == null || !existingTime.get().getId().equals(time.getId()))) { // Adicionado verificação para novos times
            throw new RuntimeException("Já existe um time com a abreviação: " + time.getAbreviacao());
        }

        // Outras regras de negócio aqui, se houver

        Time savedTime = timeRepository.save(time);
        return toResponseDTO(savedTime);
    }

    @Transactional
    public void deleteById(Integer id) {
        if (!timeRepository.existsById(id)) {
            throw new RuntimeException("Time não encontrado com ID: " + id);
        }
        // Em um ambiente de produção, considere verificar dependências (jogadores, partidas, campeonatos)
        // antes de permitir a exclusão direta, ou configurar CascadeType.REMOVE apropriadamente.
        timeRepository.deleteById(id);
    }

    @Transactional
    public TimeResponseDTO update(Integer id, TimeRequestDTO timeDetalhesDTO) {
        return timeRepository.findById(id)
                .map(timeExistente -> {
                    timeExistente.setNome(timeDetalhesDTO.nome()); // Corrigido
                    timeExistente.setAbreviacao(timeDetalhesDTO.abreviacao()); // Corrigido
                    timeExistente.setFundacao(timeDetalhesDTO.fundacao()); // Corrigido
                    timeExistente.setCidade(timeDetalhesDTO.cidade()); // Corrigido
                    timeExistente.setEstado(timeDetalhesDTO.estado()); // Corrigido

                    // Atualizar Estádio
                    estadioRepository.findById(timeDetalhesDTO.estadioId()) // Corrigido
                            .ifPresentOrElse(timeExistente::setEstadio, () -> {
                                throw new RuntimeException("Estádio com ID " + timeDetalhesDTO.estadioId() + " não encontrado para atualização.");
                            });

                    // Atualizar Campeonatos (ManyToMany)
                    Set<Campeonato> novosCampeonatos = new HashSet<>();
                    if (timeDetalhesDTO.campeonatoIds() != null && !timeDetalhesDTO.campeonatoIds().isEmpty()) { // Corrigido
                        for (Integer campeonatoId : timeDetalhesDTO.campeonatoIds()) { // Corrigido
                            campeonatoRepository.findById(campeonatoId)
                                    .ifPresentOrElse(novosCampeonatos::add, () -> {
                                        throw new RuntimeException("Campeonato com ID " + campeonatoId + " não encontrado para atualização de associação ao Time.");
                                    });
                        }
                    }
                    timeExistente.setCampeonatos(novosCampeonatos); // Isso vai gerenciar a tabela de junção

                    // Regra de negócio: Abreviacao deve ser única (e não ser o próprio time)
                    Optional<Time> existingTime = timeRepository.findByAbreviacao(timeExistente.getAbreviacao());
                    if (existingTime.isPresent() && !existingTime.get().getId().equals(id)) {
                        throw new RuntimeException("Já existe outro time com a abreviação: " + timeExistente.getAbreviacao());
                    }

                    Time updatedTime = timeRepository.save(timeExistente);
                    return toResponseDTO(updatedTime);
                }).orElseThrow(() -> new RuntimeException("Time não encontrado com ID: " + id));
    }
}