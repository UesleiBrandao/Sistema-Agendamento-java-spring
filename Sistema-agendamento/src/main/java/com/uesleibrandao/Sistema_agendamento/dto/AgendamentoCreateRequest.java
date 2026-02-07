package com.uesleibrandao.Sistema_agendamento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record AgendamentoCreateRequest(
       @NotBlank @Size(max = 120) String titulo,
       @Size(max = 4000) String descricao,
       @NotNull LocalDateTime data_inicio,
       @NotNull LocalDateTime data_fim,
       @NotBlank @Size(max = 80) String usuario
) {
}
