package edu.ifma.dcomp.lpweb.futmanager.service;

import edu.ifma.dcomp.lpweb.futmanager.dto.jogador.JogadorRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.jogador.JogadorResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.model.Jogador;
import edu.ifma.dcomp.lpweb.futmanager.model.Time;
import edu.ifma.dcomp.lpweb.futmanager.repository.JogadorRepository;
import edu.ifma.dcomp.lpweb.futmanager.repository.TimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JogadorService {

    @Autowired
    private JogadorRepository jogadorRepository;

    @Autowired
    private TimeRepository timeRepository;

    // Métodos de conversão DTO <-> Entidade

    private Jogador toEntity(JogadorRequestDTO dto) {
        Jogador jogador = new Jogador();
        jogador.setNome(dto.nome());
        jogador.setDataNascimento(dto.dataNascimento());
        jogador.setPosicao(dto.posicao());

        timeRepository.findById(dto.timeId())
                .ifPresentOrElse(jogador::setTime, () -> {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Time com ID " + dto.timeId() + " não encontrado para associar ao jogador.");
                });
        return jogador;
    }

    private JogadorResponseDTO toResponseDTO(Jogador jogador) {
        JogadorResponseDTO.TimeInfoDTO timeInfoDTO = null;
        if (jogador.getTime() != null) {
            timeInfoDTO = new JogadorResponseDTO.TimeInfoDTO(
                    jogador.getTime().getId(),
                    jogador.getTime().getNome(),
                    jogador.getTime().getAbreviacao()
            );
        }

        return new JogadorResponseDTO(
                jogador.getId(),
                jogador.getNome(),
                jogador.getDataNascimento(),
                jogador.getPosicao(),
                timeInfoDTO
        );
    }

    // Métodos de Serviço (CRUD)

    public List<JogadorResponseDTO> findAll() {
        return jogadorRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<JogadorResponseDTO> findById(Integer id) {
        return jogadorRepository.findById(id)
                .map(this::toResponseDTO);
    }

    @Transactional
    public JogadorResponseDTO save(JogadorRequestDTO jogadorDTO) {
        Jogador jogador = toEntity(jogadorDTO);
        Jogador savedJogador = jogadorRepository.save(jogador);
        return toResponseDTO(savedJogador);
    }

    @Transactional
    public void deleteById(Integer id) {
        if (!jogadorRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogador não encontrado com ID: " + id);
        }
        jogadorRepository.deleteById(id);
    }

    @Transactional
    public JogadorResponseDTO update(Integer id, JogadorRequestDTO jogadorDetalhesDTO) {
        return jogadorRepository.findById(id)
                .map(jogadorExistente -> {
                    jogadorExistente.setNome(jogadorDetalhesDTO.nome());
                    jogadorExistente.setDataNascimento(jogadorDetalhesDTO.dataNascimento());
                    jogadorExistente.setPosicao(jogadorDetalhesDTO.posicao());

                    timeRepository.findById(jogadorDetalhesDTO.timeId())
                            .ifPresentOrElse(jogadorExistente::setTime, () -> {
                                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Time com ID " + jogadorDetalhesDTO.timeId() + " não encontrado para atualização do jogador.");
                            });

                    Jogador updatedJogador = jogadorRepository.save(jogadorExistente);
                    return toResponseDTO(updatedJogador);
                }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogador não encontrado com ID: " + id));
    }
}