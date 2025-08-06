package edu.ifma.dcomp.lpweb.futmanager.service;

import edu.ifma.dcomp.lpweb.futmanager.dto.estadio.EstadioRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.estadio.EstadioResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.model.Estadio;
import edu.ifma.dcomp.lpweb.futmanager.model.Time; // Importe Time
import edu.ifma.dcomp.lpweb.futmanager.repository.EstadioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class EstadioService {

    @Autowired
    private EstadioRepository estadioRepository;

    // Métodos de conversão DTO <-> Entidade

    private Estadio toEntity(EstadioRequestDTO dto) {
        Estadio estadio = new Estadio();
        estadio.setNome(dto.nome());
        estadio.setCidade(dto.cidade());
        estadio.setEstado(dto.estado());
        estadio.setCapacidade(dto.capacidade());
        return estadio;
    }

    private EstadioResponseDTO toResponseDTO(Estadio estadio) {
        // Mapear Times para TimeInfoDTO
        Set<EstadioResponseDTO.TimeInfoDTO> timeInfoDTOs = new HashSet<>();
        if (estadio.getTimes() != null) {
            timeInfoDTOs = estadio.getTimes().stream()
                    .map(time -> new EstadioResponseDTO.TimeInfoDTO(
                            time.getId(),
                            time.getNome(),
                            time.getAbreviacao()
                    ))
                    .collect(Collectors.toSet());
        }

        return new EstadioResponseDTO(
                estadio.getId(),
                estadio.getNome(),
                estadio.getCidade(),
                estadio.getEstado(),
                estadio.getCapacidade(),
                timeInfoDTOs // Passe o Set de TimeInfoDTOs aqui
        );
    }

    // Métodos de Serviço (CRUD)

    public List<EstadioResponseDTO> findAll() {
        return estadioRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<EstadioResponseDTO> findById(Integer id) {
        return estadioRepository.findById(id)
                .map(this::toResponseDTO);
    }

    @Transactional
    public EstadioResponseDTO save(EstadioRequestDTO estadioDTO) {
        Estadio estadio = toEntity(estadioDTO);

        // Regra de Negócio: Nome, cidade e estado devem ser únicos para um estádio
        Optional<Estadio> existingEstadio = estadioRepository.findByNomeAndCidadeAndEstado(
                estadio.getNome(), estadio.getCidade(), estadio.getEstado());

        if (existingEstadio.isPresent()) {
            throw new RuntimeException("Já existe um estádio com este nome, cidade e estado: " +
                    estadio.getNome() + " - " + estadio.getCidade() + "/" + estadio.getEstado());
        }

        Estadio savedEstadio = estadioRepository.save(estadio);
        return toResponseDTO(savedEstadio);
    }

    @Transactional
    public void deleteById(Integer id) {
        if (!estadioRepository.existsById(id)) {
            throw new RuntimeException("Estádio não encontrado com ID: " + id);
        }
        // Em um ambiente de produção, considere verificar dependências (times, partidas)
        // antes de permitir a exclusão direta, ou configurar CascadeType.REMOVE apropriadamente.
        estadioRepository.deleteById(id);
    }

    @Transactional
    public EstadioResponseDTO update(Integer id, EstadioRequestDTO estadioDetalhesDTO) {
        return estadioRepository.findById(id)
                .map(estadioExistente -> {
                    estadioExistente.setNome(estadioDetalhesDTO.nome());
                    estadioExistente.setCidade(estadioDetalhesDTO.cidade());
                    estadioExistente.setEstado(estadioDetalhesDTO.estado());
                    estadioExistente.setCapacidade(estadioDetalhesDTO.capacidade());

                    // Regra de Negócio: Nome, cidade e estado devem ser únicos (exceto para o próprio estádio)
                    Optional<Estadio> existingEstadio = estadioRepository.findByNomeAndCidadeAndEstado(
                            estadioExistente.getNome(), estadioExistente.getCidade(), estadioExistente.getEstado());

                    if (existingEstadio.isPresent() && !existingEstadio.get().getId().equals(id)) {
                        throw new RuntimeException("Já existe outro estádio com este nome, cidade e estado: " +
                                estadioExistente.getNome() + " - " + estadioExistente.getCidade() + "/" + estadioExistente.getEstado());
                    }

                    Estadio updatedEstadio = estadioRepository.save(estadioExistente);
                    return toResponseDTO(updatedEstadio);
                }).orElseThrow(() -> new RuntimeException("Estádio não encontrado com ID: " + id));
    }
}