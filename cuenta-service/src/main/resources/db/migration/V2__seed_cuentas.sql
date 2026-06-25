INSERT INTO clientes (
    id,
    cliente_id,
    nombre,
    identificacion,
    estado
)
VALUES
(
    1,
    'CLI001',
    'Jose Lema',
    '1111111111',
    true
),
(
    2,
    'CLI002',
    'Marianela Montalvo',
    '2222222222',
    true
),
(
    3,
    'CLI003',
    'Juan Osorio',
    '3333333333',
    true
);

INSERT INTO cuentas (
    numero_cuenta,
    tipo_cuenta,
    saldo_inicial,
    saldo_actual,
    estado,
    cliente_id
)
VALUES
(
    '478758',
    'AHORROS',
    2000,
    2000,
    true,
    'CLI001'
),
(
    '225487',
    'CORRIENTE',
    100,
    100,
    true,
    'CLI002'
),
(
    '495878',
    'AHORROS',
    0,
    0,
    true,
    'CLI003'
),
(
    '496825',
    'AHORROS',
    540,
    540,
    true,
    'CLI002'
),
(
    '585545',
    'CORRIENTE',
    1000,
    1000,
    true,
    'CLI001'
);

UPDATE cuentas
SET saldo_actual = 1425
WHERE numero_cuenta = '478758';

UPDATE cuentas
SET saldo_actual = 700
WHERE numero_cuenta = '225487';

UPDATE cuentas
SET saldo_actual = 150
WHERE numero_cuenta = '495878';

UPDATE cuentas
SET saldo_actual = 0
WHERE numero_cuenta = '496825';

UPDATE cuentas
SET saldo_actual = 0
WHERE numero_cuenta = '585545';

INSERT INTO movimientos (
    fecha,
    tipo_movimiento,
    valor,
    saldo_disponible,
    cuenta_id
)
SELECT
    CURRENT_TIMESTAMP,
    'RETIRO',
    575,
    1425,
    id
FROM cuentas
WHERE numero_cuenta = '478758';

INSERT INTO movimientos (
    fecha,
    tipo_movimiento,
    valor,
    saldo_disponible,
    cuenta_id
)
SELECT
    TIMESTAMP '2022-02-10 00:00:00',
    'DEPOSITO',
    600,
    700,
    id
FROM cuentas
WHERE numero_cuenta = '225487';

INSERT INTO movimientos (
    fecha,
    tipo_movimiento,
    valor,
    saldo_disponible,
    cuenta_id
)
SELECT
    CURRENT_TIMESTAMP,
    'DEPOSITO',
    150,
    150,
    id
FROM cuentas
WHERE numero_cuenta = '495878';

INSERT INTO movimientos (
    fecha,
    tipo_movimiento,
    valor,
    saldo_disponible,
    cuenta_id
)
SELECT
    TIMESTAMP '2022-02-08 00:00:00',
    'RETIRO',
    540,
    0,
    id
FROM cuentas
WHERE numero_cuenta = '496825';


