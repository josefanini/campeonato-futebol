package edu.ifma.dcomp.lpweb.futmanager.controller;

import edu.ifma.dcomp.lpweb.futmanager.dto.partida.PartidaRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.partida.PartidaResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.model.Partida;
import edu.ifma.dcomp.lpweb.futmanager.service.PartidaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/partidas")
@CrossOrigin(origins = "http://localhost:3000")
public class PartidaController {

    private final PartidaService partidaService;

    // Injeção de dependência via construtor (melhor prática)
    public PartidaController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    // Método de conversão de Entidade para DTO de Resposta
    private PartidaResponseDTO toResponseDTO(Partida partida) {
        PartidaResponseDTO.TimeInfoDTO timeMandanteInfo = null;
        if (partida.getTimeMandante() != null) {
            timeMandanteInfo = new PartidaResponseDTO.TimeInfoDTO(
                    partida.getTimeMandante().getId(),
                    partida.getTimeMandante().getNome(),
                    partida.getTimeMandante().getAbreviacao()
            );
        }

        PartidaResponseDTO.TimeInfoDTO timeVisitanteInfo = null;
        if (partida.getTimeVisitante() != null) {
            timeVisitanteInfo = new PartidaResponseDTO.TimeInfoDTO(
                    partida.getTimeVisitante().getId(),
                    partida.getTimeVisitante().getNome(),
                    partida.getTimeVisitante().getAbreviacao()
            );
        }

        PartidaResponseDTO.EstadioInfoDTO estadioInfo = null;
        if (partida.getEstadio() != null) {
            estadioInfo = new PartidaResponseDTO.EstadioInfoDTO(
                    partida.getEstadio().getId(),
                    partida.getEstadio().getNome(),
                    partida.getEstadio().getCidade(),
                    partida.getEstadio().getEstado()
            );
        }

        PartidaResponseDTO.CampeonatoInfoDTO campeonatoInfo = null;
        if (partida.getCampeonato() != null) {
            campeonatoInfo = new PartidaResponseDTO.CampeonatoInfoDTO(
                    partida.getCampeonato().getId(),
                    partida.getCampeonato().getNome(),
                    partida.getCampeonato().getAno()
            );
        }

        PartidaResponseDTO.ResultadoInfoDTO resultadoInfo = null;
        if (partida.getResultado() != null) {
            resultadoInfo = new PartidaResponseDTO.ResultadoInfoDTO(
                    partida.getResultado().getId(),
                    partida.getResultado().getNumGolsMandante(),
                    partida.getResultado().getNumGolsVisitante()
            );
        }

        return new PartidaResponseDTO(
                partida.getId(),
                partida.getData(),
                partida.getHora(),
                timeMandanteInfo,
                timeVisitanteInfo,
                estadioInfo,
                campeonatoInfo,
                resultadoInfo
        );
    }

    // Endpoint para listar todas as partidas (com paginação)
    // GET http://localhost:8081/api/partidas?page=0&size=10
    @GetMapping({"", "/"})
    public ResponseEntity<List<PartidaResponseDTO>> getAllPartidas(Pageable pageable) {
        Page<Partida> partidasPage = partidaService.buscarTodos(pageable); // CORRIGIDO: Chamando buscarTodos
        List<PartidaResponseDTO> partidasDTO = partidasPage.getContent().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(partidasDTO);
    }

    // Endpoint para buscar uma partida por ID
    // GET http://localhost:8081/api/partidas/{id}
    @GetMapping("/{id}")
    public ResponseEntity<PartidaResponseDTO> getPartidaById(@PathVariable Integer id) {
        Partida partida = partidaService.buscarPorId(id);
        return ResponseEntity.ok(toResponseDTO(partida));
    }

    // Endpoint para criar uma nova partida
    // POST http://localhost:8081/api/partidas
    @PostMapping
    public ResponseEntity<PartidaResponseDTO> createPartida(@Valid @RequestBody PartidaRequestDTO partidaDTO) {
        Partida savedPartida = partidaService.salvar(partidaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(savedPartida));
    }

    // Endpoint para atualizar uma partida existente
    // PUT http://localhost:8081/api/partidas/{id}
    @PutMapping("/{id}")
    public ResponseEntity<PartidaResponseDTO> updatePartida(@PathVariable Integer id, @Valid @RequestBody PartidaRequestDTO partidaDTO) {
        Partida updatedPartida = partidaService.atualizar(id, partidaDTO);
        return ResponseEntity.ok(toResponseDTO(updatedPartida));
    }

    // Endpoint para deletar uma partida por ID
    // DELETE http://localhost:8081/api/partidas/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePartida(@PathVariable Integer id) {
        partidaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}