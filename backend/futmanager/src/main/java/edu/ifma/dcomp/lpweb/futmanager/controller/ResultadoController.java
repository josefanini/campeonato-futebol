package edu.ifma.dcomp.lpweb.futmanager.controller;

import edu.ifma.dcomp.lpweb.futmanager.dto.resultado.ResultadoRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.resultado.ResultadoResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.model.Partida;
import edu.ifma.dcomp.lpweb.futmanager.model.Resultado;
import edu.ifma.dcomp.lpweb.futmanager.service.ResultadoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/resultados")
@CrossOrigin(origins = "http://localhost:3000")
public class ResultadoController {

    private final ResultadoService resultadoService;

    // Injeção de dependência via construtor (melhor prática)
    public ResultadoController(ResultadoService resultadoService) {
        this.resultadoService = resultadoService;
    }

    // Método de conversão de Entidade para DTO de Resposta
    private ResultadoResponseDTO toResponseDTO(Resultado resultado) {
        ResultadoResponseDTO.PartidaInfoDTO partidaInfoDTO = null;
        if (resultado.getPartida() != null) {
            Partida partida = resultado.getPartida();
            partidaInfoDTO = new ResultadoResponseDTO.PartidaInfoDTO(
                    partida.getId(),
                    partida.getData(),
                    partida.getHora(),
                    partida.getTimeMandante() != null ? partida.getTimeMandante().getAbreviacao() : null,
                    partida.getTimeVisitante() != null ? partida.getTimeVisitante().getAbreviacao() : null
            );
        }

        return new ResultadoResponseDTO(
                resultado.getId(),
                resultado.getNumGolsMandante(),
                resultado.getNumGolsVisitante(),
                partidaInfoDTO
        );
    }

    // Endpoint para listar todos os resultados (com paginação)
    // GET http://localhost:8081/api/resultados?page=0&size=10
    @GetMapping({"", "/"})
    public ResponseEntity<List<ResultadoResponseDTO>> getAllResultados(Pageable pageable) {
        Page<Resultado> resultadosPage = resultadoService.buscarTodos(pageable);
        List<ResultadoResponseDTO> resultadosDTO = resultadosPage.getContent().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(resultadosDTO);
    }

    // Endpoint para buscar um resultado por ID
    // GET http://localhost:8081/api/resultados/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ResultadoResponseDTO> getResultadoById(@PathVariable Integer id) {
        Resultado resultado = resultadoService.buscarPorId(id); // O serviço já lança NotFoundException
        return ResponseEntity.ok(toResponseDTO(resultado));
    }

    // Endpoint para criar um novo resultado
    // POST http://localhost:8081/api/resultados
    // Corpo da requisição (JSON):
    // {
    //    "golsTimeCasa": 2,
    //    "golsTimeVisitante": 1,
    //    "partidaId": 1 // ID de uma partida existente que NÃO tenha resultado ainda
    // }
    @PostMapping
    public ResponseEntity<ResultadoResponseDTO> createResultado(@Valid @RequestBody ResultadoRequestDTO resultadoDTO) {
        Resultado savedResultado = resultadoService.salvar(resultadoDTO); // Serviço retorna entidade
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(savedResultado));
    }

    // Endpoint para atualizar um resultado existente
    // PUT http://localhost:8081/api/resultados/{id}
    // Corpo da requisição (JSON):
    // {
    //    "golsTimeCasa": 3,
    //    "golsTimeVisitante": 2,
    //    "partidaId": 1 // Deve ser o mesmo ID da partida ou um novo ID de partida SEM resultado
    // }
    @PutMapping("/{id}")
    public ResponseEntity<ResultadoResponseDTO> updateResultado(@PathVariable Integer id, @Valid @RequestBody ResultadoRequestDTO resultadoDTO) {
        Resultado updatedResultado = resultadoService.atualizar(id, resultadoDTO); // Serviço retorna entidade
        return ResponseEntity.ok(toResponseDTO(updatedResultado));
    }

    // Endpoint para deletar um resultado por ID
    // DELETE http://localhost:8081/api/resultados/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResultado(@PathVariable Integer id) {
        resultadoService.excluir(id); // Serviço não retorna nada
        return ResponseEntity.noContent().build();
    }
}