package com.github.KantraCity.structure_block_unlimiter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Dependency-free TOML configuration compatible with the original
 * config/structure_block_unlimiter-common.toml format on both Fabric and NeoForge.
 */
public final class ModConfig {
    public static final String FILE_NAME = StructureBlockUnlimiter.MOD_ID + "-common.toml";

    public static final int DEFAULT_MAX_STRUCTURE_SIZE = 512;
    public static final int MIN_MAX_STRUCTURE_SIZE = 1;

    public static final int DEFAULT_RENDER_DISTANCE = 256;
    public static final int MIN_RENDER_DISTANCE = 16;

    private static volatile int maxStructureSize = DEFAULT_MAX_STRUCTURE_SIZE;
    private static volatile int renderDistance = DEFAULT_RENDER_DISTANCE;

    private ModConfig() {
    }

    public static int getMaxStructureSize() {
        return maxStructureSize;
    }

    public static int getRenderDistance() {
        return renderDistance;
    }

    public static void load(Path configDir) {
        Path configFile = configDir.resolve(FILE_NAME);
        if (!Files.exists(configFile)) {
            maxStructureSize = DEFAULT_MAX_STRUCTURE_SIZE;
            renderDistance = DEFAULT_RENDER_DISTANCE;
            writeDefault(configFile);
            return;
        }

        int loadedMaxSize = DEFAULT_MAX_STRUCTURE_SIZE;
        int loadedRenderDistance = DEFAULT_RENDER_DISTANCE;
        boolean foundMaxSize = false;
        boolean foundRenderDistance = false;

        try {
            List<String> lines = Files.readAllLines(configFile, StandardCharsets.UTF_8);
            for (String rawLine : lines) {
                String line = stripComment(rawLine).trim();
                if (line.isEmpty() || line.startsWith("[")) {
                    continue;
                }
                int eq = line.indexOf('=');
                if (eq <= 0) {
                    continue;
                }
                String key = line.substring(0, eq).trim();
                String value = line.substring(eq + 1).trim();

                if ("max_structure_size".equals(key)) {
                    loadedMaxSize = parseClampedInt(value, DEFAULT_MAX_STRUCTURE_SIZE, MIN_MAX_STRUCTURE_SIZE, Integer.MAX_VALUE, key);
                    foundMaxSize = true;
                } else if ("render_distance".equals(key)) {
                    loadedRenderDistance = parseClampedInt(value, DEFAULT_RENDER_DISTANCE, MIN_RENDER_DISTANCE, Integer.MAX_VALUE, key);
                    foundRenderDistance = true;
                }
            }
        } catch (IOException e) {
            StructureBlockUnlimiter.LOGGER.error("Failed to read config {}, using defaults", configFile, e);
        }

        maxStructureSize = loadedMaxSize;
        renderDistance = loadedRenderDistance;

        if (!foundMaxSize || !foundRenderDistance) {
            writeConfig(configFile, maxStructureSize, renderDistance);
        }
    }

    private static String stripComment(String line) {
        boolean inDoubleQuotes = false;
        boolean inSingleQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"' && !inSingleQuotes) {
                inDoubleQuotes = !inDoubleQuotes;
            } else if (c == '\'' && !inDoubleQuotes) {
                inSingleQuotes = !inSingleQuotes;
            } else if (c == '#' && !inDoubleQuotes && !inSingleQuotes) {
                return line.substring(0, i);
            }
        }
        return line;
    }

    private static int parseClampedInt(String raw, int fallback, int min, int max, String key) {
        try {
            long parsed = Long.parseLong(raw.replace("_", ""));
            if (parsed < min) {
                StructureBlockUnlimiter.LOGGER.warn("Config '{}' value {} is below minimum {}, clamping.", key, parsed, min);
                return min;
            }
            if (parsed > max) {
                StructureBlockUnlimiter.LOGGER.warn("Config '{}' value {} exceeds maximum {}, clamping.", key, parsed, max);
                return max;
            }
            return (int) parsed;
        } catch (NumberFormatException e) {
            StructureBlockUnlimiter.LOGGER.warn("Invalid integer '{}' for config '{}', using default {}.", raw, key, fallback);
            return fallback;
        }
    }

    private static void writeDefault(Path configFile) {
        writeConfig(configFile, DEFAULT_MAX_STRUCTURE_SIZE, DEFAULT_RENDER_DISTANCE);
    }

    private static void writeConfig(Path configFile, int maxSize, int dist) {
        String content = String.join(System.lineSeparator(),
                "[\"Structure Block Settings\"]",
                "# The maximum size (per axis) that a Structure Block can save or load.",
                "# Vanilla default is 48.",
                "# Default: " + DEFAULT_MAX_STRUCTURE_SIZE,
                "# Range: >= " + MIN_MAX_STRUCTURE_SIZE,
                "max_structure_size = " + maxSize,
                "",
                "# The distance in blocks from which the structure's bounding box is visible.",
                "# Vanilla default is 96.",
                "# Default: " + DEFAULT_RENDER_DISTANCE,
                "# Range: >= " + MIN_RENDER_DISTANCE,
                "render_distance = " + dist,
                ""
        );
        try {
            Files.createDirectories(configFile.getParent());
            Files.writeString(configFile, content, StandardCharsets.UTF_8);
        } catch (IOException e) {
            StructureBlockUnlimiter.LOGGER.error("Failed to write config {}", configFile, e);
        }
    }
}
