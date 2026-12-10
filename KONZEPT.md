# Vegane Koch-App – Konzept

Persönliche Android-App zum schnellen Erfassen, Planen und Kochen veganer Gerichte. Gebaut mit Claude Code.

## Leitprinzip

Erfassen muss so einfach wie möglich sein, denn der Aufwand beim Erfassen ist das größte Hindernis. Beim Öffnen der App gibt es unten rechts einen großen Plus-Button (Floating Action Button). Antippen startet sofort die Spracheingabe, ohne Zwischenschritt.

## Zielplattform und Technik

- Native Android-App, Zielgerät: Samsung Galaxy S26
- Vorschlag: Kotlin mit Jetpack Compose
- Lokale KI auf dem Gerät, z. B. Gemini Nano (ML Kit GenAI) oder ein kleines Gemma-Modell über MediaPipe. Vor dem Start prüfen, ob das S26 unterstützt wird.
- Spracherkennung offline über Android
- Lokale Datenspeicherung, z. B. mit Room

## Funktionen der ersten Version

### Rezept per Sprache erfassen

- Plus-Button antippen und das Gericht frei einsprechen
- Die KI erstellt daraus Name, Zutatenliste und Zubereitungsschritte
- Das Rezept wird sofort gespeichert und kann später bearbeitet werden

### Manueller Editor

- In der Rezeptansicht oben rechts ein Bearbeiten-Button
- Öffnet einen einfachen Editor, in dem Name, Zutaten, Mengen, Schritte und Portionen per Tastatur geändert werden können
- Gedacht für schnelle Korrekturen, wenn die KI-Zusammenfassung nicht ganz gepasst hat
- Speichern übernimmt die Änderungen direkt ins Rezept

### Kochbuch

- Gespeicherte Rezepte werden in Kochbuchform dargestellt (Details zum Design folgen später)
- Ein Foto vom fertigen Essen kann nachträglich hinzugefügt werden

### Portionen und Nährwerte

- Die Portionenzahl wird nach dem Kochen grob nachgetragen
- Protein wird nur aus den Hauptproteinquellen geschätzt (Tofu, Tempeh, Seitan, Linsen, Kichererbsen, Bohnen usw.)
- Dafür gibt es eine kleine lokale Tabelle mit ungefähren Werten pro 100 g
- Unwichtige Zutaten wie passierte Tomaten werden ignoriert
- Es werden nur die wichtigsten Werte angezeigt, z. B. Protein pro Portion

### Kochmodus

- Freihändige Schritt-für-Schritt-Anleitung per Sprache (z. B. „weiter“, „nochmal“)
- Timer werden bei Bedarf automatisch gestellt

### Wochenplaner

- Gerichte für die Woche einplanen
- Daraus wird ein gemeinsamer Einkaufszettel erstellt

### Einkaufszettel

- Alle Zutaten der geplanten Gerichte
- Vor dem Einkauf abwählen, was schon zu Hause ist

### Rezeptvorschläge

- Vorschläge kommen aus der eigenen Rezeptdatenbank, ohne Internetsuche, damit es sparsam ist und offline funktioniert

### Verbesserungsvorschläge

- Nach dem Erfassen bzw. Kochen schlägt die KI Verbesserungen für das Rezept vor (z. B. Gewürze, Garzeit, Proteinquelle)
- Die Vorschläge werden beim Rezept gespeichert und beim nächsten Kochen im Kochmodus angezeigt
- Nach dem Ausprobieren: bestätigen (wird ins Rezept übernommen) oder verwerfen
- Verworfene Vorschläge merkt sich die App, damit sie nicht erneut vorgeschlagen werden

## Bewusst nicht enthalten

- Vorratsschrank-Verwaltung
- Kühlschrank-Foto-Erkennung

## Ideen für später

- Homescreen-Widget für die Spracheingabe, ohne die App zu öffnen
- Angebote und Coupons von Rewe, dm und Rossmann synchronisieren (vermutlich keine offiziellen APIs, nur inoffizielle Schnittstellen möglich)

## Entwicklungs-Workflow

Ziel: auch unterwegs nur mit dem Handy entwickeln, reviewen und testen können.

- Code liegt in einem GitHub-Repo
- Entwicklung mit Claude Code (PC oder Handy-App), Änderungen als Pull Request reviewen und mergen
- GitHub Actions baut bei jedem Push automatisch eine APK, die direkt auf dem Handy installiert werden kann
- In der App ein einfaches Crash-Log, das sich kopieren und an Claude weitergeben lässt
- Grundgerüst und erste Tests am PC mit Android Studio, danach Weiterentwicklung auch mobil
- Ab 2027 kostenloses Konto für „Limited distribution“ anlegen, damit die direkte APK-Installation auf dem Handy weiter funktioniert

### Regeln für Claude Code

- Niemals direkt auf `main` committen oder pushen; jede Änderung kommt in einen eigenen Feature-Branch
- Merge nach `main` macht ausschließlich Jakob manuell nach dem Review
- Keine Co-Authored-By-Zeilen und keine Claude-Signatur in Commits oder Pull Requests
- `main` per Branch Protection auf GitHub absichern

## Lizenz

- Öffentliches Repo unter GPLv3: Weiterentwicklungen müssen ebenfalls Open Source bleiben
- `LICENSE`-Datei mit dem GPLv3-Text im Repo-Root
