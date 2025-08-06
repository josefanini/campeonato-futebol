package edu.ifma.dcomp.lpweb.futmanager.dto.campeonato;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set; // Importado Set

public record CampeonatoRequestDTO (

        @NotBlank(message = "{campeonato.nome.notblank}")
        @Size(max = 255, message = "{campeonato.nome.size}")
        String nome,

        @NotNull(message = "{campeonato.ano.notnull}")
        Integer ano,

        // Adicionados para permitir a associação de times e partidas ao criar/atualizar um campeonato
        Set<Integer> timeIds,
        Set<Integer> partidaIds

){}