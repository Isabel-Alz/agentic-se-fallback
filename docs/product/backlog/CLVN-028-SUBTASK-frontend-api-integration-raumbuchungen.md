---
Ticket-ID: CLVN-028-SUBTASK-frontend-api-integration-raumbuchungen
Created-At: 2025-11-23
Story: CLVN-009-STORY-belegte-zeitfenster-erkennen
Status: To-Do
---

# Frontend API-Integration für Raumbuchungen

## Kontext

Die Frontend-Datenebene muss den neuen Backend-Endpoint für Raumbuchungen anbinden, um die Timeline-Komponente mit Echtzeitdaten zu versorgen. Dies umfasst die API-Client-Funktion, einen React Query Hook und die notwendigen TypeScript-Typen.

## Beschreibung

Erstelle die API-Integration für den neuen Raumbuchungen-Endpoint. Implementiere eine API-Client-Funktion `fetchRoomBookings(roomId, date)` in `/lib/bookings.ts` und einen React Query Hook `useRoomBookings(roomId, date)` in `/hooks/`. Der Hook soll eine Cache-Strategie mit 2 Minuten `staleTime` verwenden und bei erfolgreicher Buchung (nach `createBooking` Mutation) den Cache invalidieren. Definiere die notwendigen TypeScript-Typen für die Response-Daten in `/types/booking.ts`.
