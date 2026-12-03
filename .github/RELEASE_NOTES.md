## 🇬🇧 OpSec New for Minecraft v1.1.10-fork

**Download:** pick the jar for your Minecraft version below (for 26.3: `opsec-26.3+v1.1.10-fork.jar`) and put it into `.minecraft/mods` together with Fabric API. Remove older OpSec jars first.

**Fixes**
- **Crash on Minecraft 26.3 with Fabric API 0.168.0 or newer fixed.** Fabric API changed an internal key binding method; OpSec's keybind tracking expected the old one and the game crashed at startup (the crash report often blamed another mod, e.g. Flashback). Works with old and new Fabric API now.
- **Minecraft 1.20.3–1.20.4:** the protection for incoming chat components failed to apply (Minecraft switched to codecs in 1.20.3). It now uses the same codec-based protection as 1.20.5+.

**Tested:** all 12 builds (1.20.1 – 26.3) start and load every OpSec mixin; 26.3 with Fabric API 0.168.0 and 0.165.0; 1.20.4 on a local vanilla server (key resolution protection works). ExploitPreventer: tested with EP 1.2.1 in v1.1.9-fork; the newest EP version has not been re-tested yet.

**Requirements:** Fabric Loader 0.19.3+ (26.3), Fabric API for your version, Java 25 for 26.x.

Full list of changes: see "Fork changes" in the README.

---

## 🇩🇪 OpSec New for Minecraft v1.1.10-fork

**Download:** Lade unten die JAR für deine Minecraft-Version herunter (für 26.3: `opsec-26.3+v1.1.10-fork.jar`) und lege sie zusammen mit der Fabric API in `.minecraft/mods`. Ältere OpSec-Dateien vorher löschen.

**Behoben**
- **Absturz auf Minecraft 26.3 mit Fabric API 0.168.0 oder neuer behoben.** Die Fabric API hat eine interne Methode für Tastenbelegungen geändert; OpSecs Tastenbelegungs-Erfassung erwartete die alte, und das Spiel stürzte beim Start ab (der Crash-Report nannte oft eine andere Mod, z. B. Flashback). Funktioniert jetzt mit alter und neuer Fabric API.
- **Minecraft 1.20.3–1.20.4:** Der Schutz für eingehende Chat-Komponenten griff nicht (Minecraft hat in 1.20.3 auf Codecs umgestellt). Jetzt wird derselbe Codec-basierte Schutz wie ab 1.20.5 genutzt.

**Getestet:** Alle 12 Builds (1.20.1 – 26.3) starten und laden jedes OpSec-Mixin; 26.3 mit Fabric API 0.168.0 und 0.165.0; 1.20.4 auf einem lokalen Vanilla-Server (Schutz vor Key-Resolution funktioniert). ExploitPreventer: mit EP 1.2.1 in v1.1.9-fork getestet; die neueste EP-Version ist noch nicht erneut getestet.

**Voraussetzungen:** Fabric Loader 0.19.3+ (26.3), Fabric API für deine Version, Java 25 für 26.x.

Alle Änderungen: siehe „Änderungen im Fork“ in der README.
