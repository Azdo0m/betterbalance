package net.azdo0m.betterbalance.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.azdo0m.betterbalance.item.ModItems;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.BeaconScreen;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Ecran de balise : le lingot de netherite est remplace par Oceanite (au-dessus) + Netherite (en dessous).
// Le reste du fond est dessine par le vanilla.
@Mixin(BeaconScreen.class)
public abstract class BeaconScreenMixin {

    @WrapOperation(method = "extractBackground",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;item(Lnet/minecraft/world/item/ItemStack;II)V"))
    private void betterbalance$addOceaniteIcon(GuiGraphicsExtractor graphics, ItemStack stack, int x, int y, Operation<Void> original) {
        if (stack.is(Items.NETHERITE_INGOT)) {
            original.call(graphics, new ItemStack(ModItems.OCEANITE_INGOT), x - 3, y - 6);
            original.call(graphics, stack, x - 3, y + 6);
            return;
        }
        original.call(graphics, stack, x, y);
    }
}
