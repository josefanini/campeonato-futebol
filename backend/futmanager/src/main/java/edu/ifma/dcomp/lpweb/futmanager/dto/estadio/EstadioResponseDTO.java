package edu.ifma.dcomp.lpweb.futmanager.dto.estadio;

import java.util.Set; // Importe Set

public record EstadioResponseDTO(
        Integer id,
        String nome,
        String cidade,
        String estado,
        Integer capacidade,
        Set<TimeInfoDTO> times // Novo campo para a lista de times associados
) {
    // Record aninhado para informações resumidas do Time
    public record TimeInfoDTO(
            Integer id,
            String nome,
            String abreviacao
    ) {}
}