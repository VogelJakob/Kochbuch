# APK-Signierung einrichten

GitHub Actions baut bei jedem Push eine signierte Release-APK. Dafür braucht der
Workflow einen Keystore, der als GitHub Secret hinterlegt ist. Das ist **einmalig**
nötig.

> **Wichtig:** Den Keystore und die Passwörter gut aufbewahren (z. B. im
> Passwort-Manager). Geht der Keystore verloren, lassen sich neue APKs nicht mehr
> über die installierte App installieren – man müsste sie deinstallieren und
> verliert dabei die Daten.

## 1. Keystore erzeugen (am PC)

`keytool` ist im JDK bzw. in Android Studio enthalten:

```bash
keytool -genkeypair -v -keystore kochbuch-release.jks -alias kochbuch -keyalg RSA -keysize 4096 -validity 10000
```

Du wirst nach einem Passwort und ein paar Angaben (Name usw.) gefragt.
Der Keystore **nicht** ins Repo committen (`*.jks` steht in der `.gitignore`).

## 2. Keystore als Base64 kodieren

Linux:

```bash
base64 -w 0 kochbuch-release.jks > keystore.b64
```

macOS:

```bash
base64 -i kochbuch-release.jks -o keystore.b64
```

Windows (PowerShell):

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("kochbuch-release.jks")) | Out-File keystore.b64
```

## 3. Secrets in GitHub anlegen

Im Repo unter **Settings → Secrets and variables → Actions → New repository secret**:

| Name                | Inhalt                                          |
|---------------------|-------------------------------------------------|
| `KEYSTORE_BASE64`   | Inhalt von `keystore.b64`                       |
| `KEYSTORE_PASSWORD` | Passwort des Keystores                          |
| `KEY_ALIAS`         | `kochbuch` (bzw. der gewählte Alias)            |
| `KEY_PASSWORD`      | Passwort des Schlüssels (meist wie oben)        |

Danach `keystore.b64` löschen.

## 4. APK herunterladen

Nach jedem Push: **Actions → „APK bauen“ → gewünschter Lauf → Artifacts**.
Das ZIP enthält `kochbuch-<Nummer>.apk`, die direkt auf dem Handy installiert
werden kann. Die Nummer ist gleichzeitig der `versionCode`, daher lässt sich
jede neuere APK über die alte installieren.
