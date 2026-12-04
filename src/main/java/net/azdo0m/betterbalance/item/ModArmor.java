package net.azdo0m.betterbalance.item;

import net.azdo0m.betterbalance.BetterBalance;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantable;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.Map;
import java.util.function.Function;

import static net.azdo0m.betterbalance.item.ModItems.register;

public class ModArmor {
    public static void registerModArmors() {
        BetterBalance.LOGGER.info("Registering Mod Armors for " + BetterBalance.MOD_ID);

        // Armures de cheval et de nautile enchantables (table et livres), enchantabilite du materiau.
        // Les enchantements autorises sont definis par les tags enchantable/* (data/minecraft/tags/item/enchantable).
        DefaultItemComponentEvents.MODIFY.register(context -> mountArmorEnchantability().forEach((item, value) ->
                context.modify(item, components -> components.set(DataComponents.ENCHANTABLE, new Enchantable(value)))));
    }

    private static Map<Item, Integer> mountArmorEnchantability() {
        return Map.ofEntries(
                Map.entry(Items.LEATHER_HORSE_ARMOR, ArmorMaterials.LEATHER.enchantmentValue()),
                Map.entry(Items.COPPER_HORSE_ARMOR, ArmorMaterials.COPPER.enchantmentValue()),
                Map.entry(Items.IRON_HORSE_ARMOR, ArmorMaterials.IRON.enchantmentValue()),
                Map.entry(Items.GOLDEN_HORSE_ARMOR, ArmorMaterials.GOLD.enchantmentValue()),
                Map.entry(Items.DIAMOND_HORSE_ARMOR, ArmorMaterials.DIAMOND.enchantmentValue()),
                Map.entry(Items.NETHERITE_HORSE_ARMOR, ArmorMaterials.NETHERITE.enchantmentValue()),
                Map.entry(OCEANITE_HORSE_ARMOR, ModArmorMaterial.OCEANITE.enchantmentValue()),
                Map.entry(Items.COPPER_NAUTILUS_ARMOR, ArmorMaterials.COPPER.enchantmentValue()),
                Map.entry(Items.IRON_NAUTILUS_ARMOR, ArmorMaterials.IRON.enchantmentValue()),
                Map.entry(Items.GOLDEN_NAUTILUS_ARMOR, ArmorMaterials.GOLD.enchantmentValue()),
                Map.entry(Items.DIAMOND_NAUTILUS_ARMOR, ArmorMaterials.DIAMOND.enchantmentValue()),
                Map.entry(Items.NETHERITE_NAUTILUS_ARMOR, ArmorMaterials.NETHERITE.enchantmentValue()),
                Map.entry(OCEANITE_NAUTILUS_ARMOR, ModArmorMaterial.OCEANITE.enchantmentValue()));
    }

    //HELMET
    public static final Item OCEANITE_HELMET = register(
            "armor/oceanite_inventory_helmet",
            Item::new,
            new Item.Properties().humanoidArmor(ModArmorMaterial.OCEANITE, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(ModArmorMaterial.BASE_DURABILITY))
    );

    //CHESTPLATE
    public static final Item OCEANITE_CHESTPLATE = register(
            "armor/oceanite_inventory_chestplate",
            Item::new,
            new Item.Properties().humanoidArmor(ModArmorMaterial.OCEANITE, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(ModArmorMaterial.BASE_DURABILITY))
    );

    //LEGGINGS
    public static final Item OCEANITE_LEGGINGS = register(
            "armor/oceanite_inventory_leggings",
            Item::new,
            new Item.Properties().humanoidArmor(ModArmorMaterial.OCEANITE, ArmorType.LEGGINGS)
                    .durability(ArmorType.LEGGINGS.getDurability(ModArmorMaterial.BASE_DURABILITY))
    );
    //BOOTS
    public static final Item OCEANITE_BOOTS = register(
            "armor/oceanite_inventory_boots",
            Item::new,
            new Item.Properties().humanoidArmor(ModArmorMaterial.OCEANITE, ArmorType.BOOTS)
                    .durability(ArmorType.BOOTS.getDurability(ModArmorMaterial.BASE_DURABILITY))
    );

    //HORSE ARMOR
    public static final Item OCEANITE_HORSE_ARMOR = register(
            "armor/oceanite_horse_armor",
            Item::new,
            new Item.Properties().horseArmor(ModArmorMaterial.OCEANITE)
    );

    //NAUTILUS ARMOR
    public static final Item OCEANITE_NAUTILUS_ARMOR = register(
            "armor/oceanite_nautilus_armor",
            Item::new,
            new Item.Properties().nautilusArmor(ModArmorMaterial.OCEANITE)
    );
}

