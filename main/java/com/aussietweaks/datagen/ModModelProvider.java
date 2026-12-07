package com.aussietweaks.datagen;

import com.aussietweaks.block.CustomVaultStates;
import com.aussietweaks.client.render.CopperShieldRenderer;
import com.aussietweaks.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Map;
import java.util.Optional;


public class ModModelProvider extends FabricModelProvider {

    private static final ModelTemplate VAULT_TEMPLATE = new ModelTemplate(
            Optional.of(Identifier.withDefaultNamespace("block/vault")),
            Optional.empty(),
            TextureSlot.FRONT,
            TextureSlot.SIDE,
            TextureSlot.TOP,
            TextureSlot.BOTTOM
    );


    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        Identifier activeModelId = Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_active");
        TextureMapping activeTextures = new TextureMapping()
                .put(TextureSlot.FRONT, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_front_active")))
                .put(TextureSlot.SIDE, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_side_active")))
                .put(TextureSlot.TOP, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_top_active")))
                .put(TextureSlot.BOTTOM, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_bottom")));

        VAULT_TEMPLATE.create(activeModelId, activeTextures, blockStateModelGenerator.modelOutput);

        Identifier inactiveModelId = Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault");
        TextureMapping inactiveTextures = new TextureMapping()
                .put(TextureSlot.FRONT, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_front_off")))
                .put(TextureSlot.SIDE, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_side_off")))
                .put(TextureSlot.TOP, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_top")))
                .put(TextureSlot.BOTTOM, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_vault_bottom")));

        VAULT_TEMPLATE.create(inactiveModelId, inactiveTextures, blockStateModelGenerator.modelOutput);
        generateTrialSpawnerWithOceanState(blockStateModelGenerator);
    }

    private void generateTrialSpawnerWithOceanState(BlockModelGenerators generator) {
        var dispatch = PropertyDispatch.initial(
                BlockStateProperties.TRIAL_SPAWNER_STATE,
                BlockStateProperties.OMINOUS,
                CustomVaultStates.OCEAN_SPAWNER
        );

        Identifier oceanInactiveModelId = Identifier.fromNamespaceAndPath(
                "aussietweaks", "block/ocean_trial_spawner"
        );
        TextureMapping inactiveTextures = new TextureMapping()
                .put(TextureSlot.TOP, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_trial_spawner_top_inactive")))
                .put(TextureSlot.BOTTOM, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_trial_spawner_bottom")))
                .put(TextureSlot.SIDE, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_trial_spawner_side_inactive")));
        ModelTemplates.CUBE_BOTTOM_TOP.create(oceanInactiveModelId, inactiveTextures, generator.modelOutput);

        Identifier oceanActiveModelId = Identifier.fromNamespaceAndPath(
                "aussietweaks", "block/ocean_trial_spawner_active"
        );
        TextureMapping activeTextures = new TextureMapping()
                .put(TextureSlot.TOP, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_trial_spawner_top_active")))
                .put(TextureSlot.BOTTOM, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_trial_spawner_bottom")))
                .put(TextureSlot.SIDE, new Material(Identifier.fromNamespaceAndPath("aussietweaks", "block/ocean_trial_spawner_side_active")));
        ModelTemplates.CUBE_BOTTOM_TOP.create(oceanActiveModelId, activeTextures, generator.modelOutput);

        for (TrialSpawnerState state : TrialSpawnerState.values()) {
            for (boolean ominous : new boolean[]{false, true}) {
                for (boolean isOcean : new boolean[]{false, true}) {
                    if (isOcean) {
                        Identifier model = (state == TrialSpawnerState.ACTIVE || state == TrialSpawnerState.EJECTING_REWARD)
                                ? oceanActiveModelId
                                : oceanInactiveModelId;
                        dispatch.select(state, ominous, true, BlockModelGenerators.plainVariant(model));
                    } else {
                        String ominousSuffix = ominous ? "_ominous" : "";
                        String vanillaSuffix = switch (state) {
                            case ACTIVE, EJECTING_REWARD -> "_" + state.getSerializedName() + ominousSuffix;
                            default -> ominousSuffix;
                        };
                        Identifier vanillaModelId = ModelLocationUtils.getModelLocation(Blocks.TRIAL_SPAWNER, vanillaSuffix);
                        dispatch.select(state, ominous, false, BlockModelGenerators.plainVariant(vanillaModelId));
                    }
                }
            }
        }

        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(Blocks.TRIAL_SPAWNER).with(dispatch)
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

        itemModelGenerators.generateFlatItem(ModItems.NETHER_STAR_DUST, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NETHER_STAR_STEAK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ALLAY_WING, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.APPLE_JUICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SWEET_BERRY_JUICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SHULKER_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GHAST_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TURTLE_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NAUTILUS_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FRIED_NAUTILUS_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FROG_LEG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COOKED_BAT_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BAT_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SQUID_TENTACLES, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FRIED_SQUID, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STRIDER_LEG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AXOLOTL_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FRIED_AXOLOTL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CAMEL_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CAMEL_STEAK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ARMADILLO_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COOKED_ARMADILLO_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOAT_MUTTON, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COOKED_GOAT_MUTTON, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.LLAMA_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.LLAMA_STEAK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PANDA_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PANDA_STEAK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POLAR_BEAR_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POLAR_BEAR_STEAK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SNIFFER_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SNIFFER_STEAK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STALLION_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STALLION_STEAK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.APPLE_PIE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SWEET_BERRY_PIE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TURTLE_SOUP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SALMON_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPICY_SALMON_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AXOLOTL_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPICY_AXOLOTL_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SQUID_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPICY_SQUID_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STRIDER_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPICY_STRIDER_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NAUTILUS_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPICY_NAUTILUS_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.EVERYTHING_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPICY_EVERYTHING_ROLL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DISPENSER_MECHANISM, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ACACIA_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BAMBOO_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BIRCH_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHERRY_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRIMSON_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DARK_OAK_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.JUNGLE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MANGROVE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PALE_OAK_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POPLAR_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPRUCE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WARPED_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateSpear(ModItems.ACACIA_SPEAR);
        itemModelGenerators.generateSpear(ModItems.BAMBOO_SPEAR);
        itemModelGenerators.generateSpear(ModItems.BIRCH_SPEAR);
        itemModelGenerators.generateSpear(ModItems.CHERRY_SPEAR);
        itemModelGenerators.generateSpear(ModItems.CRIMSON_SPEAR);
        itemModelGenerators.generateSpear(ModItems.DARK_OAK_SPEAR);
        itemModelGenerators.generateSpear(ModItems.JUNGLE_SPEAR);
        itemModelGenerators.generateSpear(ModItems.MANGROVE_SPEAR);
        itemModelGenerators.generateSpear(ModItems.PALE_OAK_SPEAR);
        itemModelGenerators.generateSpear(ModItems.POPLAR_SPEAR);
        itemModelGenerators.generateSpear(ModItems.SPRUCE_SPEAR);
        itemModelGenerators.generateSpear(ModItems.WARPED_SPEAR);
        itemModelGenerators.generateSpear(ModItems.DEEPSLATE_SPEAR);
        itemModelGenerators.generateSpear(ModItems.BLACKSTONE_SPEAR);
        itemModelGenerators.generateFlatItem(ModItems.ACACIA_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BAMBOO_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BIRCH_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHERRY_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRIMSON_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DARK_OAK_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.JUNGLE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MANGROVE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PALE_OAK_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POPLAR_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPRUCE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WARPED_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ACACIA_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BAMBOO_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BIRCH_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHERRY_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRIMSON_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DARK_OAK_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.JUNGLE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MANGROVE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PALE_OAK_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POPLAR_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPRUCE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WARPED_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ACACIA_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BAMBOO_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BIRCH_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHERRY_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRIMSON_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DARK_OAK_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.JUNGLE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MANGROVE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PALE_OAK_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POPLAR_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPRUCE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WARPED_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ACACIA_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BAMBOO_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BIRCH_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHERRY_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRIMSON_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DARK_OAK_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.JUNGLE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MANGROVE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PALE_OAK_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POPLAR_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPRUCE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WARPED_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLACKSTONE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLACKSTONE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLACKSTONE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLACKSTONE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLACKSTONE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SULFUR_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ICE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_MACE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_MACE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_MACE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_MACE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NETHERITE_MACE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_IRON_WEAPONS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_IRON_TOOLS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_IRON_ARMOR, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_GOLD_WEAPONS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_GOLD_TOOLS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_GOLD_ARMOR, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_DIAMOND_WEAPONS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_DIAMOND_TOOLS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_DIAMOND_ARMOR, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_RANGED, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_WINDSWEPT_MACE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_TRIDENT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COMPENDIUM_ICEBALL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.HANDLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_BLADE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_BLADE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_BLADE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_BLADE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_SPEAR_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_SPEAR_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_SPEAR_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_SPEAR_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_PICKAXE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_PICKAXE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_PICKAXE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_PICKAXE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_AXE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_AXE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_AXE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_AXE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_SHOVEL_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_SHOVEL_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_SHOVEL_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_SHOVEL_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_HOE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_HOE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_HOE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_HOE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_CORE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_CORE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_CORE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_CORE, ModelTemplates.FLAT_ITEM);
        generateCopperShield(itemModelGenerators, ModItems.COPPER_SHIELD);
        itemModelGenerators.generateFlatItem(ModItems.OCEAN_RUIN_KEY, ModelTemplates.FLAT_ITEM);


        itemModelGenerators.generateTrimmableArmorSet(ModItems.ARMADILLO_HELMET, ModItems.ARMADILLO_CHESTPLATE, ModItems.ARMADILLO_LEGGINGS,
                ModItems.ARMADILLO_BOOTS, false, Map.of());

        itemModelGenerators.generateTrimmableArmorSet(ModItems.PHANTOM_HELMET, ModItems.PHANTOM_CHESTPLATE, ModItems.PHANTOM_LEGGINGS,
                                                      ModItems.PHANTOM_BOOTS, false, Map.of());

    }

    private void generateCopperShield(ItemModelGenerators generator, Item shieldItem) {
        ItemModel.Unbaked normalModel = ItemModelUtils.specialModel(
                Identifier.withDefaultNamespace("item/shield"),
                CopperShieldRenderer.DEFAULT_TRANSFORMATION,
                CopperShieldRenderer.Unbaked.INSTANCE
        );

        ItemModel.Unbaked blockingModel = ItemModelUtils.specialModel(
                Identifier.withDefaultNamespace("item/shield_blocking"),
                CopperShieldRenderer.DEFAULT_TRANSFORMATION,
                CopperShieldRenderer.Unbaked.INSTANCE
        );

        generator.itemModelOutput.accept(
                shieldItem,
                ItemModelUtils.conditional(
                        ItemModelUtils.isUsingItem(),
                        blockingModel,
                        normalModel
                )
        );
    }
}