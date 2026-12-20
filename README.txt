NXY CLIENT – AUTO-FARM-ADDON
============================

Enthalten:
- Originale nxy-client-1.0.0.jar unter libs/
- separates Fabric-Addon mit Auto-Farm-Menü
- Quellcode und Gradle-Builddateien

Bedienung:
- RIGHT SHIFT: NXY-Menü öffnen
- Im Menü: Auto Farm an/aus
- Im Menü: Block-ID hinzufügen (z.B. minecraft:stone)
- Die Blockliste wird in config/nxy-addons-blocks.txt gespeichert.

WICHTIG:
Dies ist ein separates Fabric-Addon. Lege nach dem Bauen die erzeugte
Addon-JAR zusammen mit der Original-NXY-JAR in den mods-Ordner.

Bauen:
1. Java 21 und Gradle installieren.
2. Im Projektordner `gradle build` ausführen.
3. Die JAR aus build/libs in den Minecraft-mods-Ordner legen.

Das Projekt wurde hier nicht mit Minecraft/Fabric kompiliert oder im Spiel
getestet. Deshalb ist die ZIP kein Nachweis einer bereits funktionierenden
fertigen Mod-JAR.
