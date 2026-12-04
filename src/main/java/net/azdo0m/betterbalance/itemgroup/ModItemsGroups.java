package net.azdo0m.betterbalance.itemgroup;

import net.azdo0m.betterbalance.block.ModBlock;
import net.azdo0m.betterbalance.item.ModArmor;
import net.azdo0m.betterbalance.item.ModItems;
import net.azdo0m.betterbalance.item.ModOceanite;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

public class ModItemsGroups {
    public static void registerModItemsGroup(){

        // BLOCKS
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> {
            content.insertAfter(Items.NETHERITE_BLOCK, ModBlock.OCEANITE_BLOCK);
        });

        // INGREDIENTS
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.insertAfter(Items.NETHERITE_INGOT, ModItems.OCEANITE_INGOT);
            entries.insertAfter(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, ModItems.OCEANITE_UPGRADE_SMITHING_TEMPLATE);
        });

        // COMBAT
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.insertAfter(Items.NETHERITE_BOOTS, ModArmor.OCEANITE_HELMET);
            entries.insertAfter(ModArmor.OCEANITE_HELMET, ModArmor.OCEANITE_CHESTPLATE);
            entries.insertAfter(ModArmor.OCEANITE_CHESTPLATE, ModArmor.OCEANITE_LEGGINGS);
            entries.insertAfter(ModArmor.OCEANITE_LEGGINGS, ModArmor.OCEANITE_BOOTS);

            entries.insertAfter(Items.NETHERITE_SWORD, ModOceanite.OCEANITE_SWORD);
            entries.insertAfter(Items.NETHERITE_SPEAR, ModOceanite.OCEANITE_SPEAR);
            entries.insertAfter(Items.NETHERITE_AXE, ModOceanite.OCEANITE_AXE);
            entries.insertAfter(Items.NETHERITE_HORSE_ARMOR, ModArmor.OCEANITE_HORSE_ARMOR);
            entries.insertAfter(Items.NETHERITE_NAUTILUS_ARMOR, ModArmor.OCEANITE_NAUTILUS_ARMOR);
        });

        // TOOLS
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.insertAfter(Items.NETHERITE_HOE, ModOceanite.OCEANITE_SHOVEL);
            entries.insertAfter(ModOceanite.OCEANITE_SHOVEL, ModOceanite.OCEANITE_PICKAXE);
            entries.insertAfter(ModOceanite.OCEANITE_PICKAXE, ModOceanite.OCEANITE_AXE);
            entries.insertAfter(ModOceanite.OCEANITE_AXE, ModOceanite.OCEANITE_HOE);
        });
    }
}
