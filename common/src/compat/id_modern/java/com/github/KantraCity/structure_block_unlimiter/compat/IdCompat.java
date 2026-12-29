package com.github.KantraCity.structure_block_unlimiter.compat;

import net.minecraft.resources.Identifier;

public final class IdCompat {
    private IdCompat() {
    }

    public static Identifier of(String namespace, String path) {
        return Identifier.fromNamespaceAndPath(namespace, path);
    }
}
