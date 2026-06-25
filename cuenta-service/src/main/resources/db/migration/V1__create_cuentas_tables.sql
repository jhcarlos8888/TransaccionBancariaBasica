CREATE TABLE clientes (
                          id BIGSERIAL PRIMARY KEY,
                          cliente_id VARCHAR(50) UNIQUE NOT NULL,
                          nombre VARCHAR(100) NOT NULL,
                          identificacion VARCHAR(50) NOT NULL,
                          estado BOOLEAN NOT NULL
);

CREATE TABLE cuentas (
                         id BIGSERIAL PRIMARY KEY,
                         numero_cuenta VARCHAR(50) UNIQUE NOT NULL,
                         tipo_cuenta VARCHAR(30) NOT NULL,
                         saldo_inicial NUMERIC(15,2) NOT NULL,
                         saldo_actual NUMERIC(15,2) NOT NULL,
                         estado BOOLEAN NOT NULL,
                         cliente_id VARCHAR(50) NOT NULL
);

CREATE TABLE movimientos (
                             id BIGSERIAL PRIMARY KEY,
                             fecha TIMESTAMP NOT NULL,
                             tipo_movimiento VARCHAR(30) NOT NULL,
                             valor NUMERIC(15,2) NOT NULL,
                             saldo_disponible NUMERIC(15,2) NOT NULL,
                             cuenta_id BIGINT NOT NULL
);