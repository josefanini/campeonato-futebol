package edu.ifma.dcomp.lpweb.futmanager.dto.partida;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public record PartidaRequestDTO(

        @NotNull(message = "{partida.data.notnull}")
        LocalDate data,

        @NotNull(message = "{partida.hora.notnull}")
        LocalTime hora,

        @NotNull(message = "{partida.timeMandanteId.notnull}")
        Integer timeMandanteId, // Corrigido de timeCasaId

        @NotNull(message = "{partida.timeVisitanteId.notnull}")
        Integer timeVisitanteId, // Corrigido de timeForaId

        @NotNull(message = "{partida.estadioId.notnull}")
        Integer estadioId,

        @NotNull(message = "{partida.campeonatoId.notnull}")
        Integer campeonatoId
) {}