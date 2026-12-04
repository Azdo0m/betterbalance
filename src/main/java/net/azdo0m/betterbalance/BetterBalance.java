package net.azdo0m.betterbalance;

import net.azdo0m.betterbalance.block.ModBlock;
import net.azdo0m.betterbalance.effects.ModEquipmentEffects;
import net.azdo0m.betterbalance.gamerule.ModGameRules;
import net.azdo0m.betterbalance.item.ModArmor;
import net.azdo0m.betterbalance.item.ModArmorMaterial;
import net.azdo0m.betterbalance.item.ModItems;
import net.azdo0m.betterbalance.itemgroup.ModItemsGroups;
import net.azdo0m.betterbalance.item.ModOceanite;
import net.azdo0m.betterbalance.loot.ModLootTableModifiers;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BetterBalance implements ModInitializer {
	public static final String MOD_ID = "betterbalance";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ModBlock.registerModBlock();
		ModArmor.registerModArmors();
		ModArmorMaterial.registerModArmorMaterial();
		ModItems.registerModItems();
		ModItemsGroups.registerModItemsGroup();

		ModOceanite.registerOceanite();
		ModLootTableModifiers.registerModLootTableModifiers();
		ModEquipmentEffects.registerModEquipmentEffects();
		ModGameRules.registerModGameRules();
	}
}