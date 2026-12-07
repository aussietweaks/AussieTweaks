package com.aussietweaks.mixin;

import com.aussietweaks.block.CustomVaultStates;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawner;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TrialSpawner.class)
public abstract class TrialSpawnerMixin {

    @Inject(method = "applyOminous", at = @At("HEAD"), cancellable = true)
    private void aussietweaks$blockApplyOminous(ServerLevel level, BlockPos pos, CallbackInfo ci) {
        BlockState state = level.getBlockState(pos);
        if (state.hasProperty(CustomVaultStates.OCEAN_SPAWNER)
                && state.getValue(CustomVaultStates.OCEAN_SPAWNER)) {
            ci.cancel();
        }
    }
}