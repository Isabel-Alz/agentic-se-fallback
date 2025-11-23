---
Ticket-ID: CLVN-027-SUBTASK-backend-raumbuchungen-endpoint
Created-At: 2025-11-23
Story: CLVN-009-STORY-belegte-zeitfenster-erkennen
Status: To-Do
---

# Backend API-Endpoint für Raumbuchungen eines Tages

## Kontext

Der neue Endpoint ermöglicht es, alle Raumbuchungen für einen bestimmten Tag abzurufen. Dies ist die Grundlage für die Timeline-Visualisierung im Frontend, die belegte und freie Zeitfenster anzeigt.

## Beschreibung

Implementiere einen neuen REST-Endpoint `GET /api/rooms/{roomId}/bookings?date={YYYY-MM-DD}`, der alle Buchungen eines Raums für einen bestimmten Tag zurückgibt. Der Endpoint soll einen neuen Use Case `ListRoomBookingsForDateUseCase` nutzen, der auf das bestehende `BookingRepository` zugreift und die Buchungen nach Datum filtert und nach Startzeit sortiert. Die Response enthält die Raum-ID, das Datum und eine Liste aller Buchungen mit Details (Buchungs-ID, Start-/Endzeit, Mitarbeiter-ID). Unit Tests für Use Case und Controller sind erforderlich.
