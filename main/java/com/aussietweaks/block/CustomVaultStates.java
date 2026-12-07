package com.aussietweaks.block;

import com.aussietweaks.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.vault.VaultConfig;
import net.minecraft.world.level.block.entity.vault.VaultState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.Optional;

public class CustomVaultStates {

    public static VaultState OCEAN_ACTIVE;
    public static VaultState OCEAN_INACTIVE;

    public static final BooleanProperty OCEAN_SPAWNER = BooleanProperty.create("ocean");

    public static VaultState getOceanInactive() {
        if (OCEAN_INACTIVE == null) {
            VaultState.values(); // Force VaultState.<clinit>
            if (OCEAN_INACTIVE == null) {
                OCEAN_INACTIVE = VaultState.valueOf("OCEAN_INACTIVE");
            }
        }
        return OCEAN_INACTIVE;
    }

    public static VaultState getOceanActive() {
        if (OCEAN_ACTIVE == null) {
            VaultState.values();
            if (OCEAN_ACTIVE == null) {
                OCEAN_ACTIVE = VaultState.valueOf("OCEAN_ACTIVE");
            }
        }
        return OCEAN_ACTIVE;
    }

    public static final ResourceKey<LootTable> OCEAN_VAULT_LOOT_TABLE = ResourceKey.create(
            Registries.LOOT_TABLE,
            Identifier.fromNamespaceAndPath("aussietweaks", "chests/ocean_vault_rewards")
    );

    public static VaultConfig createCustomConfig() {
        return new VaultConfig(
                OCEAN_VAULT_LOOT_TABLE,
                4.0,
                4.5,
                new ItemStack(ModItems.OCEAN_RUIN_KEY),
                Optional.of(OCEAN_VAULT_LOOT_TABLE)
        );
    }

    public static boolean isCustomVault(VaultConfig config) {
        return config != null && config.lootTable().equals(OCEAN_VAULT_LOOT_TABLE);
    }
}