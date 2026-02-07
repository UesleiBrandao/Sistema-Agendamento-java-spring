package com.uesleibrandao.Sistema_agendamento.mapper;

import com.uesleibrandao.Sistema_agendamento.dto.AgendamentoCreateRequest;
import com.uesleibrandao.Sistema_agendamento.dto.AgendamentoResponse;
import com.uesleibrandao.Sistema_agendamento.dto.AgendamentoUpdateRequest;
import com.uesleibrandao.Sistema_agendamento.model.Agendamento;
import com.uesleibrandao.Sistema_agendamento.model.StatusAgendamento;

import java.time.LocalDateTime;

public class AgendamentoMapper {
    public static Agendamento toEntity(AgendamentoCreateRequest req){
        return Agendamento.builder()
                .titulo(req.titulo())
                .descricao(req.descricao())
                .data_inicio(req.data_inicio())
                .data_fim(req.data_fim())
                .usuario(req.usuario())
                .status(StatusAgendamento.AGENDADO)
                .criado_em(LocalDateTime.now())
                .atualizado_em(LocalDateTime.now())
                .build();
    }

    public static void merge(Agendamento entity, AgendamentoUpdateRequest req){
        if(req.titulo() != null){
            entity.setDescricao(req.descricao());
        }

        if(req.descricao()!= null){
            entity.setDescricao(req.descricao());
        }

        if(req.data_inicio() != null){
            entity.setData_inicio(req.data_inicio());
        }

        if(req.data_fim() != null){
            entity.setData_fim(req.data_fim());
        }
    }
    public static AgendamentoResponse toResponse(Agendamento a){
        return new AgendamentoResponse(
                a.getId(),
                a.getTitulo(),
                a.getDescricao(),
                a.getData_inicio(),
                a.getData_fim(),
                a.getStatus(),
                a.getUsuario(),
                a.getCriado_em(),
                a.getAtualizado_em()
        );
    }
}
