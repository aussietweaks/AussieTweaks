package com.aussietweaks;

import com.aussietweaks.creativemodetab.ModCreativeModeTabs;
import com.aussietweaks.item.ModItems;
import com.aussietweaks.loot.ModLootTableModifiers;
import com.aussietweaks.vault.CustomVaultStates;
import com.aussietweaks.worldgen.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.VaultBlock;
import net.minecraft.world.level.block.entity.vault.VaultBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AussieTweaks implements ModInitializer {
	public static final String MOD_ID = "aussietweaks";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModCreativeModeTabs.FoodTab.initialize();
		ModCreativeModeTabs.ArmorTab.initialize();
		ModCreativeModeTabs.WeaponTab.initialize();
		ModCreativeModeTabs.ToolTab.initialize();
		ModCreativeModeTabs.UtilityTab.initialize();
		ModWorldGeneration.generateModWorldGen();

		LOGGER.info("Hello Fabric world!");

		LootTableEvents.MODIFY.register(ModLootTableModifiers::modifyLootTables);

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				if (hasFullPhantomArmor(player)) {
					applyNightVision(player);
				}
			}
		});

	}

	private static boolean hasFullPhantomArmor(ServerPlayer player) {
		return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.PHANTOM_HELMET)
				&& player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.PHANTOM_CHESTPLATE)
				&& player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.PHANTOM_LEGGINGS)
				&& player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.PHANTOM_BOOTS);
	}

	private static void applyNightVision(ServerPlayer player) {
		MobEffectInstance existing = player.getEffect(MobEffects.NIGHT_VISION);

		if (existing == null || existing.getDuration() <= 220) {
			player.addEffect(new MobEffectInstance(
					MobEffects.NIGHT_VISION,
					400,
					0,
					false,
					false,
					true
			));
		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
