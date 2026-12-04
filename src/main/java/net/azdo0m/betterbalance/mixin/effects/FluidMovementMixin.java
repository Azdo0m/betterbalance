package net.azdo0m.betterbalance.mixin.effects;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.azdo0m.betterbalance.effects.ModEquipment;
import net.azdo0m.betterbalance.item.ModOceanite;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class FluidMovementMixin {

    @Unique private static final double OCEANITE_SPEAR_THRUST = 0.035D;

    // Armure complete en netherite (ou armure de monture en netherite) : dans la lave, physique de l'eau
    @ModifyExpressionValue(method = "travelInFluid",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isInWater()Z"))
    private boolean betterbalance$swimInLava(boolean inWater) {
        LivingEntity self = (LivingEntity) (Object) this;
        return inWater || (self.isInLava() && ModEquipment.hasNetheriteFireProtection(self));
    }

    // Lance en Oceanite : propulsion vers l'avant pendant la charge sous l'eau
    @Inject(method = "travelInWater", at = @At("TAIL"))
    private void betterbalance$oceaniteSpearThrust(Vec3 input, double gravity, boolean falling, double y, CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self.isUsingItem() && self.getUseItem().is(ModOceanite.OCEANITE_SPEAR) && self.isInWater()) {
            self.setDeltaMovement(self.getDeltaMovement().add(self.getLookAngle().scale(OCEANITE_SPEAR_THRUST)));
        }
    }
}
