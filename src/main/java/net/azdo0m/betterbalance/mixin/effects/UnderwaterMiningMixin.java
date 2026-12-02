package net.azdo0m.betterbalance.mixin.effects;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.azdo0m.betterbalance.effects.ModEquipment;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Outils en Oceanite : pas de penalite de minage la tete sous l'eau (comme Affinite aquatique, sans cumul).
@Mixin(Player.class)
public abstract class UnderwaterMiningMixin {

    @WrapOperation(method = "getDestroySpeed",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;getValue()D"))
    private double betterbalance$oceaniteSubmergedSpeed(AttributeInstance instance, Operation<Double> original) {
        double value = original.call(instance);
        if (ModEquipment.holds((Player) (Object) this, ModEquipment.OCEANITE_TOOLS)) {
            return Math.max(value, 1.0D);
        }
        return value;
    }
}
