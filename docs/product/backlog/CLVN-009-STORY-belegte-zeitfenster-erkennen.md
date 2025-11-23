---
Ticket-ID: CLVN-009-STORY-belegte-zeitfenster-erkennen
Created-At: 2025-10-14
Epic: CLVN-005-EPIC-auswahl-treffen
Status: To-Do
---

# Belegte Zeitfenster erkennen

## User Story
Als INNOQ-Mitarbeiter möchte ich belegte Zeitfenster eines Raums auf einen Blick erkennen, damit ich Überschneidungen vermeiden kann

## Beschreibung
Nachdem ein Mitarbeiter einen Standort und einen spezifischen Raum ausgewählt hat, benötigt er eine klare visuelle Übersicht über alle bereits gebuchten Zeitfenster dieses Raums für den ausgewählten Tag oder Zeitraum. Diese Funktion ermöglicht es dem Mitarbeiter, auf einen Blick zu sehen, wann der Raum bereits belegt ist, ohne jedes einzelne Zeitfenster manuell prüfen zu müssen. Die Darstellung der belegten Zeitfenster soll intuitiv und übersichtlich sein, beispielsweise in Form einer Timeline oder eines Kalenderviews, der die Buchungen visuell hervorhebt. Dadurch kann der Mitarbeiter schnell freie Zeitfenster identifizieren und Überschneidungen bei der eigenen Buchung vermeiden. Diese Transparenz über die Raumbelegung ist essentiell für eine effiziente Planung und trägt zur Vermeidung von Doppelbuchungen und Ressourcenkonflikten bei.

## Akzeptanzkriterien

- [ ] Das System zeigt für einen ausgewählten Raum alle belegten Zeitfenster für den gewählten Tag visuell an (z.B. Timeline, Kalenderansicht)
- [ ] Belegte Zeitfenster sind klar von verfügbaren Zeitfenstern unterscheidbar (z.B. durch Farbe, Schattierung oder andere visuelle Marker)
- [ ] Für jedes belegte Zeitfenster werden mindestens Startzeit und Endzeit angezeigt
- [ ] Die Darstellung aktualisiert sich automatisch, wenn der Nutzer ein anderes Datum oder einen anderen Raum auswählt
- [ ] Freie Zeitfenster zwischen Buchungen sind eindeutig erkennbar
- [ ] Die Zeitfenster-Übersicht ist auf Desktop-Geräten gut lesbar und übersichtlich dargestellt
- [ ] Das System berücksichtigt die intelligente Verfügbarkeitslogik und zeigt nur tatsächlich belegte Zeitfenster an (keine abgelaufenen oder stornierten Buchungen)

## Planning

### Technischer Ansatz

**API-Schnittstelle:**
- Neuer dedizierter Endpoint: `GET /api/rooms/{roomId}/bookings?date={YYYY-MM-DD}`
- Response enthält alle Raumbuchungen für den angegebenen Tag
- Struktur: `roomId`, `date`, `bookings[]` mit Details (`bookingId`, `startTime`, `endTime`, `employeeId`)

**Frontend-Komponente:**
- Horizontale Timeline-View für Bürozeiten (08:00 - 20:00)
- Stunden werden horizontal dargestellt
- Belegte Zeitfenster als farbige Blöcke/Kästchen über der Zeitachse
- Meetingtitel direkt im Block angezeigt (Text-Truncate bei Platzmangel)
- Hover-Tooltip zeigt vollständige Details (vollständiger Titel, Start-/Endzeit, Mitarbeiter-Info)

**Integration:**
- Timeline wird im `BookingModal` nach Raumauswahl angezeigt
- Automatische Aktualisierung bei Datum- oder Raum-Wechsel
- React Query Hook für Daten-Fetching mit Caching (2 Min `staleTime`)
- Cache-Invalidierung nach erfolgreicher Buchung

### Subtasks
Die Umsetzung erfolgt in folgender Reihenfolge:
1. Backend: API-Endpoint für Raumbuchungen implementieren
2. Frontend: API-Integration (Hook, Client-Funktion, TypeScript-Typen)
3. Frontend: Timeline-Komponente entwickeln und ins BookingModal integrieren

## Subtasks
- [CLVN-027-SUBTASK-backend-raumbuchungen-endpoint](./CLVN-027-SUBTASK-backend-raumbuchungen-endpoint.md)
- [CLVN-028-SUBTASK-frontend-api-integration-raumbuchungen](./CLVN-028-SUBTASK-frontend-api-integration-raumbuchungen.md)
- [CLVN-029-SUBTASK-frontend-timeline-komponente](./CLVN-029-SUBTASK-frontend-timeline-komponente.md)

## Definition of Done
- [ ] Akzeptanzkriterien erfüllt
- [ ] Min. 1 Unit Test geschrieben
- [ ] Manuell getestet
- [ ] Dokumentation geupdated
