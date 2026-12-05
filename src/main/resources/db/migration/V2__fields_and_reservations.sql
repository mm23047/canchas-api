CREATE EXTENSION IF NOT EXISTS btree_gist;

CREATE TABLE fields (
                        id             BIGSERIAL PRIMARY KEY,
                        name           VARCHAR(100)  NOT NULL UNIQUE,
                        description    VARCHAR(500),
                        surface        VARCHAR(30)   NOT NULL DEFAULT 'SYNTHETIC',
                        players        INT           NOT NULL DEFAULT 5,
                        price_per_hour NUMERIC(10,2) NOT NULL,
                        open_time      TIME          NOT NULL DEFAULT '08:00',
                        close_time     TIME          NOT NULL DEFAULT '23:00',
                        active         BOOLEAN       NOT NULL DEFAULT TRUE
);

CREATE TABLE reservations (
                              id         BIGSERIAL PRIMARY KEY,
                              field_id   BIGINT        NOT NULL REFERENCES fields(id),
                              user_id    BIGINT        NOT NULL REFERENCES users(id),
                              start_at   TIMESTAMP     NOT NULL,
                              end_at     TIMESTAMP     NOT NULL,
                              status     VARCHAR(20)   NOT NULL DEFAULT 'CONFIRMED',
                              price      NUMERIC(10,2) NOT NULL,
                              created_at TIMESTAMP     NOT NULL DEFAULT now(),
                              CHECK (end_at > start_at),
                              EXCLUDE USING gist (
        field_id WITH =,
        tsrange(start_at, end_at) WITH &&
    ) WHERE (status <> 'CANCELLED')
);

CREATE INDEX idx_res_user ON reservations(user_id);
CREATE INDEX idx_res_field_start ON reservations(field_id, start_at);

INSERT INTO fields (name, players, price_per_hour) VALUES
                                                       ('Cancha 1', 5, 25.00),
                                                       ('Cancha 2', 7, 35.00);