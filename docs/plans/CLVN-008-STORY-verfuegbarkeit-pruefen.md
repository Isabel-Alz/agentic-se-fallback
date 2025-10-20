---
story-id: CLVN-008-STORY-verfuegbarkeit-pruefen
created-at: 2025-10-20
---

# Verfügbarkeit prüfen

## Kontext
Diese Story ist Teil des Epic "Auswahl treffen" und ermöglicht INNOQ-Mitarbeitern, vor der Raumbuchung die Verfügbarkeit zu prüfen. Dies verhindert Doppelbuchungen und Ressourcenkonflikte, was zu höherer Mitarbeiterzufriedenheit und effizienterer Raumnutzung führt.

## Lösungsansatz
Der Mitarbeiter wählt Standort, Datum und Zeitraum aus. Das System zeigt für jeden Raum die Verfügbarkeit visuell klar an (verfügbar, teilweise belegt, belegt). Die intelligente Verfügbarkeitslogik prüft automatisch Überlappungen mit existierenden Buchungen. Nur verfügbare Räume können für eine Buchung ausgewählt werden.

## Umsetzungsschritte

1. **Verfügbarkeitsabfrage bereitstellen**: Das System muss die Verfügbarkeit eines Raums für einen gewählten Zeitraum abfragen können, damit Mitarbeiter vor der Buchung wissen, ob der Raum frei ist.

2. **Verfügbarkeitsstatus visualisieren**: Die Verfügbarkeit wird visuell eindeutig dargestellt (Farben, Icons, Beschriftung), damit Mitarbeiter auf einen Blick erkennen können, welche Räume verfügbar sind.

3. **Buchbarkeit einschränken**: Nur verfügbare Räume können ausgewählt und gebucht werden, damit Doppelbuchungen automatisch verhindert werden.

## Offene Fragen
Keine. Die Verfügbarkeitslogik ist bereits in der Domain implementiert (Überlappungsprüfung von Buchungszeiträumen).
