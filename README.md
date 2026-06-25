# Prueba Técnica - Arquitectura de Microservicios Bancarios

## Descripción

Solución desarrollada utilizando Spring Boot y arquitectura de microservicios para la gestión de clientes, cuentas y movimientos bancarios.

La solución implementa los requerimientos solicitados en la prueba técnica:

* CRUD de Clientes.
* Gestión de Cuentas.
* Registro de Movimientos.
* Validación de saldo disponible.
* Reporte de Estado de Cuenta.
* Comunicación asíncrona entre microservicios mediante RabbitMQ.
* Persistencia con PostgreSQL.
* Migraciones y versionamiento de base de datos con Flyway.
* Documentación OpenAPI / Swagger.
* Pruebas Unitarias.
* Pruebas de Integración.
* Despliegue completo mediante Docker Compose.

---

# Tecnologías Utilizadas

* Java 21
* Spring Boot 3
* Spring Data JPA
* PostgreSQL 16
* Flyway
* RabbitMQ
* Spring AMQP
* OpenAPI / Swagger
* JUnit 5
* Mockito
* Gradle
* Docker
* Docker Compose

---

# Arquitectura

La solución se encuentra dividida en dos microservicios:

## cliente-service

Responsable de:

* Gestión de Personas.
* Gestión de Clientes.
* CRUD de Clientes.
* Publicación de eventos RabbitMQ.

Base de datos:

```text
clientes_db
```

---

## cuenta-service

Responsable de:

* Gestión de Cuentas.
* Gestión de Movimientos.
* Generación de Reportes.
* Consumo de eventos RabbitMQ.

Base de datos:

```text
cuentas_db
```

---

# Comunicación Asíncrona

Los microservicios se comunican mediante RabbitMQ.

Cuando un cliente es creado o actualizado en:

```text
cliente-service
```

se publica un evento que es consumido por:

```text
cuenta-service
```

permitiendo mantener sincronizada la información necesaria para la gestión de cuentas y reportes.

---

# Base de Datos

El proyecto utiliza PostgreSQL como motor de base de datos.

Las bases de datos son creadas automáticamente mediante el archivo:

```text
BaseDatos.sql
```

Contenido:

```sql
CREATE DATABASE clientes_db;
CREATE DATABASE cuentas_db;
```

La creación y versionamiento del esquema se realiza mediante Flyway en cada microservicio.

## cliente-service

```text
src/main/resources/db/migration
 ├── V1__create_cliente_tables.sql
 └── V2__seed_clientes.sql
```

### Tablas

* personas
* clientes

---

## cuenta-service

```text
src/main/resources/db/migration
 ├── V1__create_cuenta_tables.sql
 └── V2__seed_cuentas.sql
```

### Tablas

* clientes
* cuentas
* movimientos

---

## Proceso de Inicialización

Al ejecutar la solución:

1. Docker inicia PostgreSQL.
2. BaseDatos.sql crea las bases de datos.
3. Docker construye automáticamente los microservicios utilizando Gradle.
4. Los microservicios se conectan a PostgreSQL.
5. Flyway ejecuta automáticamente las migraciones.
6. Se crean tablas y restricciones.
7. Se cargan los datos iniciales.
8. RabbitMQ inicia y queda disponible para la comunicación asíncrona.
9. Los microservicios quedan listos para recibir solicitudes.

No se requiere ejecutar scripts manualmente.

---

# Datos Iniciales

La solución carga automáticamente datos iniciales mediante Flyway.

## Clientes

* Jose Lema
* Marianela Montalvo
* Juan Osorio

## Cuentas

| Cuenta | Tipo |
|----------|----------|
| 478758 | Ahorros |
| 225487 | Corriente |
| 495878 | Ahorros |
| 496825 | Ahorros |
| 585545 | Corriente |

## Movimientos

| Cuenta | Movimiento | Valor |
|----------|----------|----------|
| 478758 | Retiro | 575 |
| 225487 | Depósito | 600 |
| 495878 | Depósito | 150 |
| 496825 | Retiro | 540 |
| 585545 | Retiro | 1000 |

