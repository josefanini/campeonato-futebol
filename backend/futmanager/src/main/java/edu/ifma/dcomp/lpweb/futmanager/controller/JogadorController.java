package edu.ifma.dcomp.lpweb.futmanager.controller;

import edu.ifma.dcomp.lpweb.futmanager.dto.jogador.JogadorRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.jogador.JogadorResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.service.JogadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jogadores")
@CrossOrigin(origins = "http://localhost:3000")
public class JogadorController {

    @Autowired
    private JogadorService jogadorService;

    // Endpoint para listar todos os jogadores
    // GET http://localhost:8081/api/jogadores
    @GetMapping({"","/"})
    public ResponseEntity<List<JogadorResponseDTO>> getAllJogadores() {
        List<JogadorResponseDTO> jogadores = jogadorService.findAll();
        return ResponseEntity.ok(jogadores);
    }

    // Endpoint para buscar um jogador por ID
    // GET http://localhost:8081/api/jogadores/{id}
    @GetMapping("/{id}")
    public ResponseEntity<JogadorResponseDTO> getJogadorById(@PathVariable Integer id) {
        Optional<JogadorResponseDTO> jogador = jogadorService.findById(id);
        return jogador.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para criar um novo jogador
    // POST http://localhost:8081/api/jogadores
    // Corpo da requisição (JSON):
    // {
    //    "nome": "Neymar Jr.",
    //    "dataNascimento": "1992-02-05",
    //    "posicao": "Atacante",
    //    "timeId": 1 // ID de um time existente
    // }
    @PostMapping
    public ResponseEntity<JogadorResponseDTO> createJogador(@Valid @RequestBody JogadorRequestDTO jogadorDTO) {
        JogadorResponseDTO savedJogador = jogadorService.save(jogadorDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedJogador);
    }

    // Endpoint para atualizar um jogador existente
    // PUT http://localhost:8081/api/jogadores/{id}
    // Corpo da requisição (JSON):
    // {
    //    "nome": "Neymar da Silva Santos Júnior",
    //    "dataNascimento": "1992-02-05",
    //    "posicao": "Ponta Esquerda",
    //    "timeId": 2 // Pode mudar o time
    // }
    @PutMapping("/{id}")
    public ResponseEntity<JogadorResponseDTO> updateJogador(@PathVariable Integer id, @Valid @RequestBody JogadorRequestDTO jogadorDTO) {
        JogadorResponseDTO updatedJogador = jogadorService.update(id, jogadorDTO);
        return ResponseEntity.ok(updatedJogador);
    }

    // Endpoint para deletar um jogador por ID
    // DELETE http://localhost:8081/api/jogadores/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJogador(@PathVariable Integer id) {
        jogadorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}