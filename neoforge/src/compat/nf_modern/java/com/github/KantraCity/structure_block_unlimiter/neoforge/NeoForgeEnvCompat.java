package com.github.KantraCity.structure_block_unlimiter.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;

public final class NeoForgeEnvCompat {
    private NeoForgeEnvCompat() {
    }

    public static boolean isClient() {
        return FMLEnvironment.getDist() == Dist.CLIENT;
    }
}
