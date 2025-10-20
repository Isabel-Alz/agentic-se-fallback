---
story-id: CLVN-016-STORY-raumbuchung-absenden
created-at: 2025-10-17
---

# Raumbuchung absenden

## Kontext
Diese Story ist der finale Schritt im Raumbuchungsprozess und ermöglicht INNOQ-Mitarbeitern, ihre Raumbuchung verbindlich zu speichern. Durch das Absenden wird die intelligente Verfügbarkeitslogik aktiviert, die Doppelbuchungen verhindert und optimale Ressourcennutzung gewährleistet.

## Lösungsansatz
Der Mitarbeiter füllt das Raumbuchungsformular aus und sendet es ab. Das System validiert die Eingaben, prüft die aktuelle Verfügbarkeit des Raums und speichert bei Erfolg die Raumbuchung. Die intelligente Verfügbarkeitslogik blockiert den Raum automatisch für den gewählten Zeitraum. Bei Ressourcenkonflikten oder technischen Fehlern erhält der Mitarbeiter klare, verständliche Rückmeldungen ohne Datenverlust.

## Umsetzungsschritte

1. **Validierung der Buchungsdaten**: Pflichtfelder (Raum, Zeitraum) müssen vollständig ausgefüllt sein, bevor der "Buchen"-Button aktiviert wird, um unvollständige Buchungsversuche zu verhindern.

2. **Verfügbarkeitsprüfung und Persistierung**: Bei Absendung wird die aktuelle Verfügbarkeit geprüft. Bei erfolgreicher Verfügbarkeit wird die Raumbuchung gespeichert und der Raum durch die intelligente Verfügbarkeitslogik für den Zeitraum blockiert.

3. **Rückmeldung an Mitarbeiter**: Nach erfolgreichem Absenden erfolgt Weiterleitung zur Buchungsbestätigung. Bei Ressourcenkonflikten (zwischenzeitliche Buchung) oder technischen Fehlern werden verständliche Fehlermeldungen angezeigt, während die eingegebenen Buchungsdaten erhalten bleiben.

## Offene Fragen
- Keine
