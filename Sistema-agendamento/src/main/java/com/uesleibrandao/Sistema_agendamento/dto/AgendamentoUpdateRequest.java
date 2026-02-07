package com.uesleibrandao.Sistema_agendamento.dto;

import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record AgendamentoUpdateRequest(
      @Size(max = 120) String titulo,
      @Size(max = 4000)  String descricao,
      LocalDateTime data_inicio,
      LocalDateTime data_fim
) {
}
