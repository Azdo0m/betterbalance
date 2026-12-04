package net.azdo0m.betterbalance.effects;

import net.azdo0m.betterbalance.item.ModArmor;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

/**
 * Enchantements "virtuels" : l'objet se comporte comme s'il avait l'enchantement au niveau donne.
 * Regle : on garde le niveau le plus haut entre le virtuel et le vrai, sans jamais additionner.
 * Ils ne sont pas stockes sur l'objet : pas de brillance, pas d'effet a l'enclume ni a la meule.
 */
public final class VirtualEnchantments {
    private VirtualEnchantments() {}

    private static final Map<Item, Map<ResourceKey<Enchantment>, Integer>> BY_ITEM = Map.ofEntries(
            // Netherite : feu
            Map.entry(Items.NETHERITE_SWORD, Map.of(Enchantments.FIRE_ASPECT, 1)),
            Map.entry(Items.NETHERITE_AXE, Map.of(Enchantments.FIRE_ASPECT, 1)),
            Map.entry(Items.NETHERITE_SPEAR, Map.of(Enchantments.FIRE_ASPECT, 1)),
            Map.entry(Items.NETHERITE_HELMET, Map.of(Enchantments.FIRE_PROTECTION, 1)),
            Map.entry(Items.NETHERITE_CHESTPLATE, Map.of(Enchantments.FIRE_PROTECTION, 1)),
            Map.entry(Items.NETHERITE_LEGGINGS, Map.of(Enchantments.FIRE_PROTECTION, 1)),
            Map.entry(Items.NETHERITE_BOOTS, Map.of(Enchantments.FIRE_PROTECTION, 1)),
            // Oceanite : eau
            Map.entry(ModArmor.OCEANITE_HELMET, Map.of(Enchantments.RESPIRATION, 1)),
            Map.entry(ModArmor.OCEANITE_BOOTS, Map.of(Enchantments.DEPTH_STRIDER, 1)),
            // Armures de monture
            Map.entry(Items.NETHERITE_HORSE_ARMOR, Map.of(Enchantments.SOUL_SPEED, 1)),
            Map.entry(ModArmor.OCEANITE_HORSE_ARMOR, Map.of(Enchantments.DEPTH_STRIDER, 1))
    );

    /**
     * Les enchantements reserves aux pieds (Vitesse des ames, Agilite aquatique, Semelles givrantes) ne marchent pas
     * dans l'emplacement corps : sur une armure de cheval, on les applique comme si elle etait portee aux pieds.
     * Les autres (protections, Chute amortie, Epines) marchent deja sur le corps et ne sont pas comptes deux fois.
     */
    public static final EquipmentSlot MOUNT_EFFECT_SLOT = EquipmentSlot.FEET;

    public static boolean isHorseArmorInBody(ItemStack stack, EquipmentSlot slot) {
        return slot == EquipmentSlot.BODY && ModEquipment.HORSE_ARMOR.contains(stack.getItem());
    }

    /** Enchantement qui ne s'applique qu'aux pieds, pas au corps. */
    public static boolean isFeetOnly(Holder<Enchantment> enchantment) {
        return enchantment.value().matchingSlot(MOUNT_EFFECT_SLOT) && !enchantment.value().matchingSlot(EquipmentSlot.BODY);
    }

    // Registres du serveur en cours, pour les appels vanilla qui n'ont aucun contexte de monde
    @Nullable
    private static HolderLookup.Provider serverRegistries;

    public static void setServerRegistries(@Nullable HolderLookup.Provider registries) {
        serverRegistries = registries;
    }

    /** Enchantements virtuels de cet objet (vide si aucun). */
    public static Map<ResourceKey<Enchantment>, Integer> of(Item item) {
        return BY_ITEM.getOrDefault(item, Map.of());
    }

    public static boolean hasAny(ItemStack stack) {
        return !stack.isEmpty() && BY_ITEM.containsKey(stack.getItem());
    }

    /** Niveau virtuel de cet enchantement sur cet objet (0 si aucun). */
    public static int levelOf(ItemStack stack, Holder<Enchantment> enchantment) {
        Map<ResourceKey<Enchantment>, Integer> virtual = BY_ITEM.get(stack.getItem());
        if (virtual == null) return 0;
        for (var entry : virtual.entrySet()) {
            if (enchantment.is(entry.getKey())) return entry.getValue();
        }
        return 0;
    }

    /** Vrais enchantements + virtuels (niveau max par enchantement). Renvoie {@code real} si rien a ajouter. */
    @Nullable
    public static ItemEnchantments merge(ItemStack stack, @Nullable ItemEnchantments real, @Nullable HolderLookup.Provider registries) {
        Map<ResourceKey<Enchantment>, Integer> virtual = BY_ITEM.get(stack.getItem());
        if (virtual == null) return real;
        if (registries == null) registries = serverRegistries;
        if (registries == null) return real;

        var lookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
        ItemEnchantments.Mutable merged = new ItemEnchantments.Mutable(real == null ? ItemEnchantments.EMPTY : real);
        for (var entry : virtual.entrySet()) {
            Holder<Enchantment> existing = null;
            for (Holder<Enchantment> holder : merged.keySet()) {
                if (holder.is(entry.getKey())) { existing = holder; break; }
            }
            if (existing != null) {
                merged.upgrade(existing, entry.getValue()); // garde le max
            } else {
                var holder = lookup.get(entry.getKey());
                if (holder.isPresent()) merged.set(holder.get(), entry.getValue());
            }
        }
        return merged.toImmutable();
    }
}
