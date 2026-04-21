create table if not exists task (
    id bigserial primary key,
    name varchar(200) not null,
    description varchar(2000),
    status varchar(20) not null,
    constraint chk_task_status
        check (status in ('NEW', 'IN_PROGRESS', 'DONE'))
);

create table if not exists time_record (
    id bigserial primary key,
    employee_id bigint not null,
    task_id bigint not null,
    start_time timestamp not null,
    end_time timestamp not null,
    description varchar(2000),
    constraint fk_time_record_task
        foreign key (task_id) references task (id) on delete cascade,
    constraint chk_time_record_time_range
        check (end_time > start_time)
);

create index if not exists idx_time_record_employee_id
    on time_record (employee_id);

create index if not exists idx_time_record_task_id
    on time_record (task_id);

create index if not exists idx_time_record_period
    on time_record (employee_id, start_time, end_time);
