package net.azdo0m.betterbalance.mixin.effects;

import net.azdo0m.betterbalance.item.ModOceanite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Houe en Oceanite : la terre labouree est directement hydratee (elle s'asseche ensuite normalement).
@Mixin(HoeItem.class)
public abstract class OceaniteHoeMixin {

    @Inject(method = "useOn", at = @At("RETURN"))
    private void betterbalance$hydrateFarmland(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        Level level = context.getLevel();
        if (level.isClientSide() || !cir.getReturnValue().consumesAction()) return;
        if (!context.getItemInHand().is(ModOceanite.OCEANITE_HOE)) return;

        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof FarmBlock) {
            level.setBlock(pos, state.setValue(FarmBlock.MOISTURE, FarmBlock.MAX_MOISTURE), 2);
        }
    }
}
