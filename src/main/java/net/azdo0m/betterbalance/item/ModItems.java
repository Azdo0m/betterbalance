package net.azdo0m.betterbalance.item;

import net.azdo0m.betterbalance.BetterBalance;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.ChatFormatting;
import net.minecraft.util.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SmithingTemplateItem;
import java.util.List;
import java.util.function.Function;

public class ModItems {
    public static void registerModItems() {
        BetterBalance.LOGGER.info("Registering Mod Items for " + BetterBalance.MOD_ID);
    }

    public static <T extends Item> T register(
            String name,
            Function<Item.Properties, T> itemFactory,
            Item.Properties settings
    ) {

        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BetterBalance.MOD_ID, name));

        // Create the item instance.
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    //Item
    public static final Item OCEANITE_INGOT = register("oceanite_ingot", Item::new, new Item.Properties());


    // Smithing template (diamant -> Oceanite), meme fonctionnement que celui de netherite
    public static final Item OCEANITE_UPGRADE_SMITHING_TEMPLATE = register(
            "oceanite_upgrade_smithing_template",
            properties -> new SmithingTemplateItem(
                    templateText("applies_to", ChatFormatting.BLUE),
                    templateText("ingredients", ChatFormatting.BLUE),
                    templateText("base_slot_description", null),
                    templateText("additions_slot_description", null),
                    List.of(
                            slotIcon("helmet"), slotIcon("sword"),
                            slotIcon("chestplate"), slotIcon("pickaxe"),
                            slotIcon("leggings"), slotIcon("axe"),
                            slotIcon("boots"), slotIcon("hoe"),
                            slotIcon("shovel"), slotIcon("spear"),
                            slotIcon("horse_armor"), slotIcon("nautilus_armor")
                    ),
                    List.of(slotIcon("ingot")),
                    properties
            ),
            new Item.Properties().rarity(Rarity.UNCOMMON)
    );

    private static Component templateText(String suffix, ChatFormatting color) {
        Component text = Component.translatable(Util.makeDescriptionId("item",
                Identifier.fromNamespaceAndPath(BetterBalance.MOD_ID, "smithing_template.oceanite_upgrade." + suffix)));
        return color == null ? text : text.copy().withStyle(color);
    }

    private static Identifier slotIcon(String name) {
        return Identifier.withDefaultNamespace("container/slot/" + name);
    }
}
