package com.uesleibrandao.Sistema_agendamento.repository;

import com.uesleibrandao.Sistema_agendamento.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    @Query("""
    SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE FALSE END
        FROM Agendamento a\s
        WHERE a.usuario = :usuario
            AND a.status = com.uesleibrandao.Sistema_agendamento.model.StatusAgendamento.AGENDADO
            AND (a.data_inicio < :fim AND a.data_fim > :inicio)
            AND (ignoreId IS NULL OR a.id<> :ignoreId)
   \s""")
    boolean existsConflito(@Param("usuario") String usuario,
                           @Param("inicio")LocalDateTime inicio,
                           @Param("fim") LocalDateTime fim,
                           @Param("ignoreId") Long ignoreId);
}
