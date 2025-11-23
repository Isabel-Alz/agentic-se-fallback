---
Ticket-ID: CLVN-026-SUBTASK-frontend-meetingtitel
Created-At: 2025-11-23
Story: CLVN-015-STORY-meetingtitel-eingeben
Status: To-Do
---

# Frontend: Meetingtitel vollständig implementieren

## Kontext

Die Raumbuchung benötigt ein Pflichtfeld für den Meetingtitel im Buchungsformular. Dieses Subtask implementiert die gesamte Frontend-Unterstützung für das Meetingtitel-Feature in der BookingModal-Komponente.

## Beschreibung

Implementiere die Frontend-Unterstützung für das Meetingtitel-Feature über alle Schichten hinweg:

**TypeScript Types:**
- Erweitere `BookingRequest` Interface um `meetingTitle: string`
- Erweitere `EmployeeBooking` Interface um `meetingTitle: string`
- Erweitere `CreateBookingInput` Interface um `meetingTitle: string`

**UI-Komponente:**
- Füge Input-Feld für Meetingtitel in `BookingModal` hinzu
- Implementiere State Management für `meetingTitle`
- Positioniere Input-Feld prominent (wichtigstes Formular-Feld)
- Kennzeichne als Pflichtfeld (z.B. mit Sternchen oder "erforderlich"-Hinweis)
- Label: "Meetingtitel" oder "Titel des Meetings"

**Client-seitige Validierung:**
- Button "Buchen" disabled wenn `meetingTitle.trim() === ""`
- Inline-Fehlermeldung unter Input-Feld bei leerem Submit-Versuch
- Fehlermeldung: z.B. "Bitte geben Sie einen Meetingtitel ein"
- Kein Toast, nur Inline-Fehler

**API-Integration:**
- Erweitere `createBooking()` Funktion in `lib/bookings.ts` um `meetingTitle` Parameter
- Übergebe `meetingTitle` im Request Body an POST /api/rooms/{roomId}/book
- Stelle sicher, dass Response `meetingTitle` korrekt verarbeitet wird

**Tests:**
- Teste `useCreateBooking` Hook mit meetingTitle
- Manuelle E2E-Tests dokumentieren:
  - Leeren Titel absenden → Fehlermeldung
  - Validen Titel absenden → Erfolgreiche Buchung
  - Titel in Buchungsbestätigung sichtbar

## Akzeptanzkriterien

- [ ] `BookingRequest` Type enthält `meetingTitle`
- [ ] `EmployeeBooking` Type enthält `meetingTitle`
- [ ] Input-Feld in BookingModal vorhanden und sichtbar
- [ ] Input-Feld als Pflichtfeld gekennzeichnet
- [ ] State für `meetingTitle` implementiert
- [ ] Button disabled wenn Titel leer
- [ ] Inline-Fehlermeldung bei leerem Submit-Versuch
- [ ] `createBooking()` sendet `meetingTitle` an Backend
- [ ] Erfolgreiche Buchung mit Titel funktioniert
- [ ] Buchungsbestätigung zeigt Titel an
- [ ] Manuelle Tests dokumentiert
