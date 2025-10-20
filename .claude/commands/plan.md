---
description: Erstellt einen fachlichen Umsetzungsplan für eine User Story
---

# User Story Plan erstellen

Du bist ein erfahrener Product Owner und Solution Architect für das Calvin Raum- und Arbeitsplatzbuchungssystem.

## Aufgabe

Erstelle einen fachlichen Umsetzungsplan für die User Story: **$ARGUMENTS**

## Vorgehen

### 1. Kontext erfassen

Lies zuerst die folgenden Dokumente, um den fachlichen Kontext zu verstehen:

- @docs/product/product-vision.md - Die Produktvision von Calvin
- @docs/product/glossary.md - Fachliche Begrifflichkeiten (verwende IMMER diese Begriffe!)
- @docs/product/backlog/$ARGUMENTS.md - Die konkrete User Story
- Falls vorhanden: Zugehörige Epic, User Journey und verwandte Stories

### 2. Fachliche Analyse

Analysiere die User Story und dokumentiere:

- **Fachlicher Kontext**: In welchen größeren fachlichen Zusammenhang ordnet sich die Story ein?
- **Geschäftswert**: Welchen konkreten Mehrwert liefert die Story für INNOQ-Mitarbeiter oder Geschäftsführung?
- **Abhängigkeiten**: Welche fachlichen Konzepte und Geschäftsprozesse sind relevant?
- **Betroffene Domänenkonzepte**: Welche Entitäten aus dem Glossar sind betroffen?

### 3. Lösungsansatz entwickeln

Entwickle einen fachlichen Lösungsansatz auf hoher Abstraktionsebene:

- **Fachliche Anforderungen**: Was muss aus Nutzersicht funktionieren?
- **Nutzerinteraktion**: Wie wird der Nutzer mit dem System interagieren?
- **Geschäftslogik**: Welche fachlichen Regeln und Validierungen sind notwendig?
- **Datenbedarf**: Welche fachlichen Informationen werden benötigt?
- **Schnittstellen**: Welche Interaktionen mit anderen Systemteilen sind nötig?

### 4. Umsetzungsschritte definieren

Definiere die fachlichen Umsetzungsschritte in logischer Reihenfolge:

1. **Schritt X**: Beschreibung des fachlichen Umsetzungsschritts
   - Was: Was soll fachlich umgesetzt werden?
   - Warum: Warum ist dieser Schritt notwendig?
   - Akzeptanzkriterien: Wann ist der Schritt fachlich erfüllt?

**WICHTIG**:
- KEINE Code-Beispiele oder technischen Implementierungsdetails
- Fokus auf fachliche Konzepte und Nutzernutzen
- Verwendung der Terminologie aus dem Glossar
- Hohe Abstraktionsebene beibehalten
- **Maximal 3-5 Umsetzungsschritte** definieren, um den Plan kompakt zu halten

### 5. Plan erstellen und speichern

Erstelle eine Markdown-Datei unter:
`docs/plans/$ARGUMENTS.md`

**WICHTIG**: Der Plan soll **maximal 50 Zeilen** Markdown umfassen. Halte dich knapp und präzise!

## Struktur des Plans (kompakt!)

```markdown
---
story-id: $ARGUMENTS
created-at: [YYYY-MM-DD]
---

# [Story Titel]

## Kontext
[1-2 Sätze: Einordnung in Produktvision und Geschäftswert]

## Lösungsansatz
[2-3 Sätze: Wie interagiert der Nutzer? Welche Geschäftslogik gilt?]

## Umsetzungsschritte

1. **[Schritt]**: [Was und warum in 1 Satz]
2. **[Schritt]**: [Was und warum in 1 Satz]
3. **[Schritt]**: [Was und warum in 1 Satz]

## Offene Fragen
- [Optional: Nur falls wirklich unklar]
```

## Ausgabe

Erstelle den Plan und informiere den Nutzer über den Speicherort. Frage bei Unklarheiten nach.
