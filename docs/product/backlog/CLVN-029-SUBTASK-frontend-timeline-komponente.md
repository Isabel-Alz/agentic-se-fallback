---
Ticket-ID: CLVN-029-SUBTASK-frontend-timeline-komponente
Created-At: 2025-11-23
Story: CLVN-009-STORY-belegte-zeitfenster-erkennen
Status: To-Do
---

# Frontend Timeline-Komponente und Integration ins BookingModal

## Kontext

Die Timeline-Komponente visualisiert belegte und freie Zeitfenster eines Raums, sodass Mitarbeiter auf einen Blick erkennen können, wann der Raum verfügbar ist. Die horizontale Darstellung mit Hover-Details ermöglicht eine intuitive Übersicht.

## Beschreibung

Erstelle eine neue Komponente `RoomTimelineView` in `/components/booking/` mit einer horizontalen Timeline für Bürozeiten (08:00 - 20:00). Die Stunden werden horizontal dargestellt, belegte Zeitfenster als farbige Kästchen über der Zeitachse. Der Meetingtitel wird direkt im Block angezeigt und bei Platzmangel abgeschnitten. Ein Hover-Tooltip zeigt vollständige Details (vollständiger Titel, Start-/Endzeit, Mitarbeiter-Info). Integriere die Komponente ins `BookingModal` nach Raumauswahl. Die Timeline lädt Daten via `useRoomBookings` Hook und aktualisiert sich automatisch bei Datum- oder Raum-Wechsel. Implementiere Suspense/Loading-State und Fehlerbehandlung.