Estos datos permiten validar de forma inmediata el reporte de estado de cuenta solicitado en la prueba técnica.

---

# Despliegue

## Requisitos

* Docker
* Docker Compose

Verificar instalación:

```bash
docker --version
docker compose version
```

---

## Construcción y Ejecución

```bash
docker compose up --build -d
```

La compilación de los microservicios se realiza automáticamente dentro de sus Dockerfiles mediante Gradle.

---

## Verificar Contenedores

```bash
docker ps
```

---

## Visualizar Logs

```bash
docker compose logs -f
```

---

## Detener Servicios

```bash
docker compose down
```

---

## Reinicio Completo

```bash
docker compose down -v
docker compose up --build -d
```

Este proceso elimina completamente los volúmenes persistidos, recrea las bases de datos y ejecuta nuevamente todas las migraciones Flyway.

---

# Servicios Disponibles

| Servicio | URL |
|-----------|-----------|
| Cliente Service | http://localhost:8081 |
| Cuenta Service | http://localhost:8082 |
| RabbitMQ Management | http://localhost:15672 |
| PgAdmin | http://localhost:5050 |

---

# RabbitMQ

URL:

```text
http://localhost:15672
```

Usuario:

```text
guest
```

Contraseña:

```text
guest
```

---

# PgAdmin

URL:

```text
http://localhost:5050
```

Usuario:

```text
admin@admin.com
```

Contraseña:

```text
admin
```

## Configuración del Servidor PostgreSQL

Al ingresar por primera vez a PgAdmin es necesario registrar manualmente el servidor PostgreSQL.

### General

```text
Name: PostgreSQL Docker
```

### Connection

```text
Host name/address: postgres
Port: 5432
Maintenance database: postgres
Username: postgres
Password: postgres
```

### Notas

* Si PgAdmin se encuentra ejecutándose dentro del mismo Docker Compose, el host debe ser:

```text
postgres
```

* No utilizar:

```text
localhost
```

ya que PgAdmin y PostgreSQL se comunican a través de la red interna de Docker.

Una vez registrado el servidor se podrán visualizar las bases de datos:

```text
clientes_db
cuentas_db
```

así como las tablas creadas automáticamente mediante Flyway.

# Documentación API (Swagger)

## Cliente Service

Swagger UI

```text
http://localhost:8081/swagger-ui/index.html
```

OpenAPI

```text
http://localhost:8081/v3/api-docs
```

---

## Cuenta Service

Swagger UI

```text
http://localhost:8082/swagger-ui/index.html
```

OpenAPI

```text
http://localhost:8082/v3/api-docs
```

---

# Endpoints Principales

## Clientes

```http
GET    /clientes
GET    /clientes/{id}
POST   /clientes
PUT    /clientes/{id}
DELETE /clientes/{id}
```

---

## Cuentas

```http
GET    /cuentas
GET    /cuentas/{id}
POST   /cuentas
PUT    /cuentas/{id}
```

---

## Movimientos

```http
GET    /movimientos
GET    /movimientos/{id}
POST   /movimientos
PUT    /movimientos/{id}
```

---

## Reportes

```http
GET /reportes?fechaInicio=yyyy-MM-dd&fechaFin=yyyy-MM-dd&clienteId={clienteId}
```

Retorna:

* Información del cliente.
* Cuentas asociadas.
* Movimientos realizados.
* Saldo disponible.

---

# Pruebas

Ejecutar:

```bash
./gradlew test
```

La solución incluye:

* Pruebas Unitarias.
* Pruebas de Integración.

---

# Colección Bruno

Se incluye una colección del cliente Bruno para validar todos los endpoints definidos en la prueba técnica.

* https://www.usebruno.com/

Ubicación:

```text
/Bruno
```

---

# Consideraciones Técnicas

La solución fue desarrollada aplicando:

* Clean Architecture.
* Clean Code.
* Principio de Responsabilidad Única.
* Repository Pattern.
* Manejo Centralizado de Excepciones.
* Comunicación Asíncrona basada en eventos.
* Versionamiento de Base de Datos mediante Flyway.
* Despliegues reproducibles mediante Docker Compose.

---

# Autor

Juan Carlos Herrera Blandon