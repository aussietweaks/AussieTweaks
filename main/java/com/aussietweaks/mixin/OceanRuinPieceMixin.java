package com.aussietweaks.mixin;

import com.aussietweaks.block.CustomVaultStates;
import com.aussietweaks.loot.ModLootTables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.VaultBlock;
import net.minecraft.world.level.block.entity.TrialSpawnerBlockEntity;
import net.minecraft.world.level.block.entity.vault.VaultBlockEntity;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawner;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerConfig;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.structures.OceanRuinPieces;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.world.level.levelgen.structure.StructurePiece;

import java.util.List;
import java.util.Optional;

@Mixin(OceanRuinPieces.OceanRuinPiece.class)
public abstract class OceanRuinPieceMixin {

    @Shadow
    @Final
    private boolean isLarge;

    @Unique
    private boolean hasPlacedVault = false;

    @Inject(method = "handleDataMarker", at = @At("HEAD"), cancellable = true)
    private void replaceLargeRuinChestWithOceanVault(
            String name, BlockPos pos, ServerLevelAccessor level,
            RandomSource random, BoundingBox box, CallbackInfo ci) {

        if (!this.isLarge || !"chest".equals(name)) {
            return;
        }

        ci.cancel();

        if (this.hasPlacedVault || !box.isInside(pos)) {
            return;
        }
        if (hasExistingVaultOrSpawnerNearby(pos, level, 16)) {
            this.hasPlacedVault = true;
            return;
        }

        BlockState existing = level.getBlockState(pos);
        Direction facing = existing.hasProperty(HorizontalDirectionalBlock.FACING)
                ? existing.getValue(HorizontalDirectionalBlock.FACING)
                : Direction.Plane.HORIZONTAL.getRandomDirection(random);

        placeVaultAndSpawner(pos, facing, level, random, box);
        this.hasPlacedVault = true;
    }

    @Inject(method = "postProcess", at = @At("TAIL"))
    private void ensureLargeRuinHasVault(
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox box,
            ChunkPos chunkPos,
            BlockPos pivot,
            CallbackInfo ci) {

        if (!this.isLarge) {
            return;
        }

        BoundingBox pieceBox = ((StructurePiece) (Object) this).getBoundingBox();
        BlockPos center = new BlockPos(
                (pieceBox.minX() + pieceBox.maxX()) / 2,
                pieceBox.minY() + 1,
                (pieceBox.minZ() + pieceBox.maxZ()) / 2
        );

        if (!this.hasPlacedVault && box.isInside(center) && !hasExistingVaultOrSpawnerNearby(center, level, 16)) {
            BlockPos targetPos = findFallbackVaultPos(center, level, box);
            if (targetPos != null) {
                Direction facing = Direction.Plane.HORIZONTAL.getRandomDirection(random);
                placeVaultAndSpawner(targetPos, facing, level, random, box);
                this.hasPlacedVault = true;
            }
        }

        for (BlockPos scanPos : BlockPos.betweenClosed(
                Math.max(pieceBox.minX() - 2, box.minX()),
                Math.max(pieceBox.minY() - 2, box.minY()),
                Math.max(pieceBox.minZ() - 2, box.minZ()),
                Math.min(pieceBox.maxX() + 2, box.maxX()),
                Math.min(pieceBox.maxY() + 2, box.maxY()),
                Math.min(pieceBox.maxZ() + 2, box.maxZ()))) {

            BlockState state = level.getBlockState(scanPos);
            if (state.is(Blocks.VAULT)
                    || (state.is(Blocks.TRIAL_SPAWNER) && state.getValue(CustomVaultStates.OCEAN_SPAWNER))) {
                clearBlockAbove(scanPos.above(1), level);
                clearBlockAbove(scanPos.above(2), level);
            }
        }
    }


