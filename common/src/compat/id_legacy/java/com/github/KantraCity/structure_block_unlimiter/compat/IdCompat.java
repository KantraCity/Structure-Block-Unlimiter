package com.github.KantraCity.structure_block_unlimiter.compat;

import net.minecraft.resources.ResourceLocation;

public final class IdCompat {
    private IdCompat() {
    }

    public static ResourceLocation of(String namespace, String path) {
        return ResourceLocation.fromNamespaceAndPath(namespace, path);
    }
}
