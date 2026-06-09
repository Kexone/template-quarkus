# Java Maven Postgres — Quarkus Template

REST API backend built with **Java 25**, **Quarkus 3.36**, and **PostgreSQL**. Intended as a starting point for Kubernetes-deployed services: one table, one API endpoint, full Docker support out of the box.

**Tech stack:**

| Layer | Technology |
|---|---|
| Language | Java 25 |
| Framework | Quarkus 3.36 |
| Build | Maven 3.9 |
| Database | PostgreSQL 16 |
| Migrations | Liquibase |
| ORM | Hibernate ORM / Panache |
| Connection pool | Agroal |
| API docs | SmallRye OpenAPI (Swagger UI) |

The application starts on port **8080**. The Swagger UI is available at `/swagger-ui` and the OpenAPI spec at `/swagger`.

---

## Project Structure

```
src/main/java/com/prorocketeers/
├── GreetingResource.java             # GET /hello
├── InfoResource.java                 # GET /api/info
├── config/
│   └── DatabaseUrlConfigSource.java  # Parses DATABASE_URL into Quarkus config
└── starship/
    ├── Starship.java                 # JPA entity: id, name
    ├── StarshipRepository.java       # Panache repository
    ├── StarshipService.java          # Business logic layer
    └── StarshipResource.java         # GET /api/starship

src/main/resources/
├── application.properties            # Quarkus / datasource / OpenAPI config
└── db/
    ├── changeLog.xml                 # Liquibase root changelog
    └── migration/
        └── V1__init.sql              # Creates starship table + seed data
```

**Key design decisions:**

- `DatabaseUrlConfigSource` is a custom MicroProfile `ConfigSource` (ordinal 275) that parses a `DATABASE_URL` in `postgres://` format and maps it to `quarkus.datasource.*` properties, taking precedence over `application.properties` (ordinal 250). When `DATABASE_URL` is absent, the individual `DB_*` variables are used instead.
- `schema-management.strategy=none` — Hibernate does not touch the schema. All schema changes go through Liquibase migrations in `db/migration/`.
- `Starship` is the demo entity. To add your own domain: create a new entity, a Panache repository, a Liquibase changeset in `db/migration/`, and a resource class. The demo files can be deleted once you no longer need them.
- The Dockerfile uses a **multi-stage build**: the first stage (`eclipse-temurin:25-jdk`) downloads dependencies and packages the app with the Maven wrapper; the second stage (`ubi9/openjdk-25-runtime`) copies only the Quarkus fast-jar, keeping the final image small.
- Quarkus **Dev Services** automatically starts a PostgreSQL container when running `mvn quarkus:dev`, so no local database setup is needed for development.

---

## Environment Variables

The application runs on port **8080** and requires a PostgreSQL database.

### Option A — Individual variables (used in Docker Compose)

| Variable | Default | Description |
|---|---|---|
| `DB_HOST` | `quarkus-postgres` | Database host |
| `DB_PORT` | `5432` | Database port |
| `DB_NAME` | `spacedb` | Database name |
| `DB_USER` | `postgres` | Database user |
| `DB_PASSWORD` | `postgres` | Database password |
| `DB_SSL_MODE` | `prefer` | SSL mode — `disable`, `require`, `verify-full`, etc. |

### Option B — Single connection URL

| Variable | Example |
|---|---|
| `DATABASE_URL` | `postgres://user:pass@host:5432/dbname?sslmode=require` |

`DATABASE_URL` takes precedence over individual `DB_*` variables when both are set.

---

## Running Locally

### Development mode (recommended)

```bash
mvn quarkus:dev
```

Quarkus Dev Services automatically starts a PostgreSQL container via Docker. No database configuration needed. Hot reload is enabled.

### With Docker Compose

```bash
docker compose up
```

Builds the application image and starts it together with a PostgreSQL instance. No additional configuration needed.

### Standalone

```bash
# build
mvn package -DskipTests

# run — Option A
DB_HOST=localhost DB_USER=postgres DB_PASSWORD=secret java -jar target/quarkus-app/quarkus-run.jar

# run — Option B
DATABASE_URL=postgres://postgres:postgres@localhost:5432/spacedb java -jar target/quarkus-app/quarkus-run.jar
```

---

## API Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/hello` | Plain text greeting |
| `GET` | `/api/info` | Backend technology info |
| `GET` | `/api/starship` | List all starships |
| `GET` | `/swagger-ui` | Swagger UI |
| `GET` | `/swagger` | OpenAPI spec (JSON/YAML) |
