/**
 * Domain Layer - Booking Bounded Context
 *
 * <h2>Verantwortlichkeit</h2>
 * Dieser Package enthält die Kerngeschäftslogik für Raumbuchungen.
 * Er ist vollständig unabhängig von technischen Details und Framework-Abhängigkeiten.
 *
 * <h2>Enthaltene DDD Building Blocks</h2>
 * <ul>
 *   <li><b>Aggregate Root:</b> {@link com.innoq.calvin.domain.booking.Room} - Verwaltet Raumbuchungen und deren Verfügbarkeit</li>
 *   <li><b>Entity:</b> {@link com.innoq.calvin.domain.booking.Booking} - Repräsentiert eine einzelne Raumbuchung</li>
 *   <li><b>Value Objects:</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.domain.booking.RoomId} - Eindeutige Raum-Identifikation</li>
 *       <li>{@link com.innoq.calvin.domain.booking.EmployeeId} - Eindeutige Mitarbeiter-Identifikation</li>
 *       <li>{@link com.innoq.calvin.domain.booking.BookingPeriod} - Zeitraum einer Buchung mit Überschneidungslogik</li>
 *     </ul>
 *   </li>
 *   <li><b>Domain Exception:</b> {@link com.innoq.calvin.domain.booking.RoomNotAvailableException} - Wird bei Ressourcenkonflikten geworfen</li>
 * </ul>
 *
 * <h2>Geschäftsregeln</h2>
 * <ul>
 *   <li>Ein Raum kann nicht mehrfach für überschneidende Zeiträume gebucht werden (Doppelbuchungs-Prävention)</li>
 *   <li>Buchungszeiträume müssen gültig sein (Ende nach Start)</li>
 *   <li>Die Verfügbarkeitslogik liegt im Room Aggregate und prüft Überschneidungen automatisch</li>
 * </ul>
 *
 * <h2>Erlaubte Dependencies</h2>
 * <ul>
 *   <li>JMolecules Annotations (@AggregateRoot, @Entity, @ValueObject)</li>
 *   <li>Lombok (@With für private Record-Manipulation)</li>
 *   <li>Spring Data JDBC Annotations (@Id, @Table, @Column) - nur für Persistenz-Mapping</li>
 *   <li>Java Standard Library</li>
 * </ul>
 *
 * <h2>Verbotene Dependencies</h2>
 * <ul>
 *   <li>Spring Framework (außer Spring Data JDBC Annotations)</li>
 *   <li>Infrastruktur-Details (REST, Datenbank-Implementierungen)</li>
 *   <li>Application Layer</li>
 * </ul>
 *
 * <h2>Null-Safety</h2>
 * Alle Felder, Parameter und Rückgabewerte in diesem Package sind standardmäßig non-null.
 * Verwende {@link org.springframework.lang.Nullable @Nullable} für explizit optionale Werte.
 *
 * @see com.innoq.calvin.domain.booking.Room
 * @see com.innoq.calvin.domain.booking.Booking
 * @see com.innoq.calvin.domain.booking.BookingPeriod
 */
@NonNullApi
@NonNullFields
package com.innoq.calvin.domain.booking;

import org.springframework.lang.NonNullApi;
import org.springframework.lang.NonNullFields;
