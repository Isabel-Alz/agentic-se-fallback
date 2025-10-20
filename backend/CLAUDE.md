# Backend Architektur

Diese Datei dokumentiert die Architektur und Entwicklungsrichtlinien für das Calvin Backend.

## Architekturüberblick

Das Calvin Backend folgt einer **Hexagonalen Architektur** (Ports & Adapters) kombiniert mit **Domain-Driven Design (DDD)**. Implementierung mit Spring Data JDBC und JMolecules.

## Hexagonale Architektur

**Drei Schichten:**

1. **Domain**: Aggregates, Entities, Value Objects, Domain Services
2. **Application**: Use Cases (Ports), Application Services
3. **Infrastructure**: Adapters (REST, Database, External Services)

**Abhängigkeitsregel:** Infrastructure → Application → Domain (nur über Ports/Interfaces)

**Kernprinzipien:**

- Domain ist unabhängig von technischen Details
- Abhängigkeiten zeigen nach innen
- Ports = Interfaces, Adapters = Implementierungen

## DDD-Konzepte

### Aggregates

- Java-Klassen mit `@AggregateRoot`, `@Table`, `@Id` (final)
- Erlauben Zustandsänderungen (void Methoden)
- Enthalten Geschäftslogik, klein und fokussiert
- Transaktionsgrenzen = Aggregate-Grenzen

### Entities

- Records mit `@Entity` und `@With(AccessLevel.PRIVATE)`
- Haben Identität (ID)
- Nur öffentliche Business-Methoden

### Value Objects

- Records mit `@ValueObject` und `@With(AccessLevel.PRIVATE)`
- Keine Identität, immutable, Gleichheit über Werte
- Nur öffentliche Business-Methoden

### Repositories

- Interfaces mit `@Repository` (Application Layer)
- Nur für Aggregate Roots

### Domain Services

- Mit `@Service` annotiert
- Für Logik über mehrere Aggregates

## Layer-Regeln

### Domain Layer

- Nur Geschäftslogik
- **Erlaubte Annotationen:** JMolecules, Lombok (`@With`), Spring Data JDBC (`@Id`, `@Table`, `@Column`)
- Keine anderen Framework-Dependencies

### Application Layer

- Definiert Ports (Use Cases, Repositories)
- Orchestriert Use Cases
- Keine technischen Details

### Infrastructure Layer

- Implementiert Ports
- Alle technischen Details (REST, DB, External Services)
- Spring-Annotationen (`@RestController`, `@Component`)

## Technologie-Stack

- **JMolecules**: `@AggregateRoot`, `@Entity`, `@ValueObject`, `@Repository`, `@Service`
- **Spring Data JDBC**: Annotationen im Domain Layer erlaubt, keine Mapper nötig, keine Lazy Loading
- **Lombok**: `@With(AccessLevel.PRIVATE)` für Records

## Implementierung

### Aggregates

- Factory-Methoden (z.B. `create()`)
- Unveränderliche Felder als `final`
- Validation im Konstruktor

### Entities & Value Objects

- Validation im Compact Constructor
- Private `with*()`, öffentliche Business-Methoden
- Referenzen auf andere Aggregates über IDs (nicht direkt einbetten)

### Domain Events

- Als Records (Value Objects)
- Aggregates sammeln Events in interner Liste
- `getDomainEvents()` und `clearDomainEvents()` Methoden

### Aggregate ID Konvertierung

- Custom Converters im Infrastructure Layer
- `@ReadingConverter` und `@WritingConverter`

### H2 Kompatibilität

- Benutze in @MappedCollection, @Title and @Column Annotations IMMER screaming snake case. Z.B. @MappedCollection(idColumn = "ROOM_ID")

## Testing

- **Domain**: Unit Tests, keine Framework-Dependencies
- **Application**: Unit Tests mit Mocks (`@ExtendWith(MockitoExtension.class)`)
- **Infrastructure**: Integration Tests (`@SpringBootTest`)

## Checkliste

- [ ] Aggregates: Java-Klassen mit `@AggregateRoot`, `@Table`, `@Id` (final)
- [ ] Entities/Value Objects: Records mit `@With(AccessLevel.PRIVATE)`
- [ ] Validation im Compact Constructor bzw. Konstruktor
- [ ] Nur öffentliche Business-Methoden bei Records
- [ ] Aggregates klein und fokussiert, Referenzen über IDs
- [ ] Repositories nur für Aggregate Roots
- [ ] Alle DDD-Konzepte mit JMolecules annotiert
- [ ] Abhängigkeiten zeigen nach innen
- [ ] Tests auf allen Layern

## Ressourcen

- [JMolecules](https://github.com/xmolecules/jmolecules)
- [Spring Data JDBC](https://spring.io/projects/spring-data-jdbc)
- [Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)
- [Domain-Driven Design](https://www.domainlanguage.com/ddd/)
