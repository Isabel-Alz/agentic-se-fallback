---
Ticket-ID: CLVN-030-SUBTASK-backend-buchungsstornierung
Created-At: 2025-01-26
Story: CLVN-023-STORY-buchung-stornieren
Status: To-Do
---

# Backend: Buchungsstornierung implementieren

## Kontext

Diese Aufgabe implementiert die Backend-Funktionalität für die Stornierung von Raumbuchungen. Mitarbeiter sollen zukünftige Buchungen über eine REST API stornieren können, wodurch der Raum sofort wieder verfügbar wird. Die Stornierung erfolgt als Hard Delete aus der Datenbank.

## Beschreibung

Implementiere die vollständige Backend-Logik für die Buchungsstornierung:

### Domain-Schicht
- Erweitere das `Booking` Aggregate um die Methode `canBeCancelled()`, die prüft ob die Startzeit in der Zukunft liegt
- Erstelle die Exception `BookingCannotBeCancelledException` für den Fall, dass eine vergangene Buchung storniert werden soll

### Application-Schicht
- Erweitere das `BookingRepository` Interface um `findById(BookingId)` und `delete(Booking)` Methoden (falls noch nicht vorhanden)
- Implementiere den `CancelBookingUseCase`, der:
  - Die Buchung per ID lädt
  - `canBeCancelled()` aufruft und validiert
  - Die Buchung über das Repository löscht
  - Transaction Management sicherstellt

### Infrastructure-Schicht
- Implementiere die neuen Repository-Methoden im Spring Data JDBC Adapter
- Erstelle den `DELETE /api/bookings/{bookingId}` Endpoint im `BookingController`
- Erweitere den `BookingExceptionHandler` um:
  - `BookingCannotBeCancelledException` → HTTP 400 Bad Request
  - `BookingNotFoundException` → HTTP 404 Not Found (falls neu benötigt)
- Response: HTTP 204 No Content bei Erfolg

### Akzeptanzkriterien
- [ ] Domain-Validierung `Booking.canBeCancelled()` prüft ob startTime in Zukunft liegt
- [ ] `BookingCannotBeCancelledException` wird geworfen bei vergangenen Buchungen
- [ ] `CancelBookingUseCase` lädt, validiert und löscht Buchung transaktional
- [ ] Repository unterstützt `findById()` und `delete()`
- [ ] `DELETE /api/bookings/{bookingId}` Endpoint implementiert
- [ ] HTTP 204 bei erfolgreicher Stornierung
- [ ] HTTP 404 wenn Buchung nicht existiert
- [ ] HTTP 400 wenn Buchung in der Vergangenheit liegt
- [ ] Exception Handler für alle Fehlerfälle vorhanden
- [ ] Mindestens ein Unit Test für Use Case und Domain-Validierung
