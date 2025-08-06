package edu.ifma.dcomp.lpweb.futmanager.repository;

import edu.ifma.dcomp.lpweb.futmanager.model.Time;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TimeRepository extends JpaRepository<Time, Integer> {

    // Adicione esta linha para permitir a busca por abreviação
    Optional<Time> findByAbreviacao(String abreviacao);

    // Se a regra de negócio for que nome e cidade também são únicos, você pode adicionar:
    Optional<Time> findByNomeAndCidade(String nome, String cidade);

    // E se abreviação for sempre única, pode ser útil
    Optional<Time> findByNomeAndCidadeAndAbreviacao(String nome, String cidade, String abreviacao);

}