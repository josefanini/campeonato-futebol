package edu.ifma.dcomp.lpweb.futmanager.repository;

import edu.ifma.dcomp.lpweb.futmanager.model.Campeonato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CampeonatoRepository extends JpaRepository<Campeonato, Integer> {
    // Spring Data JPA já fornece os métodos CRUD básicos automaticamente.
    // Você pode adicionar métodos de consulta personalizados aqui, se precisar,
    // por exemplo:
    // Optional<Campeonato> findByNomeAndAno(String nome, Integer ano);
    // List<Campeonato> findByAno(Integer ano);

    // Adicionado para validar unicidade de nome e ano
    Optional<Campeonato> findByNomeAndAno(String nome, Integer ano);
}