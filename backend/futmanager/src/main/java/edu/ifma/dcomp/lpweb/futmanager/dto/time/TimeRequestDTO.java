package edu.ifma.dcomp.lpweb.futmanager.dto.time;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate; // Para a data de fundação
import java.util.Set; // Para os IDs de campeonatos

public record TimeRequestDTO(
        @NotBlank(message = "{time.nome.notblank}")
        @Size(max = 100, message = "{time.nome.size}")
        String nome,

        @NotBlank(message = "{time.abreviacao.notblank}")
        @Size(min = 2, max = 5, message = "{time.abreviacao.size}")
        String abreviacao,

        @NotNull(message = "{time.fundacao.notnull}")
        LocalDate fundacao, // Data de fundação

        @NotBlank(message = "{time.cidade.notblank}")
        @Size(max = 100, message = "{time.cidade.size}")
        String cidade,

        @NotBlank(message = "{time.estado.notblank}")
        @Size(max = 2, message = "{time.estado.size}") // Ex: "MA", "SP"
        String estado,

        @NotNull(message = "{time.estadioId.notnull}")
        Integer estadioId, // ID do estádio associado

        Set<Integer> campeonatoIds // IDs dos campeonatos que o time participa
) {}