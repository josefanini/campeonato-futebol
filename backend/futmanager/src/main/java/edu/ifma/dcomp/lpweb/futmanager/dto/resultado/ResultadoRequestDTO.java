package edu.ifma.dcomp.lpweb.futmanager.dto.resultado;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

public record ResultadoRequestDTO(
        @NotNull(message = "{resultado.golsTimeCasa.notnull}")
        @Min(value = 0, message = "{resultado.golsTimeCasa.min}")
        Integer golsTimeCasa,

        @NotNull(message = "{resultado.golsTimeVisitante.notnull}")
        @Min(value = 0, message = "{resultado.golsTimeVisitante.min}")
        Integer golsTimeVisitante,

        @NotNull(message = "{resultado.partidaId.notnull}")
        Integer partidaId // ID da partida à qual o resultado se refere
) {}