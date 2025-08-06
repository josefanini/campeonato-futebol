package edu.ifma.dcomp.lpweb.futmanager.dto.jogador;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record JogadorResponseDTO (

        Integer id,
        String nome,
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate dataNascimento,

        String posicao,

    // Para o relacionamento com Time, retornamos informações resumidas
    TimeInfoDTO time
) {

    public record TimeInfoDTO (
        Integer id,
        String nome,
        String abreviacao
    ){}
}