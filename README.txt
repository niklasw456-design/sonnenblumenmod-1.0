Sunflower Plains Mod (Fabric, Minecraft 1.21.1)
================================================
In Plains und Sunflower Plains steht auf jedem Grasblock eine Sonnenblume.
Kein anderes Gras, keine anderen Blumen (werden ersetzt).

Bauen:
  1. JDK 21 installieren.
  2. Im Ordner einmal "gradle wrapper --gradle-version 8.8" ausfuehren
     (oder den Ordner src + build.gradle + gradle.properties + settings.gradle
     in ein frisches Fabric-Template von https://fabricmc.net/develop/template/ kopieren).
  3. ./gradlew build
  4. Die Datei build/libs/sunflowermod-1.0.0.jar in den mods-Ordner legen
     (zusammen mit Fabric Loader und Fabric API fuer 1.21.1).

Hinweis: Wirkt nur bei neu generierten Chunks, nicht in schon erkundeten Gebieten.
