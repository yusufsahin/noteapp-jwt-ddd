# Note API - DDD/CQRS Architecture

## Overview
A Note Management API built with Domain-Driven Design (DDD) and CQRS principles using Spring Boot and Spring Modulith.

## Architecture

### Bounded Context: Notes
The application is organized around the **Notes** bounded context with the following layers:

#### 1. Domain Layer (`domain/`)
- **Aggregates**: `Note` (Aggregate Root)
- **Value Objects**: `NoteId`, `NoteContent`
- **Domain Events**: `NoteCreatedEvent`, `NoteUpdatedEvent`, `NoteDeletedEvent`
- **Repository Interface**: `NoteRepository`
- **Exceptions**: `NoteNotFoundException`

#### 2. Application Layer (`application/`)
- **Commands**: `CreateNoteCommand`, `UpdateNoteCommand`, `DeleteNoteCommand`
- **Queries**: `GetNoteQuery`, `GetAllNotesQuery`
- **Handlers**: `NoteCommandHandler`, `NoteQueryHandler`
- **DTOs**: `NoteResponse`, `CreateNoteRequest`, `UpdateNoteRequest`

#### 3. Infrastructure Layer (`infrastructure/`)
- **Repository Implementation**: `NoteRepositoryImpl`
- **JPA Repository**: `JpaNoteRepository`
- **Event Listeners**: `NoteEventListener`

#### 4. Presentation Layer (`presentation/`)
- **Controllers**: `NoteController`
- **Exception Handlers**: `GlobalExceptionHandler`

## Key Features

### CQRS Pattern
- **Commands**: Handle write operations (Create, Update, Delete)
- **Queries**: Handle read operations (Get, List)
- Separate handlers for commands and queries
- Clear separation of concerns

### DDD Principles
- **Aggregate Root**: Note entity manages consistency boundaries
- **Value Objects**: Immutable objects (NoteId, NoteContent)
- **Domain Events**: Published on state changes
- **Repository Pattern**: Abstract data access
- **Ubiquitous Language**: Domain concepts in code

### Spring Modulith Integration
- Bounded context as application module
- Event-driven architecture
- Loose coupling between modules
- Domain events externalization

## API Endpoints

### Create Note
```http
POST /api/notes
Content-Type: application/json

{
  "title": "My Note",
  "body": "Note content"
}
```

### Get Note
```http
GET /api/notes/{id}
```

### Get All Notes
```http
GET /api/notes
```

### Update Note
```http
PUT /api/notes/{id}
Content-Type: application/json

{
  "title": "Updated Title",
  "body": "Updated content"
}
```

### Delete Note
```http
DELETE /api/notes/{id}
```

## Technology Stack
- Java 25
- Spring Boot 4.0.2
- Spring Modulith 2.0.2
- Spring Data JPA
- PostgreSQL
- Lombok
- Hibernate 7.2.1

## Running the Application

### Start PostgreSQL
```bash
docker-compose up -d
```

### Run the Application
```bash
./gradlew bootRun
```

The API will be available at `http://localhost:8080`

## Database
- **Database**: PostgreSQL
- **Name**: notedb
- **Username**: postgres
- **Password**: postgres
- **Port**: 5432

## Project Structure
```
noteapi/
├── notes/                          # Note Bounded Context
│   ├── domain/
│   │   ├── model/                  # Entities, Value Objects, Events
│   │   ├── repository/             # Repository Interface
│   │   └── exception/              # Domain Exceptions
│   ├── application/
│   │   ├── command/                # Commands
│   │   ├── query/                  # Queries
│   │   ├── handler/                # Command & Query Handlers
│   │   └── dto/                    # DTOs
│   ├── infrastructure/
│   │   ├── persistence/            # Repository Implementation
│   │   └── event/                  # Event Listeners
│   └── presentation/
│       ├── api/                    # REST Controllers
│       └── exception/              # Exception Handlers
└── config/                         # Application Configuration
```

## Design Patterns
- **Aggregate Pattern**: Note as aggregate root
- **Repository Pattern**: Data access abstraction
- **CQRS**: Command-Query separation
- **Event Sourcing**: Domain events for state changes
- **DTO Pattern**: Data transfer objects
- **Adapter Pattern**: Repository implementation
