package edu.ifma.dcomp.lpweb.futmanager.dto.jogador;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record JogadorRequestDTO (
        @NotBlank(message = "{jogador.nome.notblank}")
        @Size(max = 100, message = "{jogador.nome.size}")
        String nome,

        @NotNull(message = "{jogador.datanascimento.notnull}")
        @PastOrPresent(message = "{jogador.datanascimento.pastorpresent}")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate dataNascimento,

        @NotBlank(message = "{jogador.posicao.notblank}")
        @Size(max = 50, message = "{jogador.posicao.size}")
        String posicao,

        @NotNull(message = "{jogador.time.id.notnull}")
        @Positive(message = "{jogador.time.id.positive}")
        Integer timeId // Apenas o ID do Time ao qual o jogador pertence
){}