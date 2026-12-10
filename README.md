# Ventra

Un ERP multitenant para negocios.

Es un proyecto de estudio, así que se enfoca solo en el nicho básico de un negocio
con inventario: nada de lógica adicional ni muy específica.

> **Estado:** fase muy muy prematura. Por ahora solo están las entidades del dominio
> y los DTOs; todavía no hay endpoints.

## Requisitos

- Java 17 o superior
- Docker y Docker Compose
- Maven no hace falta: el repo trae el wrapper (`./mvnw`)

## Cómo levantarlo

### 1. La base de datos

Corre en un contenedor de Postgres 16, publicado en el puerto **5432** del host.
Asegúrate de que esté libre.

```bash
cp .env.example .env
```

Cambia la contraseña en el `.env` y levántalo:

```bash
docker compose up -d
```

La base `ventra` se crea sola al arrancar el contenedor.

### 2. Las credenciales de la app

La url y las credenciales viven en `application-local.properties`, que **no está en
el repo**. Créalo a partir del ejemplo:

```bash
cp src/main/resources/application-local.properties.example src/main/resources/application-local.properties
```

Ajusta el host y pon la misma contraseña que dejaste en el `.env`.

### 3. Correr la app

```bash
./mvnw spring-boot:run
```

Queda en `http://localhost:8080`. Hibernate crea las tablas al arrancar
(`ddl-auto=update`), así que no hay migraciones que correr.

