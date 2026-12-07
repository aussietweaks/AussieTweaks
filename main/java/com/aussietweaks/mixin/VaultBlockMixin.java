package com.aussietweaks.mixin;

import com.aussietweaks.vault.CustomVaultStates;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.level.block.VaultBlock;
import net.minecraft.world.level.block.entity.vault.VaultState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(VaultBlock.class)
public abstract class VaultBlockMixin {

    @ModifyExpressionValue(
            method = "useItemOn",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;getValue(Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Comparable;"
            )
    )
    private Comparable<?> treatOceanActiveAsActive(Comparable<?> original) {
        if ((Object) original == CustomVaultStates.OCEAN_ACTIVE) {
            return VaultState.ACTIVE;
        }
        return original;
    }}