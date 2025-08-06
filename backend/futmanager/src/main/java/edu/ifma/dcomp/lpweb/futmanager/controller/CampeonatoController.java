package edu.ifma.dcomp.lpweb.futmanager.controller;

import edu.ifma.dcomp.lpweb.futmanager.dto.campeonato.CampeonatoRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.campeonato.CampeonatoResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.model.Campeonato;
import edu.ifma.dcomp.lpweb.futmanager.model.Partida;
import edu.ifma.dcomp.lpweb.futmanager.model.Time;
import edu.ifma.dcomp.lpweb.futmanager.service.CampeonatoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set; // <--- ADICIONE ESTA LINHA
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/campeonatos")
@CrossOrigin(origins = "http://localhost:3000") //para o frontend
public class CampeonatoController {

    private final CampeonatoService campeonatoService;

    // Injeção de dependência via construtor (melhor prática)
    public CampeonatoController(CampeonatoService campeonatoService) {
        this.campeonatoService = campeonatoService;
    }

    // Método de conversão de Entidade para DTO de Resposta
    private CampeonatoResponseDTO toResponseDTO(Campeonato campeonato) {
        Set<CampeonatoResponseDTO.TimeInfoDTO> timeInfos = campeonato.getTimes().stream()
                .map(time -> new CampeonatoResponseDTO.TimeInfoDTO(time.getId(), time.getNome(), time.getAbreviacao()))
                .collect(Collectors.toSet());

        Set<CampeonatoResponseDTO.PartidaInfoDTO> partidaInfos = campeonato.getPartidas().stream()
                .map(partida -> new CampeonatoResponseDTO.PartidaInfoDTO(
                        partida.getId(),
                        partida.getData(),
                        partida.getHora(),
                        partida.getTimeMandante() != null ? partida.getTimeMandante().getAbreviacao() : null,
                        partida.getTimeVisitante() != null ? partida.getTimeVisitante().getAbreviacao() : null
                ))
                .collect(Collectors.toSet());

        return new CampeonatoResponseDTO(
                campeonato.getId(),
                campeonato.getNome(),
                campeonato.getAno(),
                timeInfos,
                partidaInfos
        );
    }

    // Endpoint para listar todos os campeonatos (com paginação)
    // GET http://localhost:8081/api/campeonatos?page=0&size=10
    @GetMapping({"", "/"})
    public ResponseEntity<List<CampeonatoResponseDTO>> getAllCampeonatos(Pageable pageable) {
        Page<Campeonato> campeonatosPage = campeonatoService.buscarTodos(pageable);
        List<CampeonatoResponseDTO> campeonatosDTO = campeonatosPage.getContent().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(campeonatosDTO);
    }

    // Endpoint para buscar um campeonato por ID
    // GET http://localhost:8081/api/campeonatos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<CampeonatoResponseDTO> getCampeonatoById(@PathVariable Integer id) {
        Campeonato campeonato = campeonatoService.buscarPorId(id); // O serviço já lança NotFoundException
        return ResponseEntity.ok(toResponseDTO(campeonato));
    }

    // Endpoint para criar um novo campeonato
    // POST http://localhost:8081/api/campeonatos
    @PostMapping
    public ResponseEntity<CampeonatoResponseDTO> createCampeonato(@Valid @RequestBody CampeonatoRequestDTO campeonatoDTO) {
        Campeonato savedCampeonato = campeonatoService.salvar(campeonatoDTO); // Serviço retorna entidade
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(savedCampeonato));
    }

    // Endpoint para atualizar um campeonato existente
    // PUT http://localhost:8081/api/campeonatos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<CampeonatoResponseDTO> updateCampeonato(@PathVariable Integer id, @Valid @RequestBody CampeonatoRequestDTO campeonatoDTO) {
        Campeonato updatedCampeonato = campeonatoService.atualizar(id, campeonatoDTO); // Serviço retorna entidade
        return ResponseEntity.ok(toResponseDTO(updatedCampeonato));
    }

    // Endpoint para deletar um campeonato por ID
    // DELETE http://localhost:8081/api/campeonatos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCampeonato(@PathVariable Integer id) {
        campeonatoService.excluir(id); // Serviço não retorna nada
        return ResponseEntity.noContent().build();
    }
}