/**
 * Custom Converters für Value Objects
 *
 * <h2>Verantwortlichkeit</h2>
 * Dieser Package enthält Spring Data JDBC Converters zur Konvertierung von
 * Domain Value Objects in Datenbank-Primitive und zurück.
 *
 * <h2>Converter</h2>
 * <ul>
 *   <li><b>RoomIdReadingConverter / RoomIdWritingConverter:</b> String ↔ RoomId</li>
 *   <li><b>EmployeeIdReadingConverter / EmployeeIdWritingConverter:</b> String ↔ EmployeeId</li>
 * </ul>
 *
 * <h2>Hinweise</h2>
 * <p>BookingPeriod wird NICHT über Converter gemappt, sondern direkt über die
 * Felder start_time und end_time in der Booking Entity. Spring Data JDBC
 * erkennt die Record-Struktur automatisch und mapped die Felder entsprechend.</p>
 *
 * <h2>Registrierung</h2>
 * <p>Alle Converters werden in {@link com.innoq.calvin.infrastructure.persistence.JdbcConfig}
 * registriert.</p>
 *
 * <h2>Null-Safety</h2>
 * Alle Felder, Parameter und Rückgabewerte in diesem Package sind standardmäßig non-null.
 * Verwende {@link org.springframework.lang.Nullable @Nullable} für explizit optionale Werte.
 *
 * @see com.innoq.calvin.infrastructure.persistence.JdbcConfig
 */
@NonNullApi
@NonNullFields
package com.innoq.calvin.infrastructure.persistence.converters;

import org.springframework.lang.NonNullApi;
import org.springframework.lang.NonNullFields;
