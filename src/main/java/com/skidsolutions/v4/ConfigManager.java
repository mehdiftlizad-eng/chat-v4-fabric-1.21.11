package com.skidsolutions.v4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import net.fabricmc.loader.api.FabricLoader;

public final class ConfigManager {
    private static final Path CONFIG = FabricLoader.getInstance().getConfigDir().resolve("chat-v4-modules.txt");

    public static void load() {
        if (!Files.exists(CONFIG)) {
            save();
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(CONFIG, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] split = line.split("=", 2);
                if (split.length == 2) {
                    ModuleRegistry.Module module = ModuleRegistry.get(split[0]);
                    if (module != null) module.enabled = Boolean.parseBoolean(split[1]);
                }
            }
        } catch (IOException ignored) {
        }
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(CONFIG, StandardCharsets.UTF_8)) {
                for (ModuleRegistry.Category category : ModuleRegistry.Category.values()) {
                    for (ModuleRegistry.Module module : ModuleRegistry.getModules(category)) {
                        writer.write(module.name + "=" + module.enabled);
                        writer.newLine();
                    }
                }
            }
        } catch (IOException ignored) {
        }
    }
}
