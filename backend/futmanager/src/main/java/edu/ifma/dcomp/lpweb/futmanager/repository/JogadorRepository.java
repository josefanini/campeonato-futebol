package edu.ifma.dcomp.lpweb.futmanager.repository;

import edu.ifma.dcomp.lpweb.futmanager.model.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JogadorRepository extends JpaRepository<Jogador, Integer> {
    // Spring Data JPA já fornece os métodos CRUD básicos automaticamente.
    // Você pode adicionar métodos de consulta personalizados aqui, se precisar,
    // por exemplo:
    // List<Jogador> findByTime(Time time);
    // List<Jogador> findByNomeContainingIgnoreCase(String nome);
    // List<Jogador> findByPosicao(String posicao);
}


