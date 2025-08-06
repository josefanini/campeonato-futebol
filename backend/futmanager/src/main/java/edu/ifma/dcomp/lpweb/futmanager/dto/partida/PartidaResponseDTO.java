package edu.ifma.dcomp.lpweb.futmanager.dto.partida;

import java.time.LocalDate;
import java.time.LocalTime;

public record PartidaResponseDTO(
        Integer id,
        LocalDate data,
        LocalTime hora,
        TimeInfoDTO timeMandante,
        TimeInfoDTO timeVisitante,
        EstadioInfoDTO estadio,
        CampeonatoInfoDTO campeonato,
        ResultadoInfoDTO resultado // Informações resumidas do resultado, se houver
) {
    // Record aninhado para informações resumidas do Time
    public record TimeInfoDTO(
            Integer id,
            String nome,
            String abreviacao
    ) {}

    // Record aninhado para informações resumidas do Estádio
    public record EstadioInfoDTO(
            Integer id,
            String nome,
            String cidade,
            String estado
    ) {}

    // Record aninhado para informações resumidas do Campeonato
    public record CampeonatoInfoDTO(
            Integer id,
            String nome,
            Integer ano
    ) {}

    // Record aninhado para informações resumidas do Resultado
    public record ResultadoInfoDTO(
            Integer id,
            Integer golsMandante,
            Integer golsVisitante
    ) {}
}