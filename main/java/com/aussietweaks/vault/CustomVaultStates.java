package com.aussietweaks.vault;

import com.aussietweaks.item.ModItems;
import com.aussietweaks.loot.ModLootTables;
import java.util.Optional;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.vault.VaultConfig;
import net.minecraft.world.level.block.entity.vault.VaultState;

public final class CustomVaultStates {
    public static VaultState OCEAN_ACTIVE;
    public static VaultState OCEAN_INACTIVE;

    static {
        VaultState.values();
    }

    public static VaultConfig createCustomConfig() {
        return new VaultConfig(
                ModLootTables.OCEAN_VAULT_REWARDS,
                4.0,
                4.5,
                new ItemStack(ModItems.OCEAN_RUIN_KEY),
                Optional.empty()
        );
    }

    public static boolean isCustomVault(VaultConfig config) {
        return config.lootTable().equals(ModLootTables.OCEAN_VAULT_REWARDS);
    }
}