package edu.ifma.dcomp.lpweb.futmanager.repository;

import edu.ifma.dcomp.lpweb.futmanager.model.Estadio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstadioRepository extends JpaRepository<Estadio, Integer> {
    // Adicione esta linha:
    Optional<Estadio> findByNomeAndCidadeAndEstado(String nome, String cidade, String estado);
}