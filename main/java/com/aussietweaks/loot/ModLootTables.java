package com.aussietweaks.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public final class ModLootTables {
    public static final ResourceKey<LootTable> OCEAN_VAULT_REWARDS = ResourceKey.create(
            Registries.LOOT_TABLE,
            Identifier.fromNamespaceAndPath("aussietweaks", "chests/ocean_vault_rewards")
    );
    public static final ResourceKey<LootTable> OCEAN_SPAWNER_REWARDS = ResourceKey.create(
            Registries.LOOT_TABLE,
            Identifier.fromNamespaceAndPath("aussietweaks", "chests/ocean_spawner_rewards")
    );
}