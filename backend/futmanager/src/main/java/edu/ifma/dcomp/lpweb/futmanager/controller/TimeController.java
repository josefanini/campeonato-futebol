package edu.ifma.dcomp.lpweb.futmanager.controller;

import edu.ifma.dcomp.lpweb.futmanager.dto.time.TimeRequestDTO;
import edu.ifma.dcomp.lpweb.futmanager.dto.time.TimeResponseDTO;
import edu.ifma.dcomp.lpweb.futmanager.service.TimeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/times")
@CrossOrigin(origins = "http://localhost:3000")
public class TimeController {

    @Autowired
    private TimeService timeService;

    // Endpoint para listar todos os times
    // GET http://localhost:8081/api/times
    @GetMapping({"","/"})
    public ResponseEntity<List<TimeResponseDTO>> getAllTimes() {
        List<TimeResponseDTO> times = timeService.findAll();
        return ResponseEntity.ok(times);
    }

    // Endpoint para buscar um time por ID
    // GET http://localhost:8081/api/times/{id}
    @GetMapping("/{id}")
    public ResponseEntity<TimeResponseDTO> getTimeById(@PathVariable Integer id) {
        Optional<TimeResponseDTO> time = timeService.findById(id);
        return time.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para criar um novo time
    // POST http://localhost:8081/api/times
    @PostMapping
    public ResponseEntity<TimeResponseDTO> createTime(@Valid @RequestBody TimeRequestDTO timeDTO) {
        TimeResponseDTO savedTime = timeService.save(timeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTime);
    }

    // Endpoint para atualizar um time existente
    // PUT http://localhost:8081/api/times/{id}
    @PutMapping("/{id}")
    public ResponseEntity<TimeResponseDTO> updateTime(@PathVariable Integer id, @Valid @RequestBody TimeRequestDTO timeDTO) {
        TimeResponseDTO updatedTime = timeService.update(id, timeDTO);
        return ResponseEntity.ok(updatedTime);
    }

    // Endpoint para deletar um time por ID
    // DELETE http://localhost:8081/api/times/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTime(@PathVariable Integer id) {
        timeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}