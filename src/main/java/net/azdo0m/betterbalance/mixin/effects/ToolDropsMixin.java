package net.azdo0m.betterbalance.mixin.effects;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.azdo0m.betterbalance.effects.ModEquipment;
import net.azdo0m.betterbalance.item.ModOceanite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

// Transforme les drops selon l'outil :
// - outils en netherite : fusion automatique (Fortune s'applique, pas d'XP, desactive par Toucher de soie)
// - pelle en Oceanite : poudre de beton -> beton, tout bloc de terre -> boue
@Mixin(Block.class)
public abstract class ToolDropsMixin {

    @ModifyReturnValue(
            method = "getDrops(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemInstance;)Ljava/util/List;",
            at = @At("RETURN"))
    private static List<ItemStack> betterbalance$transformDrops(List<ItemStack> drops, BlockState state, ServerLevel level,
                                                                BlockPos pos, @Nullable BlockEntity blockEntity,
                                                                @Nullable Entity entity, ItemInstance toolInstance) {
        if (drops.isEmpty() || !(toolInstance instanceof ItemStack tool) || tool.isEmpty()) return drops;

        boolean netherite = ModEquipment.is(tool, ModEquipment.NETHERITE_SMELTING_TOOLS);
        boolean oceaniteShovel = tool.is(ModOceanite.OCEANITE_SHOVEL);
        if (!netherite && !oceaniteShovel) return drops;
        if (betterbalance$hasSilkTouch(level, tool)) return drops;

        if (netherite) {
            // Seulement les blocs que cet outil doit casser (+ cultures pour la houe)
            boolean rightTool = tool.isCorrectToolForDrops(state)
                    || (tool.is(Items.NETHERITE_HOE) && state.is(BlockTags.CROPS));
            if (!rightTool) return drops;
            List<ItemStack> result = new ArrayList<>(drops.size());
            for (ItemStack drop : drops) {
                ItemStack smelted = betterbalance$smelt(level, drop);
                // Si cuire le drop redonne juste le bloc mine (pierre -> pierre taillee -> pierre),
                // on cuit le bloc lui-meme (pierre -> pierre lisse)
                if (smelted.is(state.getBlock().asItem())) {
                    ItemStack blockSmelted = betterbalance$smelt(level, smelted);
                    if (blockSmelted != smelted) smelted = blockSmelted;
                }
                result.add(smelted);
            }
            return result;
        }

        List<ItemStack> result = new ArrayList<>(drops.size());
        for (ItemStack drop : drops) result.add(betterbalance$wash(drop));
        return result;
    }

    @Unique
    private static boolean betterbalance$hasSilkTouch(ServerLevel level, ItemStack tool) {
        var silkTouch = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);
        return EnchantmentHelper.getItemEnchantmentLevel(silkTouch, tool) > 0;
    }

    @Unique
    private static ItemStack betterbalance$smelt(ServerLevel level, ItemStack drop) {
        SingleRecipeInput input = new SingleRecipeInput(drop);
        return level.recipeAccess().getRecipeFor(RecipeType.SMELTING, input, level)
                .map(recipe -> {
                    ItemStack smelted = recipe.value().assemble(input);
                    if (smelted.isEmpty()) return drop;
                    // Un resultat par objet droppe : Fortune multiplie donc les lingots
                    return smelted.copyWithCount(Math.min(smelted.getCount() * drop.getCount(), smelted.getMaxStackSize()));
                })
                .orElse(drop);
    }

    @Unique
    private static ItemStack betterbalance$wash(ItemStack drop) {
        // Herbe, chemin, terre labouree, podzol, mycelium... lachent de la terre
        if (drop.is(Items.DIRT) || drop.is(Items.COARSE_DIRT) || drop.is(Items.ROOTED_DIRT)) {
            return new ItemStack(Items.MUD, drop.getCount());
        }

        Identifier id = BuiltInRegistries.ITEM.getKey(drop.getItem());
        if (id.getPath().endsWith("_concrete_powder")) {
            Identifier concreteId = id.withPath(id.getPath().replace("_concrete_powder", "_concrete"));
            Item concrete = BuiltInRegistries.ITEM.getValue(concreteId);
            if (concrete != Items.AIR) return new ItemStack(concrete, drop.getCount());
        }
        return drop;
    }
}
