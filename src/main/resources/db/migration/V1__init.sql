--liquibase formatted sql
--changeset init:1

CREATE TABLE starship
(
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

INSERT INTO starship (name) VALUES
    ('X-wing'),
    ('Millennium Falcon'),
    ('USS Enterprise'),
    ('Serenity'),
    ('Nostromo'),
    ('Heart of Gold'),
    ('TIE Fighter'),
    ('Normandy SR-2');