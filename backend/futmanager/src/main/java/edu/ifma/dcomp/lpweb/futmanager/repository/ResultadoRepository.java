package edu.ifma.dcomp.lpweb.futmanager.repository;

import edu.ifma.dcomp.lpweb.futmanager.model.Resultado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ResultadoRepository extends JpaRepository<Resultado, Integer> {

    // Adicione esta linha:
    Optional<Resultado> findByPartidaId(Integer partidaId);

}