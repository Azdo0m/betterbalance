package net.azdo0m.betterbalance.mixin.effects;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.azdo0m.betterbalance.effects.ModEquipment;
import net.minecraft.world.entity.animal.nautilus.Nautilus;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Armure de nautile en netherite : le nautile respire dans la lave comme dans l'eau.
@Mixin(Nautilus.class)
public abstract class NautilusLavaBreathingMixin {

    @ModifyExpressionValue(method = "handleAirSupply",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/nautilus/Nautilus;isInWater()Z"))
    private boolean betterbalance$breatheInLava(boolean inWater) {
        Nautilus self = (Nautilus) (Object) this;
        return inWater || (self.isInLava() && ModEquipment.wearsBody(self, Items.NETHERITE_NAUTILUS_ARMOR));
    }
}
