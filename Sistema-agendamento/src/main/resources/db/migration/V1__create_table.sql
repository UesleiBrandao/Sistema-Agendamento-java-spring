Create table tb_agendamento(
    id serial primary key,
    titulo varchar(120) not null,
    descricao text,
    data_inicio timestamp not null,
    data_fim timestamp not null,
    status varchar(20) not null default 'Agendado',
    usuario varchar(80) not null,
    criado_em timestamp not null default now(),
    atualizado_em timestamp not null default now(),
    constraint ck_status check (status in('AGENDADO', 'CANCELADO', 'CONCLUIDO')),
    constraint ck_intervalo check ( data_inicio < data_fim )

);

create index idx_ag_usuario_inicio_fim
    on tb_agendamento(usuario, data_inicio, data_fim);

create or replace function set_atualizado_em()
returns trigger as $$
       begin
        new.atualizado_em := now();
        return new;
       end;
       $$ language plpgsql;

create trigger trg_atualizado_em
before update on tb_agendamento
for each row
execute function set_atualizado_em();
