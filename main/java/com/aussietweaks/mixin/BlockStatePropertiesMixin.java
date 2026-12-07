package com.aussietweaks.mixin;

import net.minecraft.world.level.block.entity.vault.VaultState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockStateProperties.class)
public abstract class BlockStatePropertiesMixin {

    @Inject(method = "<clinit>", at = @At("HEAD"))
    private static void forceVaultStateInit(CallbackInfo ci) {
        VaultState.values();
    }
}