    @Unique
    private void placeVaultAndSpawner(
            BlockPos pos, Direction facing, ServerLevelAccessor level,
            RandomSource random, BoundingBox box) {

        BlockState vaultState = Blocks.VAULT.defaultBlockState()
                .setValue(VaultBlock.STATE, CustomVaultStates.getOceanInactive())
                .setValue(VaultBlock.FACING, facing);

        level.setBlock(pos, vaultState, Block.UPDATE_ALL);

        if (level.getBlockEntity(pos) instanceof VaultBlockEntity vaultBe) {
            vaultBe.setConfig(CustomVaultStates.createCustomConfig());
            vaultBe.setChanged();
        }

        clearBlockAbove(pos.above(1), level);
        clearBlockAbove(pos.above(2), level);
        placeOceanTrialSpawnerNearby(pos, level, random, box);
    }

    @Unique
    private BlockPos findFallbackVaultPos(BlockPos center, ServerLevelAccessor level, BoundingBox box) {
        for (int dy = 0; dy <= 4; dy++) {
            for (int dx = -3; dx <= 3; dx++) {
                for (int dz = -3; dz <= 3; dz++) {
                    BlockPos candidate = center.offset(dx, dy, dz);
                    if (!box.isInside(candidate)) continue;

                    BlockState stateAt = level.getBlockState(candidate);
                    BlockState below = level.getBlockState(candidate.below());

                    if ((stateAt.is(Blocks.WATER) || stateAt.isAir() || stateAt.canBeReplaced())
                            && !below.isAir() && !below.is(Blocks.WATER) && !below.canBeReplaced()) {
                        return candidate;
                    }
                }
            }
        }
        return null;
    }

    @Unique
    private boolean hasExistingVaultOrSpawnerNearby(BlockPos center, ServerLevelAccessor level, int radius) {
        for (BlockPos checkPos : BlockPos.betweenClosed(
                center.offset(-radius, -radius, -radius),
                center.offset(radius, radius, radius))) {
            BlockState state = level.getBlockState(checkPos);
            if (state.is(Blocks.VAULT)
                    || (state.is(Blocks.TRIAL_SPAWNER) && state.getValue(CustomVaultStates.OCEAN_SPAWNER))) {
                return true;
            }
        }
        return false;
    }

    @Unique
    private boolean canWrite(ServerLevelAccessor level, BlockPos pos) {
        if (level instanceof WorldGenLevel worldGenLevel) {
            return worldGenLevel.ensureCanWrite(pos);
        }
        return true;
    }

    @Unique
    private void clearBlockAbove(BlockPos abovePos, ServerLevelAccessor level) {
        if (!canWrite(level, abovePos)) return;

        BlockState aboveState = level.getBlockState(abovePos);
        boolean isUnderwater = !aboveState.getFluidState().isEmpty()
                || !level.getFluidState(abovePos.north()).isEmpty()
                || !level.getFluidState(abovePos.south()).isEmpty()
                || !level.getFluidState(abovePos.east()).isEmpty()
                || !level.getFluidState(abovePos.west()).isEmpty();

        level.setBlock(
                abovePos,
                isUnderwater ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState(),
                Block.UPDATE_ALL
        );
    }

