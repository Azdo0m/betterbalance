package net.azdo0m.betterbalance.mixin.effects;

import net.azdo0m.betterbalance.effects.ModEquipment;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class EquipmentDamageMixin {

    @Unique private static final float NETHERITE_LAVA_MULTIPLIER = 0.25F;    // lave -75 %
    @Unique private static final float OCEANITE_WET_MULTIPLIER = 1.20F;      // +20 % si l'attaquant est mouille
    @Unique private static final int OCEANITE_SLOWNESS_TICKS = 40;           // 2 s

    // Armure complete en netherite (ou armure de monture en netherite) : immunite aux flammes
    @Inject(method = "hurtServer", at = @At("HEAD"), cancellable = true)
    private void betterbalance$netheriteFireImmunity(ServerLevel level, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if ((source.is(DamageTypes.IN_FIRE) || source.is(DamageTypes.ON_FIRE)
                || source.is(DamageTypes.CAMPFIRE) || source.is(DamageTypes.HOT_FLOOR))
                && ModEquipment.hasNetheriteFireProtection((LivingEntity) (Object) this)) {
            cir.setReturnValue(false);
        }
    }

    @ModifyVariable(method = "hurtServer", at = @At("HEAD"), argsOnly = true)
    private float betterbalance$modifyDamage(float amount, ServerLevel level, DamageSource source) {
        // Armure complete en netherite (ou armure de monture en netherite) : lave fortement reduite
        if (source.is(DamageTypes.LAVA) && ModEquipment.hasNetheriteFireProtection((LivingEntity) (Object) this)) {
            amount *= NETHERITE_LAVA_MULTIPLIER;
        }
        // Epee / hache en Oceanite : bonus si l'attaquant est sous la pluie ou dans l'eau
        LivingEntity attacker = betterbalance$oceaniteMeleeAttacker(source);
        if (attacker != null && attacker.isInWaterOrRain()) {
            amount *= OCEANITE_WET_MULTIPLIER;
        }
        return amount;
    }

    // Epee / hache en Oceanite : la cible est ralentie et eteinte
    @Inject(method = "hurtServer", at = @At("RETURN"))
    private void betterbalance$oceaniteDrench(ServerLevel level, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue() || betterbalance$oceaniteMeleeAttacker(source) == null) return;
        LivingEntity self = (LivingEntity) (Object) this;
        self.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, OCEANITE_SLOWNESS_TICKS, 0));
        self.clearFire();
    }

    @Unique
    private static LivingEntity betterbalance$oceaniteMeleeAttacker(DamageSource source) {
        // Coup direct au corps a corps (pas de projectile)
        if (source.getEntity() instanceof LivingEntity attacker && source.getDirectEntity() == attacker
                && ModEquipment.holds(attacker, ModEquipment.OCEANITE_MELEE)) {
            return attacker;
        }
        return null;
    }
}
