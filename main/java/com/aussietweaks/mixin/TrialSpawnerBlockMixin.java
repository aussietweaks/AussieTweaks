package com.aussietweaks.mixin;

import com.aussietweaks.block.CustomVaultStates;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TrialSpawnerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TrialSpawnerBlock.class)
public abstract class TrialSpawnerBlockMixin {

    @Inject(method = "createBlockStateDefinition", at = @At("TAIL"))
    private void addOceanProperty(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(CustomVaultStates.OCEAN_SPAWNER);
    }

    @ModifyArg(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/TrialSpawnerBlock;registerDefaultState(Lnet/minecraft/world/level/block/state/BlockState;)V"
            )
    )
    private BlockState setDefaultOceanFalse(BlockState defaultState) {
        return defaultState.setValue(CustomVaultStates.OCEAN_SPAWNER, false);
    }
}