package com.uesleibrandao.Sistema_agendamento.service;

import com.uesleibrandao.Sistema_agendamento.dto.AgendamentoCreateRequest;
import com.uesleibrandao.Sistema_agendamento.dto.AgendamentoResponse;
import com.uesleibrandao.Sistema_agendamento.dto.AgendamentoUpdateRequest;
import com.uesleibrandao.Sistema_agendamento.mapper.AgendamentoMapper;
import com.uesleibrandao.Sistema_agendamento.model.Agendamento;
import com.uesleibrandao.Sistema_agendamento.model.StatusAgendamento;
import com.uesleibrandao.Sistema_agendamento.repository.AgendamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AgendamentoService {
    private final AgendamentoRepository repo;

    public AgendamentoService(AgendamentoRepository repo){
        this.repo = repo;
    }
    @Transactional
    public AgendamentoResponse cariar(@Valid AgendamentoCreateRequest req){
        validarIntervalor(req.data_inicio(), req.data_fim());
        checkConflito(req.usuario(), req.data_inicio(),req.data_fim(),null);
        Agendamento entity = AgendamentoMapper.toEntity(req);
        entity = repo.save(entity);
        return AgendamentoMapper.toResponse(entity);
    }

    public AgendamentoResponse atualizar(Long id,@Valid AgendamentoUpdateRequest req){
        Agendamento entity = repo.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Agendamento não encontrado"));
        AgendamentoMapper.merge(entity,req);
        validarIntervalor(req.data_inicio(), req.data_fim());
        checkConflito(entity.getUsuario(), req.data_inicio(),req.data_fim(),null);

        entity=repo.save(entity);
        return AgendamentoMapper.toResponse(entity);
    }
    @Transactional
    public AgendamentoResponse cancelar(Long id){
       Agendamento entity = repo.findById(id)
               .orElseThrow(()-> new EntityNotFoundException("Agendamento não encontrado"));
       entity.setStatus(StatusAgendamento.CANCELADO);
       entity = repo.save(entity);
       return AgendamentoMapper.toResponse(entity);
    }
    @Transactional
    public AgendamentoResponse concluir(Long id){
        Agendamento entity = repo.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Agendamento concluido"));
        entity.setStatus(StatusAgendamento.CONCLUIDO);
        entity = repo.save(entity);
        return AgendamentoMapper.toResponse(entity);
    }

    public AgendamentoResponse buscarPorId(Long id){
        Agendamento a = repo.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Agenamento não encontrado"));
        return AgendamentoMapper.toResponse(a);
    }

    private void validarIntervalor(LocalDateTime inicio, LocalDateTime fim){
        if(inicio == null || fim == null || !inicio.isBefore(fim)){
            throw new IllegalArgumentException("Interválo inválido: Data inicio deve ser menor que a data fim");
        }
    }

    private  void checkConflito(String usuario, LocalDateTime inicio, LocalDateTime fim, Long id){
        if(repo.existsConflito(usuario,inicio,fim,id)){
            throw new IllegalArgumentException("Já existe agendamento nesse periodo");
        }
    }

}
