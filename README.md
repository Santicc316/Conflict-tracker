# 🌍 Conflict Tracker API

API REST per gestionar informació sobre conflictes bèl·lics a nivell mundial, desenvolupada amb **Spring Boot 3** i **Spring Data JPA**.

## 📋 Característiques

- ✅ **CRUD complet** per a `Conflict`, `Faction`, `Event`
- ✅ **Arquitectura per capes** (Controller → Service → Repository)
- ✅ **DTOs** desacoblats del model de dades
- ✅ **Validacions** amb Bean Validation
- ✅ **Endpoints de consulta avançats** (filtres per estat, conflictes per país)
- ✅ **Frontend Thymeleaf** amb llistat, detall i formulari de creació
- ✅ **Gestió global d'errors** amb `@RestControllerAdvice`
- ✅ **Base de dades**: H2 (dev) o PostgreSQL (prod), via perfils Spring
- ✅ **data.sql** amb conflictes reals per a proves immediates

## 🏗️ Arquitectura

```
src/main/java/com/example/conflicttracker/
├── ConflictTrackerApplication.java
├── model/                     ← Entitats JPA (@Entity)
│   ├── Conflict.java
│   ├── ConflictStatus.java     (enum)
│   ├── Faction.java
│   ├── Event.java
│   └── Country.java
├── dto/                       ← Request + Response DTOs
│   ├── ConflictRequestDTO.java
│   ├── ConflictResponseDTO.java
│   ├── FactionRequestDTO.java
│   ├── FactionResponseDTO.java
│   ├── EventRequestDTO.java
│   ├── EventResponseDTO.java
│   └── CountryDTO.java
├── repository/                ← Spring Data JPA
│   ├── ConflictRepository.java
│   ├── FactionRepository.java
│   ├── EventRepository.java
│   └── CountryRepository.java
├── service/                   ← Lògica de negoci
│   ├── ConflictService.java
│   ├── FactionService.java
│   ├── EventService.java
│   ├── CountryService.java
│   └── DTOMapper.java
├── controller/                ← Endpoints REST (/api/v1)
│   ├── ConflictController.java
│   ├── FactionController.java
│   ├── EventController.java
│   └── CountryController.java
├── webcontroller/             ← Vistes Thymeleaf (/web)
│   └── ConflictWebController.java
└── exception/                 ← Gestió d'errors
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

## 🚀 Com executar

### Requisits

- Java 17+
- Maven 3.8+

### Mode desenvolupament (H2 in-memory)

```bash
./mvnw spring-boot:run
```

L'aplicació estarà disponible a:

- **API REST:** http://localhost:8080/api/v1/conflicts
- **Frontend Thymeleaf:** http://localhost:8080/web/conflicts
- **Consola H2:** http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:conflicttracker`, user: `sa`, sense password)

### Mode producció (PostgreSQL)

Configura les variables d'entorn:

```bash
export SPRING_PROFILES_ACTIVE=prod
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/conflicttracker
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=...
./mvnw spring-boot:run
```

### Compilar JAR

```bash
./mvnw clean package
java -jar target/conflict-tracker-0.0.1-SNAPSHOT.jar
```

## 📡 Endpoints de l'API

Tots els endpoints viuen sota el prefix `/api/v1`.

### Conflicts

| Mètode | URL | Descripció |
|---|---|---|
| GET | `/conflicts` | Llista tots els conflictes |
| GET | `/conflicts?status=ACTIVE` | Filtra per estat (ACTIVE, FROZEN, ENDED) |
| GET | `/conflicts/{id}` | Detalls d'un conflicte |
| POST | `/conflicts` | Crea un conflicte |
| PUT | `/conflicts/{id}` | Actualitza un conflicte |
| DELETE | `/conflicts/{id}` | Elimina un conflicte |

### Factions

| Mètode | URL | Descripció |
|---|---|---|
| GET | `/factions` | Llista totes les faccions |
| GET | `/factions/{id}` | Detall |
| POST | `/factions` | Crea |
| PUT | `/factions/{id}` | Actualitza |
| DELETE | `/factions/{id}` | Elimina |

### Events

| Mètode | URL | Descripció |
|---|---|---|
| GET | `/events` | Llista tots els esdeveniments |
| GET | `/events?conflictId=1` | Filtra per conflicte |
| GET | `/events/{id}` | Detall |
| POST | `/events` | Crea |
| PUT | `/events/{id}` | Actualitza |
| DELETE | `/events/{id}` | Elimina |

### Countries

| Mètode | URL | Descripció |
|---|---|---|
| GET | `/countries` | Llista tots els països |
| GET | `/countries/{code}` | Detall per codi ISO (ex: `UKR`) |
| GET | `/countries/{code}/conflicts` | Conflictes on aquest país està involucrat |

## 🔧 Exemples d'ús

### Llistar conflictes actius

```bash
curl http://localhost:8080/api/v1/conflicts?status=ACTIVE
```

### Veure conflictes a Ucraïna

```bash
curl http://localhost:8080/api/v1/countries/UKR/conflicts
```

### Crear un conflicte

```bash
curl -X POST http://localhost:8080/api/v1/conflicts \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Nou Conflicte",
    "startDate": "2024-01-15",
    "status": "ACTIVE",
    "description": "Descripció del conflicte",
    "countryIds": [1, 2]
  }'
```

### Crear una facció lligada a un conflicte

```bash
curl -X POST http://localhost:8080/api/v1/factions \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Forces Defensives",
    "conflictId": 1,
    "supportingCountryIds": [3, 4]
  }'
```

### Afegir un esdeveniment

```bash
curl -X POST http://localhost:8080/api/v1/events \
  -H "Content-Type: application/json" \
  -d '{
    "eventDate": "2024-03-15",
    "location": "Kyiv",
    "description": "Esdeveniment clau",
    "conflictId": 1
  }'
```

### Eliminar un conflicte

```bash
curl -X DELETE http://localhost:8080/api/v1/conflicts/1
```

## 🌐 Frontend Thymeleaf

Disponible a http://localhost:8080/web/conflicts amb:

- **`/web/conflicts`** — Taula amb tots els conflictes + filtres per estat
- **`/web/conflicts/{id}`** — Vista de detall amb països, faccions i esdeveniments
- **`/web/conflicts/new`** — Formulari de creació amb validació

## 🗃️ Model de dades

```
┌────────────┐         ┌──────────────┐         ┌──────────┐
│  Conflict  │◄────────│   Faction    │────────►│ Country  │
│            │ 1   M   │              │ M     M │          │
│  - name    │         │  - name      │         │  - name  │
│  - status  │         │              │         │  - code  │
│  - dates   │         └──────────────┘         └──────────┘
│  - countries│ M ─────────────────────────────────► M
│            │
│            │ 1
└─────┬──────┘
      │
      │ M
      ▼
┌────────────┐
│   Event    │
│            │
│  - date    │
│  - location│
└────────────┘
```

## 📊 Dades inicials

S'inclouen **6 conflictes**, **10 països**, **6 faccions** i **10 esdeveniments** reals a `data.sql`. La base de dades es popula automàticament en arrencar l'aplicació (només en mode `dev` amb H2).

## 🛠️ Stack tecnològic

- Java 17
- Spring Boot 3.3.5
- Spring Data JPA / Hibernate
- Spring Web (REST API)
- Spring Validation
- Thymeleaf (frontend)
- H2 Database (dev)
- PostgreSQL (prod)
- Maven

## 📝 Llicència

Projecte acadèmic — Mòdul Programació Fullstack.
