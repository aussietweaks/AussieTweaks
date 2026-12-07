package com.aussietweaks.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import com.aussietweaks.vault.CustomVaultStates;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.block.VaultBlock;
import net.minecraft.world.level.block.entity.vault.VaultBlockEntity;
import net.minecraft.world.level.block.entity.vault.VaultConfig;
import net.minecraft.world.level.block.entity.vault.VaultState;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(VaultBlockEntity.Server.class)
public abstract class VaultBlockEntityServerMixin {

    @ModifyVariable(
            method = "tick",
            at = @At("HEAD"),
            argsOnly = true
    )
    private static VaultConfig overrideConfigOnTick(
            VaultConfig original,
            @Local(argsOnly = true) ServerLevel serverLevel,
            @Local(argsOnly = true) BlockPos pos,
            @Local(argsOnly = true) BlockState state
    ) {


        if (state.hasProperty(VaultBlock.STATE)) {
            VaultState current = state.getValue(VaultBlock.STATE);
            if (current == CustomVaultStates.OCEAN_ACTIVE || current == CustomVaultStates.OCEAN_INACTIVE) {
                if (!CustomVaultStates.isCustomVault(original)) {
                    VaultConfig customConfig = CustomVaultStates.createCustomConfig();
                    if (serverLevel.getBlockEntity(pos) instanceof VaultBlockEntity vaultBe) {
                        vaultBe.setConfig(customConfig);
                    }
                    return customConfig;
                }
            }
        }
        return original;
    }

    @ModifyArg(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/entity/vault/VaultBlockEntity$Server;shouldCycleDisplayItem(JLnet/minecraft/world/level/block/entity/vault/VaultState;)Z"
            ),
            index = 1
    )
    private static VaultState treatOceanActiveAsActiveInShouldCycle(VaultState state) {
        if (state == CustomVaultStates.OCEAN_ACTIVE) {
            return VaultState.ACTIVE;
        }
        return state;
    }

    @ModifyArg(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/entity/vault/VaultBlockEntity$Server;cycleDisplayItemFromLootTable(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/block/entity/vault/VaultState;Lnet/minecraft/world/level/block/entity/vault/VaultConfig;Lnet/minecraft/world/level/block/entity/vault/VaultSharedData;Lnet/minecraft/core/BlockPos;)V"
            ),
            index = 1
    )
    private static VaultState treatOceanActiveAsActiveInCycleDisplay(VaultState state) {
        if (state == CustomVaultStates.OCEAN_ACTIVE) {
            return VaultState.ACTIVE;
        }
        return state;
    }

    @ModifyVariable(
            method = "tryInsertKey",
            at = @At("HEAD"),
            argsOnly = true
    )
    private static VaultConfig overrideConfigOnUnlock(VaultConfig original, @Local(argsOnly = true) BlockState state) {
        if (state.hasProperty(VaultBlock.STATE)) {
            VaultState current = state.getValue(VaultBlock.STATE);
            if (current == CustomVaultStates.OCEAN_ACTIVE || current == CustomVaultStates.OCEAN_INACTIVE) {
                return CustomVaultStates.createCustomConfig();
            }
        }
        return original;
    }

    @ModifyExpressionValue(
            method = "tryInsertKey",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;getValue(Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Comparable;"
            )
    )
    private static Comparable<?> treatOceanActiveAsActiveInTryInsertKey(Comparable<?> original) {
        if ((Object) original == CustomVaultStates.OCEAN_ACTIVE) {
            return VaultState.ACTIVE;
        }
        return original;
    }
}