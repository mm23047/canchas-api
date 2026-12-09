CREATE EXTENSION IF NOT EXISTS btree_gist;

CREATE TABLE reservas (
    id         BIGSERIAL     PRIMARY KEY,
    codigo     VARCHAR(12)   NOT NULL UNIQUE,
    cancha_id  BIGINT        NOT NULL REFERENCES canchas(id),
    tipo       VARCHAR(10)   NOT NULL DEFAULT 'CLIENTE'
               CHECK (tipo IN ('CLIENTE', 'BLOQUEO')),
    nombre     VARCHAR(100),
    telefono   VARCHAR(20),
    correo     VARCHAR(255),  -- obligatorio en línea (se valida en Java)
    inicio     TIMESTAMPTZ   NOT NULL,
    fin        TIMESTAMPTZ   NOT NULL,
    total      NUMERIC(10,2) NOT NULL DEFAULT 0 CHECK (total >= 0),
    estado     VARCHAR(12)   NOT NULL DEFAULT 'PENDIENTE'
               CHECK (estado IN ('PENDIENTE', 'CONFIRMADA', 'CANCELADA')),
    expira_en  TIMESTAMPTZ,
    creada_en  TIMESTAMPTZ   NOT NULL DEFAULT now(),
    CHECK (fin > inicio),
    CHECK (EXTRACT(EPOCH FROM inicio) % 3600 = 0 AND EXTRACT(EPOCH FROM fin) % 3600 = 0),
    CHECK (tipo = 'BLOQUEO' OR (nombre IS NOT NULL AND telefono IS NOT NULL)),
    CHECK (estado <> 'PENDIENTE' OR expira_en IS NOT NULL),
    -- Nadie puede tomar una hora ya ocupada
    EXCLUDE USING gist (cancha_id WITH =, tstzrange(inicio, fin) WITH &&)
        WHERE (estado <> 'CANCELADA')
);

CREATE TABLE pagos (
    id          BIGSERIAL     PRIMARY KEY,
    reserva_id  BIGINT        NOT NULL REFERENCES reservas(id),
    monto       NUMERIC(10,2) NOT NULL CHECK (monto > 0),
    metodo      VARCHAR(12)   NOT NULL CHECK (metodo IN ('EN_LINEA', 'VENTANILLA')),
    estado      VARCHAR(12)   NOT NULL DEFAULT 'PENDIENTE'
                CHECK (estado IN ('PENDIENTE', 'APROBADO', 'RECHAZADO', 'REEMBOLSADO')),
    creado_en   TIMESTAMPTZ   NOT NULL DEFAULT now()
);

CREATE UNIQUE INDEX ux_pago_aprobado ON pagos (reserva_id) WHERE estado = 'APROBADO';
