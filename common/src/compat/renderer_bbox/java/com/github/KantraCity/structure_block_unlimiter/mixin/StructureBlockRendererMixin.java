package com.github.KantraCity.structure_block_unlimiter.mixin;

import com.github.KantraCity.structure_block_unlimiter.ModConfig;
import net.minecraft.client.renderer.blockentity.BlockEntityWithBoundingBoxRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityWithBoundingBoxRenderer.class)
public class StructureBlockRendererMixin {
    @Inject(
            method = "getViewDistance()I",
            at = @At("HEAD"),
            cancellable = true
    )
    private void onViewDistance(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(ModConfig.getRenderDistance());
    }
}
