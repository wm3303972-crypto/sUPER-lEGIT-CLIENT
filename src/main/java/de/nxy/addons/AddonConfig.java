package de.nxy.addons;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.stream.Collectors;
import net.fabricmc.loader.api.FabricLoader;

final class AddonConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nxy-addons-blocks.txt");
    static Set<String> farmBlocks = Set.of(
        "minecraft:stone", "minecraft:cobblestone", "minecraft:deepslate",
        "minecraft:coal_ore", "minecraft:iron_ore"
    );

    static void load() {
        try {
            if (Files.notExists(FILE)) {
                Files.writeString(FILE, String.join("\n", farmBlocks));
            }
            farmBlocks = Files.readAllLines(FILE).stream()
                .map(String::trim)
                .filter(s -> !s.isBlank() && !s.startsWith("#"))
                .collect(Collectors.toUnmodifiableSet());
        } catch (IOException e) {
            System.err.println("[NXY Addons] Blockliste konnte nicht geladen werden: " + e.getMessage());
        }
    }

    private AddonConfig() {}
}
