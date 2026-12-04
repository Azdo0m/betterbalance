package net.azdo0m.betterbalance.effects;

import net.azdo0m.betterbalance.item.ModArmor;
import net.azdo0m.betterbalance.item.ModOceanite;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Set;

// Listes d'equipement Netherite / Oceanite utilisees par les effets.
public final class ModEquipment {
    private ModEquipment() {}

    // Outils qui fondent leurs drops
    public static final Set<Item> NETHERITE_SMELTING_TOOLS = Set.of(
            Items.NETHERITE_PICKAXE, Items.NETHERITE_SHOVEL, Items.NETHERITE_AXE, Items.NETHERITE_HOE);

    // Outils qui minent sans penalite sous l'eau
    public static final Set<Item> OCEANITE_TOOLS = Set.of(
            ModOceanite.OCEANITE_PICKAXE, ModOceanite.OCEANITE_SHOVEL, ModOceanite.OCEANITE_AXE, ModOceanite.OCEANITE_HOE);

    // Armes qui ralentissent / eteignent la cible
    public static final Set<Item> OCEANITE_MELEE = Set.of(ModOceanite.OCEANITE_SWORD, ModOceanite.OCEANITE_AXE);

    // Toutes les armures de cheval : leurs enchantements de bottes s'appliquent depuis l'emplacement corps
    public static final Set<Item> HORSE_ARMOR = Set.of(
            Items.LEATHER_HORSE_ARMOR, Items.COPPER_HORSE_ARMOR, Items.IRON_HORSE_ARMOR, Items.GOLDEN_HORSE_ARMOR,
            Items.DIAMOND_HORSE_ARMOR, Items.NETHERITE_HORSE_ARMOR, ModArmor.OCEANITE_HORSE_ARMOR);

    /** Armure complete en netherite ou armure de monture en netherite : flammes, lave -75 %, nage dans la lave. */
    public static boolean hasNetheriteFireProtection(LivingEntity entity) {
        return hasFullNetherite(entity)
                || wearsBody(entity, Items.NETHERITE_HORSE_ARMOR) || wearsBody(entity, Items.NETHERITE_NAUTILUS_ARMOR);
    }

    /** Armure portee dans l'emplacement corps (cheval, nautile...). */
    public static boolean wearsBody(LivingEntity entity, Item item) {
        return entity.getItemBySlot(EquipmentSlot.BODY).is(item);
    }

    public static boolean hasFullNetherite(LivingEntity entity) {
        return isWearing(entity, Items.NETHERITE_HELMET, Items.NETHERITE_CHESTPLATE, Items.NETHERITE_LEGGINGS, Items.NETHERITE_BOOTS);
    }

    public static boolean hasFullOceanite(LivingEntity entity) {
        return isWearing(entity, ModArmor.OCEANITE_HELMET, ModArmor.OCEANITE_CHESTPLATE, ModArmor.OCEANITE_LEGGINGS, ModArmor.OCEANITE_BOOTS);
    }

    public static boolean holds(LivingEntity entity, Set<Item> items) {
        return items.contains(entity.getMainHandItem().getItem());
    }

    public static boolean is(ItemStack stack, Set<Item> items) {
        return items.contains(stack.getItem());
    }

    private static boolean isWearing(LivingEntity entity, Item head, Item chest, Item legs, Item feet) {
        return entity.getItemBySlot(EquipmentSlot.HEAD).is(head)
                && entity.getItemBySlot(EquipmentSlot.CHEST).is(chest)
                && entity.getItemBySlot(EquipmentSlot.LEGS).is(legs)
                && entity.getItemBySlot(EquipmentSlot.FEET).is(feet);
    }
}
