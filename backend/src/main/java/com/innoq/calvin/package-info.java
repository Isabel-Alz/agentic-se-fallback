/**
 * Calvin - Internes Raum- und Arbeitsplatzbuchungssystem
 *
 * <h2>Projektüberblick</h2>
 * Calvin ist INNOQs internes Buchungssystem zur Verwaltung von Ressourcen
 * (Räume, Arbeitsplätze) an 8 Bürostandorten.
 *
 * <h2>Architektur</h2>
 * Das Projekt folgt einer Hexagonalen Architektur (Ports & Adapters) kombiniert
 * mit Domain-Driven Design (DDD).
 *
 * <h3>Layer-Struktur</h3>
 * <ul>
 *   <li><b>Domain Layer:</b> {@link com.innoq.calvin.domain} - Geschäftslogik, Aggregates, Entities, Value Objects</li>
 *   <li><b>Application Layer:</b> {@link com.innoq.calvin.application} - Use Cases, Ports (Repository Interfaces)</li>
 *   <li><b>Infrastructure Layer:</b> {@link com.innoq.calvin.infrastructure} - Adapters (REST, Database, Config)</li>
 * </ul>
 *
 * <h2>Technologie-Stack</h2>
 * <ul>
 *   <li>Spring Boot 3.5.6</li>
 *   <li>Spring Data JDBC</li>
 *   <li>JMolecules für DDD Annotations</li>
 *   <li>H2 Database (In-Memory)</li>
 *   <li>Java 21</li>
 * </ul>
 *
 * <h2>Null-Safety</h2>
 * Alle Felder, Parameter und Rückgabewerte in diesem Package sind standardmäßig non-null.
 * Verwende {@link org.springframework.lang.Nullable @Nullable} für explizit optionale Werte.
 *
 * @see com.innoq.calvin.domain
 * @see com.innoq.calvin.application
 * @see com.innoq.calvin.infrastructure
 */
@NonNullApi
@NonNullFields
package com.innoq.calvin;

import org.springframework.lang.NonNullApi;
import org.springframework.lang.NonNullFields;
