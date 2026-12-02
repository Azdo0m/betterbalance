package net.azdo0m.betterbalance.loot;

import net.azdo0m.betterbalance.item.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.advancements.criterion.FluidPredicate;
import net.minecraft.advancements.criterion.LocationPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.Map;

// Ajoute des pools aux coffres vanilla sans remplacer leurs loot tables.
public class ModLootTableModifiers {

    /**
     * Chance d'obtenir un modele d'amelioration en Oceanite par coffre.
     * underwater = coffre dans l'eau (waterlogged), surface = coffre hors de l'eau (epave echouee, etc.).
     */
    private record Chance(float underwater, float surface) {}

    private static final Map<ResourceKey<LootTable>, Chance> OCEANITE_TEMPLATE_CHANCES = Map.of(
            BuiltInLootTables.BURIED_TREASURE,       new Chance(0.50F, 0.50F), // tresor : toujours probable
            BuiltInLootTables.SHIPWRECK_TREASURE,    new Chance(0.35F, 0.05F),
            BuiltInLootTables.UNDERWATER_RUIN_BIG,   new Chance(0.25F, 0.05F),
            BuiltInLootTables.SHIPWRECK_MAP,         new Chance(0.20F, 0.03F),
            BuiltInLootTables.SHIPWRECK_SUPPLY,      new Chance(0.15F, 0.02F),
            BuiltInLootTables.UNDERWATER_RUIN_SMALL, new Chance(0.15F, 0.03F)
    );

    public static void registerModLootTableModifiers() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            // Ne pas toucher aux tables remplacees par un datapack
            if (!source.isBuiltin()) return;

            Chance chance = OCEANITE_TEMPLATE_CHANCES.get(key);
            if (chance == null) return;

            // Vrai si le coffre est dans l'eau
            LootItemCondition.Builder inWater = LocationCheck.checkLocation(LocationPredicate.Builder.location()
                    .setFluid(FluidPredicate.Builder.fluid()
                            .of(registries.lookupOrThrow(Registries.FLUID).getOrThrow(FluidTags.WATER))));

            tableBuilder.withPool(templatePool(chance.underwater()).when(inWater));
            tableBuilder.withPool(templatePool(chance.surface()).when(inWater.invert()));
        });
    }

    private static LootPool.Builder templatePool(float chance) {
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .when(LootItemRandomChanceCondition.randomChance(chance))
                .add(LootItem.lootTableItem(ModItems.OCEANITE_UPGRADE_SMITHING_TEMPLATE));
    }
}
