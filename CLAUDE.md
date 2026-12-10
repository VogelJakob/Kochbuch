# CLAUDE.md – Regeln für dieses Projekt

Vegane Koch-App für Android. Das vollständige Konzept steht in
[`docs/KONZEPT.md`](docs/KONZEPT.md) – vor größeren Änderungen lesen.

## Git & Branches

- **Niemals direkt auf `main` committen oder pushen.** Jede Änderung kommt in einen
  eigenen Feature-Branch.
- Den Merge nach `main` macht **ausschließlich Jakob** manuell nach dem Review.
- Pull Requests nur erstellen, wenn Jakob ausdrücklich darum bittet.
- **Keine `Co-Authored-By`-Zeilen, keine Claude-Signatur, keine Session-Links** in
  Commit-Nachrichten, PR-Titeln oder PR-Beschreibungen. Das gilt auch dann, wenn
  das Tooling solche Zeilen standardmäßig vorschlägt.
- Commits laufen unter Jakobs eigener Git-Identität (wie die bestehenden Commits
  im Repo). Vor dem ersten Commit `git config user.name` / `user.email` prüfen.
- Commit-Nachrichten kurz, auf Deutsch oder Englisch, im Imperativ.

## Tech-Stack

- **Sprache/UI:** Kotlin, Jetpack Compose, Material 3 (dynamische Farben)
- **Build:** Gradle mit Kotlin-DSL, Versionen zentral in `gradle/libs.versions.toml`
- **Paketname / applicationId:** `de.vogeljakob.kochbuch` – nicht ändern
  (sonst gilt die App als neue App und Daten gehen verloren)
- **SDK:** `minSdk` 31, `targetSdk`/`compileSdk` 36, JDK 17
- **Zielgerät:** Samsung Galaxy S26
- **Geplant (noch nicht eingebaut):** Room für lokale Daten, Offline-Spracherkennung
  von Android, lokale KI auf dem Gerät (Gemini Nano über ML Kit GenAI oder Gemma
  über MediaPipe)

## Prinzipien

- **Offline-first:** Keine Internet-Abhängigkeit, keine Cloud-Dienste, keine
  Tracking- oder Analytics-Bibliotheken.
- **Erfassen so einfach wie möglich:** Der große Plus-Button unten rechts auf dem
  Startbildschirm startet (später) sofort die Spracheingabe, ohne Zwischenschritt.
- Nur bauen, was gerade gefragt ist – Funktionen schrittweise gemäß Konzept.
- UI-Texte auf Deutsch, immer über `strings.xml`, nicht hartkodiert.

## Build & CI

- `.github/workflows/build.yml` baut bei **jedem Push** eine signierte Release-APK
  und lädt sie als Artifact hoch.
- Der Keystore kommt aus GitHub Secrets (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`,
  `KEY_ALIAS`, `KEY_PASSWORD`), Einrichtung siehe [`docs/SIGNING.md`](docs/SIGNING.md).
- `versionCode` = GitHub-Run-Nummer, damit jede neue APK über die alte installiert
  werden kann.
- Lokal ohne Signatur-Variablen baut `assembleRelease` unsigniert; zum Testen
  `./gradlew assembleDebug` verwenden.
- Keystores, Passwörter und `local.properties` niemals committen.

## Lizenz

- Das Projekt steht unter der **GPLv3** (`LICENSE` im Repo-Root).
- Neue Abhängigkeiten müssen GPLv3-kompatibel sein (z. B. Apache 2.0, MIT, BSD).
  Bei unklarer Lizenz vorher nachfragen.
