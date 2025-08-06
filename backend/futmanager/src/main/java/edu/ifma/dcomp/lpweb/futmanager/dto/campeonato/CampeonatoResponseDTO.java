package edu.ifma.dcomp.lpweb.futmanager.dto.campeonato;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

public record CampeonatoResponseDTO(
        Integer id,
        String nome,
        Integer ano,
        Set<TimeInfoDTO> times,       // Informações resumidas dos times
        Set<PartidaInfoDTO> partidas // Informações resumidas das partidas
) {
    // Record aninhado para informações resumidas do Time
    public record TimeInfoDTO(
            Integer id,
            String nome,
            String abreviacao
    ) {}

    // Record aninhado para informações resumidas da Partida
    public record PartidaInfoDTO(
            Integer id,
            LocalDate data,
            LocalTime hora,
            String timeMandanteAbreviacao,
            String timeVisitanteAbreviacao
    ) {}
}