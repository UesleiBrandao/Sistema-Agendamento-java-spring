package com.uesleibrandao.Sistema_agendamento.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "tb_agendamento")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String titulo;
    @Column(columnDefinition = "TEXT")
    private String descricao;
    @Column(name = "data_inicio", nullable = false)
    private LocalDateTime data_inicio;
    @Column(name = "data_fim", nullable = false)
    private LocalDateTime data_fim;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusAgendamento status;
    @Column(nullable = false, length = 80)
    private String usuario;
    @Column(name = "criado_em", nullable = false)
    private LocalDateTime criado_em;
    @Column(name = "atualizado_em", nullable = false)
    private LocalDateTime atualizado_em;
}
