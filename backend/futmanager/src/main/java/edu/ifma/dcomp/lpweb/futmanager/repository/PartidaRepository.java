package edu.ifma.dcomp.lpweb.futmanager.repository;

import edu.ifma.dcomp.lpweb.futmanager.model.Partida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartidaRepository extends JpaRepository<Partida, Integer> {
    // Spring Data JPA já fornece os métodos CRUD básicos automaticamente.
    // Você pode adicionar métodos de consulta personalizados aqui, se precisar,
    // por exemplo:
    // List<Partida> findByEstadio(Estadio estadio);
    // List<Partida> findByTimeCasaOrTimeVisitante(Time timeCasa, Time timeVisitante);
    // List<Partida> findByDataBetween(LocalDate startDate, LocalDate endDate);
}