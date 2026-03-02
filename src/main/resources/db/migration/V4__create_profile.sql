create table profile
(
    id BIGINT not null
        primary key,
    bio            TEXT null,
    phone_number   varchar(255) null,
    date_of_birth  DATE         null,
    loyalty_points INT UNSIGNED DEFAULT 0,
    constraint profile_users_id_fk
        foreign key (id) references users (id)
);

