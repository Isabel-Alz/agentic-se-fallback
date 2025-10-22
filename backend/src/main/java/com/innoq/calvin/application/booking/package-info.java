/**
 * Application Layer - Booking Use Cases
 *
 * <h2>Verantwortlichkeit</h2>
 * Dieser Package orchestriert die Geschäftslogik und definiert die Ports (Interfaces)
 * für externe Abhängigkeiten. Er ist die Schnittstelle zwischen Domain und Infrastructure.
 *
 * <h2>Enthaltene Komponenten</h2>
 * <ul>
 *   <li><b>Use Cases:</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.application.booking.BookRoomUseCase} - Orchestriert den Raumbuchungsprozess</li>
 *     </ul>
 *   </li>
 *   <li><b>Ports (Repository Interfaces):</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.application.booking.RoomRepository} - Abstraktion für Raum-Persistierung</li>
 *     </ul>
 *   </li>
 *   <li><b>Application Exceptions:</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.application.booking.RoomNotFoundException} - Raum nicht gefunden</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * <h2>Use Case Flow: Raum buchen</h2>
 * <ol>
 *   <li>Raum aus Repository laden (RoomNotFoundException wenn nicht vorhanden)</li>
 *   <li>Raum buchen über Domain-Methode (RoomNotAvailableException bei Konflikt)</li>
 *   <li>Geänderten Raum persistieren</li>
 *   <li>Buchungs-ID zurückgeben</li>
 * </ol>
 *
 * <h2>Transaktionsgrenzen</h2>
 * Use Cases definieren Transaktionsgrenzen (@Transactional). Jeder Use Case entspricht
 * einer atomaren Geschäftsoperation.
 *
 * <h2>Dependency Direction</h2>
 * <pre>
 * Infrastructure → Application → Domain
 *                    (Ports)
 * </pre>
 * Infrastructure implementiert die Ports, Application definiert sie.
 *
 * <h2>Erlaubte Dependencies</h2>
 * <ul>
 *   <li>Domain Layer (alle Packages)</li>
 *   <li>Spring Framework (@Service, @Transactional)</li>
 *   <li>JMolecules (@Repository für Port-Interfaces)</li>
 * </ul>
 *
 * <h2>Verbotene Dependencies</h2>
 * <ul>
 *   <li>Infrastructure Layer</li>
 *   <li>Konkrete Repository-Implementierungen</li>
 *   <li>REST/Web-Layer Details</li>
 * </ul>
 *
 * <h2>Null-Safety</h2>
 * Alle Felder, Parameter und Rückgabewerte in diesem Package sind standardmäßig non-null.
 * Verwende {@link org.springframework.lang.Nullable @Nullable} für explizit optionale Werte.
 *
 * @see com.innoq.calvin.application.booking.BookRoomUseCase
 * @see com.innoq.calvin.application.booking.RoomRepository
 */
@NonNullApi
@NonNullFields
package com.innoq.calvin.application.booking;

import org.springframework.lang.NonNullApi;
import org.springframework.lang.NonNullFields;
