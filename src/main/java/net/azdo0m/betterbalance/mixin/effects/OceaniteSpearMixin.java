package net.azdo0m.betterbalance.mixin.effects;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.azdo0m.betterbalance.item.ModOceanite;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.KineticWeapon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Lance en Oceanite sous l'eau : la charge dure 2x plus longtemps et demande 2x moins de vitesse.
@Mixin(KineticWeapon.class)
public abstract class OceaniteSpearMixin {

    @WrapOperation(method = "damageEntities",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/component/KineticWeapon$Condition;test(IDDD)Z"))
    private boolean betterbalance$underwaterCharge(KineticWeapon.Condition condition, int ticks, double speed, double relativeSpeed,
                                                   double scale, Operation<Boolean> original,
                                                   @Local(argsOnly = true) ItemStack stack,
                                                   @Local(argsOnly = true) LivingEntity attacker) {
        if (stack.is(ModOceanite.OCEANITE_SPEAR) && attacker.isInWater()) {
            return original.call(condition, ticks / 2, speed, relativeSpeed, scale * 0.5D);
        }
        return original.call(condition, ticks, speed, relativeSpeed, scale);
    }
}
