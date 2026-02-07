package com.uesleibrandao.Sistema_agendamento.dto;

import com.uesleibrandao.Sistema_agendamento.model.StatusAgendamento;

import java.time.LocalDateTime;

public record AgendamentoResponse(
        Long id,
        String titulo,
        String descricao,
        LocalDateTime data_inicio,
        LocalDateTime data_fim,
        StatusAgendamento status,
        String usuario,
        LocalDateTime criado_em,
        LocalDateTime atualizado_em
) {
}
