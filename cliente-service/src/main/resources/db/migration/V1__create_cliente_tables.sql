CREATE TABLE personas (
                          id BIGSERIAL PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          genero VARCHAR(20),
                          edad INTEGER,
                          identificacion VARCHAR(50) UNIQUE NOT NULL,
                          direccion VARCHAR(200),
                          telefono VARCHAR(30),

                          created_at TIMESTAMP NOT NULL,
                          updated_at TIMESTAMP NOT NULL
);

CREATE TABLE clientes (
                          persona_id BIGINT PRIMARY KEY,
                          cliente_id VARCHAR(50) UNIQUE NOT NULL,
                          password VARCHAR(255) NOT NULL,
                          estado BOOLEAN NOT NULL,

                          CONSTRAINT fk_cliente_persona
                              FOREIGN KEY (persona_id)
                                  REFERENCES personas(id)
);