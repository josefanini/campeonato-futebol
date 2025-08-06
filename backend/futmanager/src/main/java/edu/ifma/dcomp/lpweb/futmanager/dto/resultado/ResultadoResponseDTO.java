package edu.ifma.dcomp.lpweb.futmanager.dto.resultado;

import edu.ifma.dcomp.lpweb.futmanager.model.Partida; // Importar Partida para DTO aninhado

import java.time.LocalDate;
import java.time.LocalTime;

public record ResultadoResponseDTO(
        Integer id,
        Integer golsTimeCasa,
        Integer golsTimeVisitante,
        PartidaInfoDTO partida // Informações resumidas da partida associada
) {
    // Record aninhado para informações resumidas da Partida
    public record PartidaInfoDTO(
            Integer id,
            LocalDate data,
            LocalTime hora,
            String timeMandanteAbreviacao, // Abreviacao do time mandante
            String timeVisitanteAbreviacao // Abreviacao do time visitante
    ) {}
}