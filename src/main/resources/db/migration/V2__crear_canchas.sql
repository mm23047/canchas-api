CREATE TABLE canchas (
    id              BIGSERIAL     PRIMARY KEY,
    nombre          VARCHAR(100)  NOT NULL UNIQUE,
    ubicacion       VARCHAR(255),
    foto_url        VARCHAR(500),
    precio_hora     NUMERIC(10,2) NOT NULL CHECK (precio_hora > 0),
    hora_apertura   TIME          NOT NULL DEFAULT '08:00',
    hora_cierre     TIME          NOT NULL DEFAULT '22:00',
    activa          BOOLEAN       NOT NULL DEFAULT TRUE,
    CHECK (hora_cierre > hora_apertura)
);

-- Precios de ejemplo, no son los reales
INSERT INTO canchas (nombre, precio_hora) VALUES
    ('La Esmeralda', 10.00),
    ('Las Brisas',   15.00),
    ('Coatepeque',   20.00);
