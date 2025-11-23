---
Ticket-ID: CLVN-015-STORY-meetingtitel-eingeben
Created-At: 2025-10-14
Epic: CLVN-012-EPIC-raum-buchen
Status: To-Do
---

# Meetingtitel eingeben

## User Story

Als INNOQ-Mitarbeiter möchte ich einen Meetingtitel eingeben können, damit andere Mitarbeiter den Zweck der Buchung erkennen können

## Beschreibung

Der Mitarbeiter hat bereits einen Raum ausgewählt, Datum und Zeit festgelegt, und befindet sich im Buchungsformular. Um die Raumbuchung für andere Mitarbeiter nachvollziehbar und transparent zu gestalten, soll er die Möglichkeit haben, einen aussagekräftigen Meetingtitel einzugeben. Der Meetingtitel ist das zentrale Identifikationsmerkmal einer Buchung und erscheint in allen Übersichten, Kalendern und Buchungsbestätigungen.

Der Meetingtitel dient als Hauptüberschrift der Buchung und hilft anderen Mitarbeitern zu verstehen, welche Art von Meeting stattfindet, ohne dass sie die kompletten Details einsehen müssen. Dies ist besonders wichtig in einer hybriden Arbeitsumgebung, wo Transparenz über Raumnutzung die Zusammenarbeit erleichtert.

Im Gegensatz zur optionalen Buchungsnotiz (siehe CLVN-014) ist der Meetingtitel ein Pflichtfeld, da jede Raumbuchung einen identifizierbaren Namen benötigt. Der Titel sollte prägnant sein und den Zweck des Meetings klar kommunizieren (z.B. "Architektur-Review", "Kundenpräsentation XYZ", "Team-Retrospektive").

## Planning

### Implementierungsansatz

Die Implementierung erfolgt durch Erweiterung der bestehenden Buchungsinfrastruktur über Backend und Frontend hinweg.

**Domain Model:**
- Das `Booking` Aggregate wird um ein `String meetingTitle` Feld erweitert
- Validierung: Titel darf nicht null oder leer sein (nach trim)
- Keine Mindest- oder Maximallänge erforderlich

**API-Schnittstellen:**
- `POST /api/rooms/{roomId}/book` erhält zusätzlichen Parameter `meetingTitle` (Pflichtfeld)
- `GET /api/bookings` gibt `meetingTitle` für jede Buchung zurück
- Alle DTOs werden entsprechend erweitert (BookRoomRequest, BookingResponse, BookingListResponse)

**Frontend:**
- `BookingModal` erhält neues Input-Feld für Meetingtitel
- Client-seitige Validierung: Button disabled wenn Titel leer
- Inline-Fehler unterhalb des Input-Feldes bei Submit-Versuch ohne Titel
- Keine Änderungen an Raumübersicht (bleibt bei Available/Unavailable Status)

**Datenbank:**
- Neue Spalte `meeting_title` in der `booking` Tabelle (NOT NULL)
- Migration-Script für Schemaänderung

### Architekturentscheidungen

- **String statt Value Object**: Der Meetingtitel wird als einfacher String im Domain Model modelliert, nicht als separates Value Object. Dies ist pragmatischer und ausreichend für die aktuellen Anforderungen.
- **Nur Nicht-Leer-Validierung**: Trotz der ursprünglichen Story-Anforderung von "mindestens 100 Zeichen" wurde entschieden, nur zu prüfen, dass der Titel nicht leer ist. Keine Mindest- oder Maximallänge wird erzwungen.
- **Inline-Validierung**: Fehlermeldungen erscheinen direkt unter dem Input-Feld, keine Toast-Notifications.

## Akzeptanzkriterien

- [ ] Der Mitarbeiter kann im Buchungsformular ein Eingabefeld für den Meetingtitel sehen
- [ ] Das Titelfeld ist als Pflichtfeld gekennzeichnet (z.B. mit Sternchen oder "erforderlich"-Hinweis)
- [ ] Das Titelfeld unterstützt Freitext mit mindestens 100 Zeichen Länge
- [ ] Das System zeigt eine Fehlermeldung an, wenn der Mitarbeiter versucht, ohne Meetingtitel fortzufahren
- [ ] Der eingegebene Meetingtitel wird in der Buchungsbestätigung prominent angezeigt
- [ ] Der Meetingtitel wird in der Raumübersicht und im Kalender als Hauptbezeichnung der Buchung verwendet
- [ ] Das Titelfeld bietet eine klare visuelle Hierarchie als wichtigstes Eingabefeld im Formular
- [ ] Sonderzeichen und Umlaute werden korrekt verarbeitet und gespeichert

## Definition of Done

- [ ] Akzeptanzkriterien erfüllt
- [ ] Min. 1 Unit Test geschrieben
- [ ] Manuell getestet
- [ ] Dokumentation geupdated

## Subtasks

- [CLVN-025-SUBTASK-backend-meetingtitel](./CLVN-025-SUBTASK-backend-meetingtitel.md) - Backend: Meetingtitel vollständig implementieren (Datenbank-Migration, Domain Model, API, Tests)
- [CLVN-026-SUBTASK-frontend-meetingtitel](./CLVN-026-SUBTASK-frontend-meetingtitel.md) - Frontend: Meetingtitel vollständig implementieren (Types, UI-Komponente, Validierung, API-Integration)
