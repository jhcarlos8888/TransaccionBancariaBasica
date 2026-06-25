INSERT INTO personas (
    nombre,
    genero,
    edad,
    identificacion,
    direccion,
    telefono,
    created_at,
    updated_at
)
VALUES
(
    'Jose Lema',
    'M',
    30,
    '1111111111',
    'Otavalo sn y principal',
    '098254785',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
),
(
    'Marianela Montalvo',
    'F',
    28,
    '2222222222',
    'Amazonas y NNUU',
    '097548965',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
),
(
    'Juan Osorio',
    'M',
    35,
    '3333333333',
    '13 junio y Equinoccial',
    '098874587',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);


INSERT INTO clientes (
    persona_id,
    cliente_id,
    password,
    estado
)
SELECT id, 'CLI001', '1234', true
FROM personas
WHERE identificacion = '1111111111';

INSERT INTO clientes (
    persona_id,
    cliente_id,
    password,
    estado
)
SELECT id, 'CLI002', '5678', true
FROM personas
WHERE identificacion = '2222222222';

INSERT INTO clientes (
    persona_id,
    cliente_id,
    password,
    estado
)
SELECT id, 'CLI003', '1245', true
FROM personas
WHERE identificacion = '3333333333';
