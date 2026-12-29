package com.github.KantraCity.structure_block_unlimiter.neoforge;

import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class NeoForgeRegistrarCompat {
    private NeoForgeRegistrarCompat() {
    }

    public static PayloadRegistrar registrar(RegisterPayloadHandlersEvent event) {
        return event.registrar(StructureBlockUnlimiter.MOD_ID).versioned("1");
    }
}
