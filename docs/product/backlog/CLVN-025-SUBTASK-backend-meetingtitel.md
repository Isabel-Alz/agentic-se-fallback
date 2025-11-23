---
Ticket-ID: CLVN-025-SUBTASK-backend-meetingtitel
Created-At: 2025-11-23
Story: CLVN-015-STORY-meetingtitel-eingeben
Status: To-Do
---

# Backend: Meetingtitel vollständig implementieren

## Kontext

Die Raumbuchung benötigt ein Pflichtfeld für den Meetingtitel, damit andere Mitarbeiter den Zweck der Buchung erkennen können. Dieses Subtask implementiert die gesamte Backend-Infrastruktur für das Meetingtitel-Feature.

## Beschreibung

Implementiere die Backend-Unterstützung für das Meetingtitel-Feature über alle Schichten hinweg:

**Datenbank:**
- Erstelle Migration für neue Spalte `meeting_title` in der `booking` Tabelle
- Spalte als NOT NULL definieren (Pflichtfeld)

**Domain Model:**
- Erweitere `Booking` Aggregate um `String meetingTitle` Feld
- Implementiere Validierung: meetingTitle darf nicht null oder leer sein (nach trim)

**API Layer:**
- Erweitere `BookRoomRequest` DTO um `meetingTitle` Feld (required)
- Erweitere `BookingResponse` DTO um `meetingTitle` Feld
- Erweitere `BookingListResponse` DTO um `meetingTitle` Feld
- Passe `RoomController.book()` an, um meetingTitle zu verarbeiten
- Passe `BookingController` an, um meetingTitle in Listen zurückzugeben

**Application Layer:**
- Erweitere `BookRoomUseCase` um meetingTitle Parameter
- Implementiere Validierungslogik für nicht-leeren Titel

**Tests:**
- Unit Tests für Domain Model Validierung
- Integration Tests für API Endpoints (POST /api/rooms/{roomId}/book)
- Integration Tests für Booking-Liste (GET /api/bookings)
- Negative Tests für leeren/null Meetingtitel

## Akzeptanzkriterien

- [ ] Datenbank-Migration erstellt und ausführbar
- [ ] `meeting_title` Spalte existiert in `booking` Tabelle (NOT NULL)
- [ ] `Booking` Aggregate enthält `meetingTitle` Feld
- [ ] Validierung wirft Exception bei leerem/null Titel
- [ ] `BookRoomRequest` akzeptiert `meetingTitle` Parameter
- [ ] `BookingResponse` enthält `meetingTitle`
- [ ] `BookingListResponse` enthält `meetingTitle`
- [ ] POST /api/rooms/{roomId}/book funktioniert mit meetingTitle
- [ ] GET /api/bookings gibt meetingTitle zurück
- [ ] Alle Unit Tests grün
- [ ] Alle Integration Tests grün
- [ ] Negative Tests für leeren Titel vorhanden und grün
