---
story-id: CLVN-016-STORY-raumbuchung-absenden
created-at: 2025-10-17
---

# API-Spezifikation: Raumbuchung absenden

## Endpoint

### POST /api/rooms/{roomId}/bookings

Erstellt eine neue Buchung für einen bestimmten Raum.

#### Request

**Path Parameters:**
- `roomId` (String, required): Die eindeutige ID des zu buchenden Raums

**Request Body:**
```json
{
  "employeeId": "string",
  "startTime": "2025-10-17T10:00:00",
  "endTime": "2025-10-17T12:00:00"
}
```

**Felder:**
- `employeeId` (String, required): Die ID des Mitarbeiters, der die Buchung vornimmt
- `startTime` (ISO-8601 DateTime, required): Startzeitpunkt der Buchung
- `endTime` (ISO-8601 DateTime, required): Endzeitpunkt der Buchung

#### Responses

**201 Created** - Buchung erfolgreich erstellt
```json
{
  "bookingId": "550e8400-e29b-41d4-a716-446655440000",
  "roomId": "room-123",
  "employeeId": "emp-456",
  "startTime": "2025-10-17T10:00:00",
  "endTime": "2025-10-17T12:00:00",
  "status": "CONFIRMED"
}
```

**400 Bad Request** - Ungültige Eingabedaten
```json
{
  "error": "Bad Request",
  "message": "End time must be after start time",
  "timestamp": "2025-10-17T10:00:00Z"
}
```

Mögliche Validierungsfehler:
- Endzeit liegt vor Startzeit
- Startzeit oder Endzeit fehlt
- Mitarbeiter-ID fehlt
- Ungültiges Datumsformat

**404 Not Found** - Raum existiert nicht
```json
{
  "error": "Not Found",
  "message": "Room with ID 'room-123' not found",
  "timestamp": "2025-10-17T10:00:00Z"
}
```

**409 Conflict** - Raum ist für den gewählten Zeitraum nicht verfügbar (Doppelbuchung)
```json
{
  "error": "Conflict",
  "message": "Room 'room-123' is not available for the requested time period",
  "timestamp": "2025-10-17T10:00:00Z"
}
```

## Validierungsregeln

### Zeitraum
- `startTime` muss in der Zukunft liegen (optional, später implementierbar)
- `endTime` muss nach `startTime` liegen
- Beide Zeitstempel müssen im ISO-8601 Format vorliegen

### Verfügbarkeit
- Der Raum darf für den angegebenen Zeitraum keine überlappenden Buchungen haben
- Überschneidungen werden präzise geprüft: Start < OtherEnd && OtherStart < End

## Beispiele

### Erfolgreiche Buchung

**Request:**
```bash
POST /api/rooms/meeting-room-1/bookings
Content-Type: application/json

{
  "employeeId": "emp-torben",
  "startTime": "2025-10-18T09:00:00",
  "endTime": "2025-10-18T11:00:00"
}
```

**Response (201):**
```json
{
  "bookingId": "b1a2c3d4-e5f6-7890-abcd-ef1234567890",
  "roomId": "meeting-room-1",
  "employeeId": "emp-torben",
  "startTime": "2025-10-18T09:00:00",
  "endTime": "2025-10-18T11:00:00",
  "status": "CONFIRMED"
}
```

### Doppelbuchung (Konflikt)

**Request:**
```bash
POST /api/rooms/meeting-room-1/bookings
Content-Type: application/json

{
  "employeeId": "emp-max",
  "startTime": "2025-10-18T10:00:00",
  "endTime": "2025-10-18T12:00:00"
}
```

**Response (409):**
```json
{
  "error": "Conflict",
  "message": "Room 'meeting-room-1' is not available for the requested time period",
  "timestamp": "2025-10-18T08:30:00Z"
}
```

*Hinweis: Dieser Zeitraum überschneidet sich mit der vorherigen Buchung von 09:00-11:00 Uhr*

### Ungültige Zeitangabe

**Request:**
```bash
POST /api/rooms/meeting-room-1/bookings
Content-Type: application/json

{
  "employeeId": "emp-anna",
  "startTime": "2025-10-18T12:00:00",
  "endTime": "2025-10-18T11:00:00"
}
```

**Response (400):**
```json
{
  "error": "Bad Request",
  "message": "End time must be after start time",
  "timestamp": "2025-10-18T08:30:00Z"
}
```
