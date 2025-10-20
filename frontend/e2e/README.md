# E2E Tests für Calvin Raumbuchung (CLVN-016)

Diese Playwright E2E-Tests validieren die Raumbuchungsfunktionalität im Calvin Frontend.

## Voraussetzungen

### 1. Backend starten
```bash
cd backend
./mvnw spring-boot:run
```

Das Backend muss auf `http://localhost:8080` laufen.

### 2. System-Abhängigkeiten installieren (nur beim ersten Mal)

In einer Umgebung mit sudo-Rechten:
```bash
sudo npx playwright install-deps
```

Oder manuell die benötigten Pakete installieren:
```bash
sudo apt-get install libnspr4 libnss3 libdbus-1-3 libatk1.0-0 libatspi2.0-0 \
  libxcomposite1 libxdamage1 libxfixes3 libxrandr2 libgbm1 libxkbcommon0 \
  libasound2
```

**Hinweis**: In Container-Umgebungen ohne sudo-Rechte können die Tests nicht ausgeführt werden.
In diesem Fall kann die Implementierung manuell über den Browser getestet werden.

## Tests ausführen

### Alle Tests ausführen (Headless)
```bash
npm run test:e2e
```

### Tests mit UI (interaktiv)
```bash
npm run test:e2e:ui
```

### Tests mit sichtbarem Browser
```bash
npm run test:e2e:headed
```

## Test-Szenarien

Die E2E-Tests decken folgende Szenarien ab:

### ✅ Modal-Funktionalität
- **Modal öffnen**: Clicking auf Location Card öffnet Buchungsmodal
- **Räume anzeigen**: Räume werden im Modal korrekt dargestellt
- **Modal schließen**: Abbrechen-Button schließt Modal und setzt State zurück

### ✅ Buchungsprozess
- **Raum auswählen**: Buchen-Button wird aktiviert nach Raumauswahl
- **Loading State**: "Wird gebucht..." wird während der Anfrage angezeigt
- **Erfolgreiche Buchung**:
  - Grüne Erfolgsmeldung mit Buchungs-ID
  - Modal schließt automatisch nach 2 Sekunden

### ✅ Fehlerbehandlung
- **409 Conflict**: Doppelbuchung → Rote Fehlermeldung inline angezeigt
- **404 Not Found**: Raum nicht gefunden → Entsprechende Fehlermeldung
- **Fehler zurücksetzen**: Datumsänderung löscht Fehlermeldung

### 🔧 API-Mocking
Die Tests verwenden Playwright's `page.route()` um API-Responses zu mocken:
- Erfolgreiche Buchungen (HTTP 200)
- Konflikt-Fehler (HTTP 409)
- Not-Found-Fehler (HTTP 404)

## Teststruktur

```
frontend/
├── e2e/
│   ├── booking.spec.ts      # Haupttestdatei für Raumbuchung
│   └── README.md            # Diese Datei
├── playwright.config.ts     # Playwright-Konfiguration
└── package.json            # Test-Scripts
```

## Manuelle Validierung

Falls die E2E-Tests nicht ausführbar sind, kann die Implementierung manuell validiert werden:

1. **Backend starten**: `cd backend && ./mvnw spring-boot:run`
2. **Frontend starten**: `cd frontend && npm run dev`
3. **Browser öffnen**: http://localhost:5173
4. **Manuelle Test-Schritte**:
   - Auf eine Location klicken (z.B. "Monheim")
   - Datum auswählen (optional)
   - Einen verfügbaren Raum auswählen
   - Auf "Buchen" klicken
   - **Erwartetes Verhalten**:
     - Button zeigt "Wird gebucht..." während der Anfrage
     - Bei Erfolg: Grüne Meldung mit Buchungs-ID, Modal schließt nach 2s
     - Bei Fehler: Rote Inline-Fehlermeldung

## Test-Report

Nach dem Ausführen der Tests wird ein HTML-Report generiert:
```bash
npx playwright show-report
```

## Wichtige Hinweise

- Tests verwenden Chromium (headless)
- Frontend-Dev-Server wird automatisch von Playwright gestartet
- Tests laufen parallel (5 Worker)
- Screenshots werden bei Fehlern automatisch erstellt
- Traces werden bei Retry gespeichert
