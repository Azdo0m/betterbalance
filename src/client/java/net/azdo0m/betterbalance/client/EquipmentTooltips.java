package net.azdo0m.betterbalance.client;

import net.azdo0m.betterbalance.effects.ModEquipment;
import net.azdo0m.betterbalance.effects.VirtualEnchantments;
import net.azdo0m.betterbalance.item.ModArmor;
import net.azdo0m.betterbalance.item.ModOceanite;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Infobulles facon vanilla (client uniquement) :
 * - en gris sous le nom, comme des enchantements : bonus integres et capacites du materiau ;
 * - en bas, comme la section d'attributs : bonus d'armure complete.
 */
public final class EquipmentTooltips {
    private EquipmentTooltips() {}

    private static final String P = "tooltip.betterbalance.";
    // Doit correspondre a OCEANITE_WET_MULTIPLIER dans EquipmentDamageMixin
    private static final String WET_BONUS_PERCENT = "20";
    // Doit correspondre a SPEED_BONUS (MountHorseMixin) et OCEANITE_SWIM_MULTIPLIER (MountNautilusMixin)
    private static final String MOUNT_SPEED_BONUS_PERCENT = "20";

    private static final Set<Item> NETHERITE_ARMOR = Set.of(
            Items.NETHERITE_HELMET, Items.NETHERITE_CHESTPLATE, Items.NETHERITE_LEGGINGS, Items.NETHERITE_BOOTS);
    private static final Set<Item> OCEANITE_ARMOR = Set.of(
            ModArmor.OCEANITE_HELMET, ModArmor.OCEANITE_CHESTPLATE, ModArmor.OCEANITE_LEGGINGS, ModArmor.OCEANITE_BOOTS);

    // Capacites propres au materiau, affichees comme un enchantement (gris, sous le nom)
    private static final Map<Item, List<String>> ABILITIES = Map.ofEntries(
            Map.entry(Items.NETHERITE_PICKAXE, List.of("autosmelt")),
            Map.entry(Items.NETHERITE_SHOVEL, List.of("autosmelt")),
            Map.entry(Items.NETHERITE_AXE, List.of("autosmelt")),
            Map.entry(Items.NETHERITE_HOE, List.of("autosmelt")),
            Map.entry(ModOceanite.OCEANITE_SWORD, List.of("drenching")),
            Map.entry(ModOceanite.OCEANITE_SPEAR, List.of("drenching")),
            Map.entry(ModOceanite.OCEANITE_AXE, List.of("aqua_affinity", "drenching")),
            Map.entry(ModOceanite.OCEANITE_SHOVEL, List.of("aqua_affinity", "drenching")),
            Map.entry(ModOceanite.OCEANITE_HOE, List.of("aqua_affinity", "drenching")),
            Map.entry(ModOceanite.OCEANITE_PICKAXE, List.of("aqua_affinity")),
            // Armures de monture (une cle avec un point est une traduction vanilla)
            Map.entry(Items.NETHERITE_HORSE_ARMOR, List.of("effect.minecraft.fire_resistance", "lava_swimming")),
            Map.entry(Items.NETHERITE_NAUTILUS_ARMOR, List.of("effect.minecraft.fire_resistance", "lava_swimming", "boiling_dash")),
            Map.entry(ModArmor.OCEANITE_NAUTILUS_ARMOR, List.of("empowered_dash"))
    );

    public static void register() {
        ItemTooltipCallback.EVENT.register((stack, context, flag, lines) -> {
            Item item = stack.getItem();
            List<Component> grey = new ArrayList<>();

            // Bonus integres, sauf si un vrai enchantement au moins aussi fort est deja affiche
            VirtualEnchantments.of(item).forEach((key, level) -> {
                if (realLevel(stack, key) < level) grey.add(enchantmentName(key, level));
            });
            for (String ability : ABILITIES.getOrDefault(item, List.of())) {
                String key = ability.equals("aqua_affinity") ? "enchantment.minecraft.aqua_affinity"
                        : ability.contains(".") ? ability : P + ability;
                grey.add(Component.translatable(key).withStyle(ChatFormatting.GRAY));
            }
            if (!grey.isEmpty()) lines.addAll(Math.min(1, lines.size()), grey);

            // Bonus d'armure complete, en fin d'infobulle
            if (NETHERITE_ARMOR.contains(item)) {
                addSetBonus(lines, Component.translatable("effect.minecraft.fire_resistance"), Component.translatable(P + "lava_swimming"));
            } else if (OCEANITE_ARMOR.contains(item)) {
                addSetBonus(lines, Component.translatable("effect.minecraft.conduit_power"));
            } else if (ModEquipment.OCEANITE_MELEE.contains(item)) {
                // Meme format qu'un attribut vanilla : "+20% Degats d'attaque"
                addSection(lines, "when_wet", Component.translatable("attribute.modifier.plus.1",
                        WET_BONUS_PERCENT, Component.translatable("attribute.name.attack_damage")));
            } else if (item == Items.NETHERITE_HORSE_ARMOR) {
                addSection(lines, "desert_or_badlands", speedBonus());
            } else if (item == ModArmor.OCEANITE_HORSE_ARMOR) {
                addSection(lines, "rain_or_swamp", speedBonus());
            } else if (item == ModArmor.OCEANITE_NAUTILUS_ARMOR) {
                addSection(lines, "in_water", Component.translatable("effect.minecraft.regeneration"), speedBonus());
            }
        });
    }

    private static Component speedBonus() {
        return Component.translatable("attribute.modifier.plus.1",
                MOUNT_SPEED_BONUS_PERCENT, Component.translatable("attribute.name.movement_speed"));
    }

    private static int realLevel(ItemStack stack, ResourceKey<Enchantment> key) {
        for (var entry : stack.getEnchantments().entrySet()) {
            if (entry.getKey().is(key)) return entry.getIntValue();
        }
        return 0;
    }

    // Meme format que le nom d'enchantement vanilla : "Aura de feu I"
    private static Component enchantmentName(ResourceKey<Enchantment> key, int level) {
        MutableComponent name = Component.translatable("enchantment.minecraft." + key.identifier().getPath());
        return name.append(CommonComponents.SPACE).append(Component.translatable("enchantment.level." + level))
                .withStyle(ChatFormatting.GRAY);
    }

    private static void addSetBonus(List<Component> lines, Component... bonuses) {
        addSection(lines, "full_set", bonuses);
    }

    // Section facon attributs vanilla : ligne vide, titre gris, lignes bleues
    private static void addSection(List<Component> lines, String header, Component... bonuses) {
        lines.add(CommonComponents.EMPTY);
        lines.add(Component.translatable(P + header).withStyle(ChatFormatting.GRAY));
        for (Component bonus : bonuses) {
            lines.add(CommonComponents.space().append(bonus).withStyle(ChatFormatting.BLUE));
        }
    }
}
