package com.aussietweaks.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.skeleton.Bogged;
import net.minecraft.world.entity.monster.zombie.Husk;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.trim.*;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import net.minecraft.world.level.levelgen.structure.structures.DesertPyramidPiece;
import net.minecraft.world.level.levelgen.structure.structures.JungleTemplePiece;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(StructureStart.class)
public abstract class StructureStartMixin {

    @Shadow @Final private PiecesContainer pieceContainer;

    @Inject(method = "placeInChunk", at = @At("TAIL"))
    private void onPlaceInChunk(
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox chunkBox,
            ChunkPos chunkPos,
            CallbackInfo ci
    ) {
        for (StructurePiece piece : this.pieceContainer.pieces()) {
            BoundingBox box = piece.getBoundingBox();
            BlockPos center = box.getCenter();

            if (!chunkBox.isInside(center)) {
                continue;
            }

            if (piece instanceof DesertPyramidPiece) {
                spawnDesertPyramidHusks(level, random, box, center);
            } else if (piece instanceof JungleTemplePiece) {
                spawnJungleTempleBogged(level, random, box, center);
            }
        }
    }

    @Unique
    private static void spawnDesertPyramidHusks(WorldGenLevel level, RandomSource random, BoundingBox box, BlockPos center) {
        RegistryAccess registries = level.registryAccess();
        Holder<TrimMaterial> copper = registries.lookupOrThrow(Registries.TRIM_MATERIAL).getOrThrow(TrimMaterials.COPPER);
        Holder<TrimPattern> dune = registries.lookupOrThrow(Registries.TRIM_PATTERN).getOrThrow(TrimPatterns.DUNE);
        ArmorTrim duneCopperTrim = new ArmorTrim(copper, dune);

        int floorY = box.minY() + 1;
        int[][] offsets = {
                {-3, -3},
                { 3, -3},
                {-3,  3},
                { 3,  3}
        };

        for (int[] offset : offsets) {
            BlockPos spawnPos = new BlockPos(center.getX() + offset[0], floorY, center.getZ() + offset[1]);

            Husk husk = EntityTypes.HUSK.create(level.getLevel(), EntitySpawnReason.STRUCTURE);
            if (husk != null) {
                husk.snapTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, random.nextFloat() * 360.0F, 0.0F);
                husk.finalizeSpawn(level, level.getCurrentDifficultyAt(spawnPos), EntitySpawnReason.STRUCTURE, null);
                husk.setBaby(false);

                husk.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
                husk.setItemSlot(EquipmentSlot.HEAD, createTrimmedArmor(Items.IRON_HELMET, duneCopperTrim));
                husk.setItemSlot(EquipmentSlot.CHEST, createTrimmedArmor(Items.IRON_CHESTPLATE, duneCopperTrim));

                husk.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
                husk.setDropChance(EquipmentSlot.HEAD, 0.0F);
                husk.setDropChance(EquipmentSlot.CHEST, 0.0F);
                husk.setDropChance(EquipmentSlot.LEGS, 0.0F);
                husk.setDropChance(EquipmentSlot.FEET, 0.0F);

                husk.setPersistenceRequired();
                level.addFreshEntityWithPassengers(husk);
            }
        }
    }

    @Unique
    private static void spawnJungleTempleBogged(WorldGenLevel level, RandomSource random, BoundingBox box, BlockPos center) {
        int floorY = box.minY() + 1;

        int[][] offsets = {
                {-2, -2},
                { 2, -2},
                { 0,  2}
        };

        for (int[] offset : offsets) {
            BlockPos spawnPos = new BlockPos(center.getX() + offset[0], floorY, center.getZ() + offset[1]);

            Bogged bogged = EntityTypes.BOGGED.create(level.getLevel(), EntitySpawnReason.STRUCTURE);
            if (bogged != null) {
                bogged.snapTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, random.nextFloat() * 360.0F, 0.0F);
                bogged.finalizeSpawn(level, level.getCurrentDifficultyAt(spawnPos), EntitySpawnReason.STRUCTURE, null);

                bogged.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
                bogged.setItemSlot(EquipmentSlot.CHEST, ItemStack.EMPTY);
                bogged.setItemSlot(EquipmentSlot.LEGS, ItemStack.EMPTY);
                bogged.setItemSlot(EquipmentSlot.FEET, ItemStack.EMPTY);



                bogged.setPersistenceRequired();
                level.addFreshEntityWithPassengers(bogged);
            }
        }
    }

    @Unique
    private static ItemStack createTrimmedArmor(Item armorItem, ArmorTrim trim) {
        ItemStack stack = new ItemStack(armorItem);
        stack.set(DataComponents.TRIM, trim);
        return stack;
    }
}