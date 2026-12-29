package com.github.KantraCity.structure_block_unlimiter;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public final class StructureBlockUnlimiter {
    public static final String MOD_ID = "structure_block_unlimiter";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static PlatformBridge platform;

    private StructureBlockUnlimiter() {
    }

    public static void init(PlatformBridge platformBridge) {
        platform = platformBridge;
        ModConfig.load(platformBridge.getConfigDir());
    }

    public static PlatformBridge platform() {
        if (platform == null) {
            throw new IllegalStateException("StructureBlockUnlimiter has not been initialized yet");
        }
        return platform;
    }
}
