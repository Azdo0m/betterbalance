package net.azdo0m.betterbalance.item;

import net.azdo0m.betterbalance.BetterBalance;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.ToolMaterial;

import java.util.function.Function;

import static net.azdo0m.betterbalance.BetterBalance.MOD_ID;

public class ModOceanite {
    public static void registerOceanite() {
        BetterBalance.LOGGER.info("Registering Oceanite Items for " + MOD_ID);
    }

    // MATERIAL (valeurs = netherite vanilla)
    public static final TagKey<Item> OCEANITE_TOOL_MATERIALS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "oceanite_tool_materials"));

    public static final ToolMaterial OCEANITE = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, // niveau de minage
            2031,  // durabilité
            9.0F,  // vitesse de minage
            4.0F,  // bonus de dégâts
            15,    // enchantabilité
            OCEANITE_TOOL_MATERIALS // réparation
    );

    // WEAPONS
    public static final Item OCEANITE_SWORD = register("weapons-tools/oceanite_sword", Item::new,
            new Item.Properties().sword(OCEANITE, 3.0F, -2.4F));
    public static final Item OCEANITE_SPEAR = register("weapons-tools/oceanite_spear", Item::new,
            new Item.Properties().spear(OCEANITE, 1.15F, 1.2F, 0.4F, 2.5F, 7.0F, 5.5F, 5.1F, 8.75F, 4.6F));

    // TOOLS
    public static final Item OCEANITE_PICKAXE = register("weapons-tools/oceanite_pickaxe", Item::new,
            new Item.Properties().pickaxe(OCEANITE, 1.0F, -2.8F));
    public static final Item OCEANITE_AXE = register("weapons-tools/oceanite_axe",
            p -> new AxeItem(OCEANITE, 5.0F, -3.0F, p), new Item.Properties());
    public static final Item OCEANITE_SHOVEL = register("weapons-tools/oceanite_shovel",
            p -> new ShovelItem(OCEANITE, 1.5F, -3.0F, p), new Item.Properties());
    public static final Item OCEANITE_HOE = register("weapons-tools/oceanite_hoe",
            p -> new HoeItem(OCEANITE, -4.0F, 0.0F, p), new Item.Properties());

    // Creation
    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }
}
