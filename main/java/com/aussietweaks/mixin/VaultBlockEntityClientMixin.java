package com.aussietweaks.mixin;

import com.aussietweaks.vault.CustomVaultStates;
import net.minecraft.world.level.block.VaultBlock;
import net.minecraft.world.level.block.entity.vault.VaultBlockEntity;
import net.minecraft.world.level.block.entity.vault.VaultState;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(VaultBlockEntity.Client.class)
public abstract class VaultBlockEntityClientMixin {

    @ModifyVariable(
            method = "tick",
            at = @At("HEAD"),
            argsOnly = true
    )
    private static BlockState treatOceanStatesAsVanillaOnClient(BlockState state) {
        if (state.hasProperty(VaultBlock.STATE)) {
            VaultState current = state.getValue(VaultBlock.STATE);
            if (current == CustomVaultStates.OCEAN_ACTIVE) {
                return state.setValue(VaultBlock.STATE, VaultState.ACTIVE);
            } else if (current == CustomVaultStates.OCEAN_INACTIVE) {
                return state.setValue(VaultBlock.STATE, VaultState.INACTIVE);
            }
        }
        return state;
    }
}