    @Unique
    private void placeOceanTrialSpawnerNearby(BlockPos vaultPos, ServerLevelAccessor level, RandomSource random, BoundingBox box) {
        List<Direction> dirs = Direction.Plane.HORIZONTAL.shuffledCopy(random);

        for (Direction dir : dirs) {
            BlockPos candidate = vaultPos.relative(dir);
            if (!canWrite(level, candidate)) continue;

            BlockState stateAt = level.getBlockState(candidate);
            BlockState below = level.getBlockState(candidate.below());

            if ((stateAt.is(Blocks.WATER) || stateAt.isAir() || stateAt.canBeReplaced())
                    && !below.isAir() && !below.is(Blocks.WATER)) {
                spawnConfiguredTrialSpawner(candidate, level);
                return;
            }
        }

        for (Direction dir : dirs) {
            BlockPos candidate = vaultPos.relative(dir);
            if (!canWrite(level, candidate)) continue;

            BlockState stateAt = level.getBlockState(candidate);
            if (stateAt.is(Blocks.GRAVEL) || stateAt.is(Blocks.SAND)
                    || stateAt.is(Blocks.SUSPICIOUS_GRAVEL) || stateAt.is(Blocks.SUSPICIOUS_SAND)) {
                spawnConfiguredTrialSpawner(candidate, level);
                return;
            }
        }

        int[] offsets = new int[]{-2, -1, 0, 1, 2};
        int[] yOffsets = new int[]{0, -1, 1};
        for (int dy : yOffsets) {
            for (int dx : offsets) {
                for (int dz : offsets) {
                    if (dx == 0 && dz == 0) continue;
                    BlockPos candidate = vaultPos.offset(dx, dy, dz);
                    if (!canWrite(level, candidate)) continue;

                    BlockState stateAt = level.getBlockState(candidate);
                    if (stateAt.is(Blocks.VAULT)) continue;

                    if (stateAt.is(Blocks.WATER) || stateAt.isAir() || stateAt.canBeReplaced()
                            || stateAt.is(Blocks.GRAVEL) || stateAt.is(Blocks.SAND)) {
                        BlockPos belowPos = candidate.below();
                        BlockState below = level.getBlockState(belowPos);
                        if (canWrite(level, belowPos) && (below.isAir() || below.is(Blocks.WATER))) {
                            level.setBlock(belowPos, Blocks.STONE_BRICKS.defaultBlockState(), Block.UPDATE_ALL);
                        }
                        spawnConfiguredTrialSpawner(candidate, level);
                        return;
                    }
                }
            }
        }

        for (Direction dir : dirs) {
            BlockPos candidate = vaultPos.relative(dir);
            if (canWrite(level, candidate) && !level.getBlockState(candidate).is(Blocks.VAULT)) {
                spawnConfiguredTrialSpawner(candidate, level);
                return;
            }
        }
    }

    @Unique
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void spawnConfiguredTrialSpawner(BlockPos pos, ServerLevelAccessor level) {
        if (!canWrite(level, pos)) return;

        level.setBlock(
                pos,
                Blocks.TRIAL_SPAWNER.defaultBlockState().setValue(CustomVaultStates.OCEAN_SPAWNER, true),
                Block.UPDATE_ALL
        );

        clearBlockAbove(pos.above(1), level);
        clearBlockAbove(pos.above(2), level);

        if (level.getBlockEntity(pos) instanceof TrialSpawnerBlockEntity spawnerBe) {
            TrialSpawner spawner = spawnerBe.getTrialSpawner();

            CompoundTag entityNbt = new CompoundTag();
            entityNbt.putString("id", BuiltInRegistries.ENTITY_TYPE.getKey(EntityTypes.DROWNED).toString());
            SpawnData drownedSpawn = new SpawnData(
                    entityNbt,
                    Optional.of(new SpawnData.CustomSpawnRules(
                            new InclusiveRange(0, 15),
                            new InclusiveRange(0, 15)
                    )),
                    Optional.empty()
            );

            TrialSpawnerConfig customConfig = TrialSpawnerConfig.builder()
                    .spawnRange(4)
                    .totalMobs(4.0F)
                    .simultaneousMobs(2.0F)
                    .ticksBetweenSpawn(40)
                    .spawnPotentialsDefinition(WeightedList.of(drownedSpawn))
                    .lootTablesToEject(WeightedList.of(ModLootTables.OCEAN_SPAWNER_REWARDS))
                    .build();

            ((TrialSpawnerAccessor) (Object) spawner).setConfig(new TrialSpawner.FullConfig(
                    Holder.direct(customConfig),
                    Holder.direct(customConfig),
                    36000,
                    14
            ));
            spawnerBe.setChanged();
        }
    }
}