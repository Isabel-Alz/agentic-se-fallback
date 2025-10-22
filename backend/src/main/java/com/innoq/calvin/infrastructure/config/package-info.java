/**
 * Infrastructure Layer - Configuration
 *
 * <h2>Verantwortlichkeit</h2>
 * Dieser Package enthält die globale Konfiguration der Anwendung,
 * inklusive Security, Web und weiterer Cross-Cutting Concerns.
 *
 * <h2>Enthaltene Konfigurationen</h2>
 * <ul>
 *   <li><b>SecurityConfig:</b> Spring Security Konfiguration
 *     <ul>
 *       <li>Aktuell: Alle Endpoints offen (permitAll) für Entwicklung</li>
 *       <li>CSRF deaktiviert für REST-API</li>
 *       <li>TODO: Später Authentication/Authorization implementieren</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * <h2>Zukünftige Konfigurationen</h2>
 * <ul>
 *   <li>CORS-Konfiguration für Frontend-Integration</li>
 *   <li>Authentication Provider (LDAP, OAuth2, etc.)</li>
 *   <li>Logging-Konfiguration</li>
 *   <li>Monitoring/Observability (Actuator, Metrics)</li>
 * </ul>
 *
 * <h2>Null-Safety</h2>
 * Alle Felder, Parameter und Rückgabewerte in diesem Package sind standardmäßig non-null.
 * Verwende {@link org.springframework.lang.Nullable @Nullable} für explizit optionale Werte.
 *
 * @see com.innoq.calvin.infrastructure.config.SecurityConfig
 */
@NonNullApi
@NonNullFields
package com.innoq.calvin.infrastructure.config;

import org.springframework.lang.NonNullApi;
import org.springframework.lang.NonNullFields;
