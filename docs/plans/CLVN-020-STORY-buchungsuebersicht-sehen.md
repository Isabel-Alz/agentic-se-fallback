---
story-id: CLVN-020-STORY-buchungsuebersicht-sehen
created-at: 2025-10-20
epic: CLVN-018-EPIC-buchungen-verwalten
---

# Buchungsübersicht sehen

## Kontext

Diese Story ordnet sich in das Epic "Buchungen verwalten" ein und ist die zentrale Grundfunktion für die Verwaltung von Raumbuchungen. Sie adressiert das Nutzerbedürfnis nach "Übersicht wer ins Büro kommt" und "Wahlfreiheit des Arbeitsplatzes" aus der Produktvision. Die Buchungsübersicht schafft Transparenz über gebuchte Ressourcen und bildet die Basis für weitere Verwaltungsaktionen (Details ansehen, ändern, stornieren).

## Lösungsansatz

Der Mitarbeiter navigiert zur Seite "Meine Buchungen" und sieht dort automatisch alle seine Raumbuchungen. Jede Buchung zeigt die wichtigsten Informationen: Raumname, Standort und Zeitfenster (Start-/Endzeit). Die Buchungen sind chronologisch sortiert mit der nächsten anstehenden Buchung an erster Stelle. Vergangene Buchungen werden visuell abgesetzt (z.B. ausgegraut), um den Fokus auf kommende Termine zu lenken. Das System ruft die Buchungsdaten vom Backend ab und zeigt bei leerer Liste oder Fehlern informative Meldungen an.

## Umsetzungsschritte

1. **Backend-Endpoint für eigene Buchungen**: Neuer GET-Endpoint `/api/bookings` liefert alle Raumbuchungen des angemeldeten Mitarbeiters inklusive Raum- und Standortinformationen, sortiert nach Startzeit. Die Mitarbeiter-Identifikation erfolgt über die Authentifizierung, wodurch sichergestellt wird, dass Mitarbeiter nur ihre eigenen Buchungen sehen können.

2. **Frontend-Buchungsübersicht implementieren**: Neue Seite "Meine Buchungen" mit responsiver Listendarstellung der Buchungen. Jeder Eintrag zeigt Raumname, Standort, Datum und Zeitfenster übersichtlich an. Die Darstellung funktioniert auf Desktop und mobilen Geräten.

3. **Sortierung und Statusvisualisierung**: Chronologische Sortierung nach Startzeit (nächste Buchung zuerst) und visuelle Unterscheidung vergangener Buchungen (z.B. durch gedimmte Darstellung oder separaten Bereich). Implementierung von Leerzustand ("Keine Buchungen vorhanden") und Fehlerbehandlung bei Netzwerkproblemen.

## Betroffene Domänenkonzepte

- **Raumbuchung**: Kernentität dieser Story
- **Raum**: Wird als Teil der Buchungsinformation angezeigt
- **Standort**: Wichtige Kontextinformation für Multi-Standort-Szenario
- **Mitarbeiter**: Identifiziert den Eigentümer der Buchungen

## Geschäftswert

Mitarbeiter erhalten schnelle Übersicht über ihre gebuchten Räume, was Planungssicherheit schafft und Doppelbuchungen oder vergessene Termine verhindert. Dies reduziert Ressourcenkonflikte und verbessert die Raumauslastung, da Mitarbeiter besser über ihre Buchungen informiert sind.

## Offene Fragen

Keine - alle Anforderungen sind aus den Akzeptanzkriterien klar ableitbar.
