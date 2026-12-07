package com.aussietweaks.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpawnPlacements.class)
public class PhantomSpawnMixin {
    private static final Identifier PHANTOM_ID = Identifier.withDefaultNamespace("phantom");

    @Inject(method = "checkSpawnRules", at = @At("HEAD"), cancellable = true)
    private static <T extends Entity> void restrictPhantomToNight(
            EntityType<T> type,
            ServerLevelAccessor level,
            EntitySpawnReason spawnReason,
            BlockPos pos,
            RandomSource random,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (BuiltInRegistries.ENTITY_TYPE.getKey(type).equals(PHANTOM_ID)) {
            if (spawnReason == EntitySpawnReason.NATURAL || spawnReason == EntitySpawnReason.CHUNK_GENERATION) {
                ServerLevel serverLevel = level.getLevel();
                long dayTime = serverLevel.getOverworldClockTime() % 24000L;
                boolean isNight = dayTime >= 13000L && dayTime <= 23000L;

                if ((!isNight && !serverLevel.isThundering()) || level.getBrightness(LightLayer.BLOCK, pos) > 0) {
                    cir.setReturnValue(false);
                }
            }
        }
    }
}