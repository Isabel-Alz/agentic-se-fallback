/**
 * Infrastructure Layer - Persistence Adapters
 *
 * <h2>Verantwortlichkeit</h2>
 * Dieser Package implementiert die Persistierungslogik mit Spring Data JDBC.
 * Er übersetzt zwischen Domain-Modellen und Datenbank-Repräsentationen.
 *
 * <h2>Enthaltene Komponenten</h2>
 * <ul>
 *   <li><b>Repository Implementierungen:</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.infrastructure.persistence.SpringDataJdbcRoomRepository} -
 *           Implementiert {@link com.innoq.calvin.application.booking.RoomRepository}</li>
 *     </ul>
 *   </li>
 *   <li><b>Konfiguration:</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.infrastructure.persistence.JdbcConfig} -
 *           Registriert Custom Converters und aktiviert JDBC Repositories</li>
 *     </ul>
 *   </li>
 *   <li><b>Custom Converters:</b> (siehe {@link com.innoq.calvin.infrastructure.persistence.converters})
 *     <ul>
 *       <li>RoomIdConverter - String ↔ RoomId</li>
 *       <li>EmployeeIdConverter - String ↔ EmployeeId</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * <h2>Datenbank-Schema</h2>
 * <p><b>Tabelle: room</b></p>
 * <ul>
 *   <li>id (VARCHAR, PK) - Raum-ID</li>
 *   <li>name (VARCHAR) - Raumname</li>
 * </ul>
 *
 * <p><b>Tabelle: booking</b></p>
 * <ul>
 *   <li>id (UUID, PK) - Buchungs-ID</li>
 *   <li>room_id (VARCHAR, FK) - Referenz auf Raum</li>
 *   <li>employee_id (VARCHAR) - Mitarbeiter-ID</li>
 *   <li>start_time (TIMESTAMP) - Startzeit</li>
 *   <li>end_time (TIMESTAMP) - Endzeit</li>
 * </ul>
 *
 * <h2>Spring Data JDBC</h2>
 * <p>Verwendet Spring Data JDBC anstelle von JPA aus folgenden Gründen:</p>
 * <ul>
 *   <li>Keine Lazy Loading - explizite Aggregat-Grenzen</li>
 *   <li>Keine automatischen Updates - vollständige Kontrolle über Persistierung</li>
 *   <li>Einfacheres Mapping - keine komplexe OR-Mapper-Logik</li>
 *   <li>Transaktionsgrenzen = Aggregat-Grenzen</li>
 * </ul>
 *
 * <h2>Aggregate Mapping</h2>
 * <p>Das Room Aggregate wird als Ganzes geladen und gespeichert:</p>
 * <ul>
 *   <li>Room (Aggregate Root) → room Tabelle</li>
 *   <li>List&lt;Booking&gt; (Entities) → booking Tabelle mit FK zu room</li>
 * </ul>
 *
 * <h2>Flyway Migrations</h2>
 * <p>Datenbankschema wird über Flyway verwaltet:</p>
 * <ul>
 *   <li>V1__create_room_and_booking_tables.sql - Initiales Schema</li>
 * </ul>
 *
 * <h2>Erlaubte Dependencies</h2>
 * <ul>
 *   <li>Application Layer (Repository Interfaces)</li>
 *   <li>Domain Layer (Aggregates, Entities, Value Objects)</li>
 *   <li>Spring Data JDBC</li>
 *   <li>Flyway</li>
 * </ul>
 *
 * <h2>Null-Safety</h2>
 * Alle Felder, Parameter und Rückgabewerte in diesem Package sind standardmäßig non-null.
 * Verwende {@link org.springframework.lang.Nullable @Nullable} für explizit optionale Werte.
 *
 * @see com.innoq.calvin.infrastructure.persistence.SpringDataJdbcRoomRepository
 * @see com.innoq.calvin.infrastructure.persistence.JdbcConfig
 * @see com.innoq.calvin.infrastructure.persistence.converters
 */
@NonNullApi
@NonNullFields
package com.innoq.calvin.infrastructure.persistence;

import org.springframework.lang.NonNullApi;
import org.springframework.lang.NonNullFields;
