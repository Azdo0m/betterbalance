package net.azdo0m.betterbalance.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.azdo0m.betterbalance.effects.ModEquipment;
import net.minecraft.client.renderer.fog.environment.LavaFogEnvironment;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Armure complete en netherite : brouillard de lave reduit, comme avec Resistance au feu.
@Mixin(LavaFogEnvironment.class)
public abstract class LavaFogMixin {

    @ModifyExpressionValue(method = "setupFog",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean betterbalance$netheriteClearLava(boolean hasFireResistance, @com.llamalad7.mixinextras.sugar.Local(argsOnly = true) net.minecraft.client.Camera camera) {
        return hasFireResistance || (camera.entity() instanceof LivingEntity living && ModEquipment.hasFullNetherite(living));
    }
}
