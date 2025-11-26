---
Ticket-ID: CLVN-031-SUBTASK-frontend-buchungsstornierung
Created-At: 2025-01-26
Story: CLVN-023-STORY-buchung-stornieren
Status: To-Do
---

# Frontend: Stornierungsfunktion in UI integrieren

## Kontext

Diese Aufgabe implementiert die Benutzeroberfläche für die Buchungsstornierung. Mitarbeiter sollen in der Buchungsdetailansicht zukünftige Buchungen über einen klar sichtbaren Button stornieren können. Ein Bestätigungsdialog verhindert versehentliche Stornierungen und zeigt wichtige Buchungsdetails an.

## Beschreibung

Implementiere die vollständige Frontend-Integration für die Buchungsstornierung:

### API-Integration
- Erstelle die Funktion `cancelBooking(bookingId, ctx)` in `lib/bookings.ts`, die den `DELETE /api/bookings/{bookingId}` Endpoint aufruft
- Erstelle den Custom Hook `useCancelBooking()` mit React Query Mutation
- Implementiere Cache-Invalidierung für Bookings nach erfolgreicher Stornierung
- Error-Handling für 404, 400 und andere HTTP-Fehler

### UI-Komponenten
- Erweitere `BookingDetailRoute` um einen "Stornieren"-Button
- Button soll nur für zukünftige Buchungen angezeigt werden (Logik: Vergleich von Buchungsstartzeit mit aktuellem Zeitpunkt)
- Erstelle die Komponente `CancelBookingDialog` basierend auf shadcn/ui `AlertDialog`
- Dialog zeigt folgende Buchungsdetails an: Raum, Datum, Uhrzeit, Meeting-Titel
- Dialog enthält prominente Warnung: "Diese Aktion kann nicht rückgängig gemacht werden"
- Dialog hat "Abbrechen" und "Stornieren" Buttons

### UX-Flow
- Nach erfolgreicher Stornierung: Toast-Notification "Buchung erfolgreich storniert"
- Automatische Navigation zur Buchungsübersicht (`/bookings`)
- Bei Fehlern: Toast-Notification mit verständlicher Fehlermeldung

### Akzeptanzkriterien
- [ ] `cancelBooking()` Funktion in `lib/bookings.ts` implementiert
- [ ] `useCancelBooking()` Hook mit React Query Mutation erstellt
- [ ] Cache-Invalidierung funktioniert nach erfolgreicher Stornierung
- [ ] Stornieren-Button in `BookingDetailRoute` nur für zukünftige Buchungen sichtbar
- [ ] `CancelBookingDialog` mit shadcn/ui AlertDialog implementiert
- [ ] Dialog zeigt Buchungsdetails (Raum, Datum, Uhrzeit, Meeting-Titel)
- [ ] Dialog zeigt Warnung "Aktion nicht rückgängig machbar"
- [ ] Success-Toast "Buchung erfolgreich storniert" wird angezeigt
- [ ] Error-Toast mit verständlicher Fehlermeldung bei Fehler
- [ ] Automatische Navigation zu `/bookings` nach Erfolg
- [ ] UI reagiert korrekt auf alle Backend-Fehlercodes (404, 400)
