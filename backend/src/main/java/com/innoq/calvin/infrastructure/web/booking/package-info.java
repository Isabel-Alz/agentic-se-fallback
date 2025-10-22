/**
 * Infrastructure Layer - Web/REST Adapters für Booking
 *
 * <h2>Verantwortlichkeit</h2>
 * Dieser Package implementiert die REST-API für Raumbuchungen. Er übersetzt HTTP-Requests
 * in Use Case-Aufrufe und Domain-Objekte in HTTP-Responses.
 *
 * <h2>Enthaltene Komponenten</h2>
 * <ul>
 *   <li><b>REST Controller:</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.infrastructure.web.booking.RoomController} - POST /api/rooms/{roomId}/book, GET /api/rooms/{roomId}/availability</li>
 *       <li>{@link com.innoq.calvin.infrastructure.web.booking.BookingController} - GET /api/bookings</li>
 *     </ul>
 *   </li>
 *   <li><b>DTOs (Data Transfer Objects):</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.infrastructure.web.booking.BookRoomRequest} - Request Body für Raumbuchung</li>
 *       <li>{@link com.innoq.calvin.infrastructure.web.booking.BookingResponse} - Response mit Buchungsdetails</li>
 *       <li>{@link com.innoq.calvin.infrastructure.web.booking.BookingListResponse} - Response mit Buchungsliste</li>
 *       <li>{@link com.innoq.calvin.infrastructure.web.booking.RoomAvailabilityResponse} - Response mit Raumverfügbarkeit</li>
 *     </ul>
 *   </li>
 *   <li><b>Exception Handler:</b>
 *     <ul>
 *       <li>{@link com.innoq.calvin.infrastructure.web.booking.BookingExceptionHandler} - Globale Exception-Behandlung</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * <h2>API Endpoints</h2>
 * <h3>POST /api/rooms/{roomId}/book</h3>
 * <p><b>Erstellt eine neue Raumbuchung</b></p>
 *
 * <p><b>Request Body:</b></p>
 * <pre>
 * {
 *   "employeeId": "emp-torben",
 *   "startTime": "2025-10-17T10:00:00",
 *   "endTime": "2025-10-17T12:00:00"
 * }
 * </pre>
 *
 * <p><b>Response Codes:</b></p>
 * <ul>
 *   <li>201 Created - Buchung erfolgreich erstellt</li>
 *   <li>400 Bad Request - Ungültige Eingabedaten (z.B. Ende vor Start)</li>
 *   <li>404 Not Found - Raum existiert nicht</li>
 *   <li>409 Conflict - Raum nicht verfügbar (Doppelbuchung)</li>
 * </ul>
 *
 * <h3>GET /api/rooms/{roomId}/availability</h3>
 * <p><b>Prüft die Verfügbarkeit eines Raums für einen bestimmten Zeitraum</b></p>
 *
 * <h3>GET /api/bookings</h3>
 * <p><b>Listet alle Buchungen auf</b></p>
 *
 * <h2>Error Handling</h2>
 * Der {@link com.innoq.calvin.infrastructure.web.booking.BookingExceptionHandler} fängt
 * Domain- und Application-Exceptions und übersetzt sie in passende HTTP-Status-Codes:
 * <ul>
 *   <li>RoomNotAvailableException → 409 Conflict</li>
 *   <li>RoomNotFoundException → 404 Not Found</li>
 *   <li>IllegalArgumentException → 400 Bad Request</li>
 * </ul>
 *
 * <h2>Erlaubte Dependencies</h2>
 * <ul>
 *   <li>Application Layer (Use Cases)</li>
 *   <li>Domain Layer (für Domain-Objekte)</li>
 *   <li>Spring Web (@RestController, @RequestMapping)</li>
 *   <li>Jackson (für JSON-Serialisierung)</li>
 * </ul>
 *
 * <h2>Null-Safety</h2>
 * Alle Felder, Parameter und Rückgabewerte in diesem Package sind standardmäßig non-null.
 * Verwende {@link org.springframework.lang.Nullable @Nullable} für explizit optionale Werte.
 *
 * @see com.innoq.calvin.infrastructure.web.booking.RoomController
 * @see com.innoq.calvin.infrastructure.web.booking.BookingController
 * @see com.innoq.calvin.infrastructure.web.booking.BookingExceptionHandler
 */
@NonNullApi
@NonNullFields
package com.innoq.calvin.infrastructure.web.booking;

import org.springframework.lang.NonNullApi;
import org.springframework.lang.NonNullFields;
