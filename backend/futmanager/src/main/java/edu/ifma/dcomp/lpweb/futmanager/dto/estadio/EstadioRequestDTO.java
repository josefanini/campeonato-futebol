package edu.ifma.dcomp.lpweb.futmanager.dto.estadio;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record EstadioRequestDTO(
        @NotBlank(message = "{estadio.nome.notblank}")
        @Size(max = 255, message = "{estadio.nome.size}")
        String nome,

        @NotBlank(message = "{estadio.cidade.notblank}")
        @Size(max = 100, message = "{estadio.cidade.size}")
        String cidade,

        @NotBlank(message = "{estadio.estado.notblank}")
        @Size(max = 2, message = "{estadio.estado.size}") // Ex: "MA", "SP"
        String estado,

        @NotNull(message = "{estadio.capacidade.notnull}")
        @Min(value = 100, message = "{estadio.capacidade.min}") // Capacidade mínima razoável
        Integer capacidade
) {}