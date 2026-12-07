package com.aussietweaks.datagen;

import com.aussietweaks.item.ModItems;
import com.aussietweaks.loot.ModLootTables;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetPotionFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.functions.SetEnchantmentsFunction;

public class ModLootTableProvider extends SimpleFabricLootTableSubProvider {

    private final CompletableFuture<HolderLookup.Provider> registriesFuture;

    public ModLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture, LootContextParamSets.VAULT);
        this.registriesFuture = registriesFuture;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> exporter) {
        HolderLookup.RegistryLookup<Enchantment> enchantments =
                this.registriesFuture.join().lookupOrThrow(Registries.ENCHANTMENT);
        exporter.accept(
                ModLootTables.OCEAN_VAULT_REWARDS,
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(
                                                LootItem.lootTableItem(ModItems.COMPENDIUM_TRIDENT)
                                                        .setWeight(2)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.DIAMOND_NAUTILUS_ARMOR)
                                                        .setWeight(1)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.BOOK)
                                                        .setWeight(1)
                                                        .apply(
                                                                new SetEnchantmentsFunction.Builder()
                                                                        .withEnchantment(
                                                                                enchantments.getOrThrow(Enchantments.DEPTH_STRIDER),
                                                                                ContextIntProviders.exactly(1)
                                                                        )
                                                        )
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.BOOK)
                                                        .setWeight(1)
                                                        .apply(
                                                                new SetEnchantmentsFunction.Builder()
                                                                        .withEnchantment(
                                                                                enchantments.getOrThrow(Enchantments.AQUA_AFFINITY),
                                                                                ContextIntProviders.exactly(1)
                                                                        )
                                                        )
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.BOOK)
                                                        .setWeight(1)
                                                        .apply(
                                                                new SetEnchantmentsFunction.Builder()
                                                                        .withEnchantment(
                                                                                enchantments.getOrThrow(Enchantments.IMPALING),
                                                                                ContextIntProviders.between(1, 3)
                                                                        )
                                                        )
                                        )
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(
                                                LootItem.lootTableItem(Items.NAUTILUS_SHELL)
                                                        .setWeight(4)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,3)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.COPPER_NAUTILUS_ARMOR)
                                                        .setWeight(3)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.GOLDEN_NAUTILUS_ARMOR)
                                                        .setWeight(2)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.IRON_NAUTILUS_ARMOR)
                                                        .setWeight(2)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.EMERALD)
                                                        .setWeight(2)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,4)))
                                        )
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(
                                                LootItem.lootTableItem(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE)
                                                        .setWeight(3)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.EMERALD)
                                                        .setWeight(2)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,6)))
                                        )
                        ));

        exporter.accept(
                ModLootTables.OCEAN_SPAWNER_REWARDS,
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(
                                                LootItem.lootTableItem(ModItems.OCEAN_RUIN_KEY)
                                                        .setWeight(3)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(Items.POTION)
                                                        .setWeight(1)
                                                        .apply(SetPotionFunction.setPotion(Potions.WATER_BREATHING))
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                                        )
                                        .add(
                                                LootItem.lootTableItem(ModItems.FRIED_NAUTILUS_MEAT)
                                                        .setWeight(1)
                                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2,3)))
                                        )
                        )
        );
    }

    @Override
    public void run() {
    }
}