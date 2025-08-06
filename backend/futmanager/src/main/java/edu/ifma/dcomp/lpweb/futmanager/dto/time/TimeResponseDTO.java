package edu.ifma.dcomp.lpweb.futmanager.dto.time;

import java.time.LocalDate;
import java.util.Set;

public record TimeResponseDTO(
        Integer id,
        String nome,
        String abreviacao,
        LocalDate fundacao,
        String cidade,
        String estado,
        EstadioInfoDTO estadio, // Informações resumidas do estádio
        Set<JogadorInfoDTO> jogadores, // Informações resumidas dos jogadores
        Set<CampeonatoInfoDTO> campeonatos // Informações resumidas dos campeonatos
) {
    // Record aninhado para informações resumidas do Estádio
    public record EstadioInfoDTO(
            Integer id,
            String nome
    ) {}

    // Record aninhado para informações resumidas do Jogador
    public record JogadorInfoDTO(
            Integer id,
            String nome,
            String posicao
    ) {}

    // Record aninhado para informações resumidas do Campeonato
    public record CampeonatoInfoDTO(
            Integer id,
            String nome,
            Integer ano
    ) {}
}