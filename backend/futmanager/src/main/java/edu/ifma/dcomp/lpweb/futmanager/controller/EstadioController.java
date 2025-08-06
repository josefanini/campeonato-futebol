package edu.ifma.dcomp.lpweb.futmanager.controller;

import edu.ifma.dcomp.lpweb.futmanager.dto.estadio.EstadioRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.estadio.EstadioResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.service.EstadioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/estadios")
@CrossOrigin(origins = "http://localhost:3000")
public class EstadioController {

    @Autowired
    private EstadioService estadioService;

    // Endpoint para listar todos os estádios
    // GET http://localhost:8081/api/estadios
    @GetMapping({"", "/"})
    public ResponseEntity<List<EstadioResponseDTO>> getAllEstadios() {
        List<EstadioResponseDTO> estadios = estadioService.findAll();
        return ResponseEntity.ok(estadios);
    }

    // Endpoint para buscar um estádio por ID
    // GET http://localhost:8081/api/estadios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EstadioResponseDTO> getEstadioById(@PathVariable Integer id) {
        Optional<EstadioResponseDTO> estadio = estadioService.findById(id);
        return estadio.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para criar um novo estádio
    // POST http://localhost:8081/api/estadios
    // Corpo da requisição (JSON):
    // {
    //    "nome": "Arena da Baixada",
    //    "cidade": "Curitiba",
    //    "estado": "PR",
    //    "capacidade": 42372
    // }
    @PostMapping
    public ResponseEntity<EstadioResponseDTO> createEstadio(@Valid @RequestBody EstadioRequestDTO estadioDTO) {
        EstadioResponseDTO savedEstadio = estadioService.save(estadioDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEstadio);
    }

    // Endpoint para atualizar um estádio existente
    // PUT http://localhost:8081/api/estadios/{id}
    // Corpo da requisição (JSON):
    // {
    //    "nome": "Ligga Arena",
    //    "cidade": "Curitiba",
    //    "estado": "PR",
    //    "capacidade": 42372
    // }
    @PutMapping("/{id}")
    public ResponseEntity<EstadioResponseDTO> updateEstadio(@PathVariable Integer id, @Valid @RequestBody EstadioRequestDTO estadioDTO) {
        EstadioResponseDTO updatedEstadio = estadioService.update(id, estadioDTO);
        return ResponseEntity.ok(updatedEstadio);
    }

    // Endpoint para deletar um estádio por ID
    // DELETE http://localhost:8081/api/estadios/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstadio(@PathVariable Integer id) {
        estadioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}