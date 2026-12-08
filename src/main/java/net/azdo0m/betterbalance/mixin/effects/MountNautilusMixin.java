package net.azdo0m.betterbalance.mixin.effects;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.azdo0m.betterbalance.effects.ModEquipment;
import net.azdo0m.betterbalance.item.ModArmor;
import net.minecraft.core.particles.BubbleColumnUpParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.nautilus.AbstractNautilus;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Set;

// Armures de nautile en netherite (lave, ruee bouillante) et en Oceanite (charge, regeneration, vitesse).
@Mixin(AbstractNautilus.class)
public abstract class MountNautilusMixin {

    // Oceanite
    @Unique private static final int VANILLA_DASH_COOLDOWN = 40;          // ticks
    @Unique private static final int VANILLA_DASH_END = 35;               // la ruee dure 40 - 35 = 5 ticks
    @Unique private static final int OCEANITE_DASH_COOLDOWN = 24;         // -40 %
    @Unique private static final float OCEANITE_DASH_MULTIPLIER = 1.3F;   // ruee 30 % plus puissante
    @Unique private static final float OCEANITE_SWIM_MULTIPLIER = 1.2F;   // +20 % de vitesse dans l'eau
    @Unique private static final int OCEANITE_REGEN_INTERVAL = 50;        // 1 PV / 2,5 s dans l'eau (= Regeneration I)
    // Netherite : ruee bouillante
    @Unique private static final float BOILING_DASH_DAMAGE = 4.0F;
    @Unique private static final double BOILING_DASH_PUSH = 0.6D;

    @Unique private final Set<Integer> betterbalance$boilingDashHits = new HashSet<>();

    @Unique
    private AbstractNautilus betterbalance$self() {
        return (AbstractNautilus) (Object) this;
    }

    @Unique
    private boolean betterbalance$oceanite() {
        return ModEquipment.wearsBody(betterbalance$self(), ModArmor.OCEANITE_NAUTILUS_ARMOR);
    }

    @Unique
    private boolean betterbalance$netherite() {
        return ModEquipment.wearsBody(betterbalance$self(), Items.NETHERITE_NAUTILUS_ARMOR);
    }

    // Netherite : la lave compte comme de l'eau (vitesse montee et ruee)
    @ModifyExpressionValue(method = {"getRiddenSpeed", "executeRidersJump"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/nautilus/AbstractNautilus;isInWater()Z"))
    private boolean betterbalance$lavaIsWater(boolean inWater) {
        return inWater || (betterbalance$self().isInLava() && betterbalance$netherite());
    }

    // Oceanite : vitesse de nage
    @ModifyReturnValue(method = "getRiddenSpeed", at = @At("RETURN"))
    private float betterbalance$oceaniteSwimSpeed(float speed) {
        return betterbalance$self().isInWater() && betterbalance$oceanite() ? speed * OCEANITE_SWIM_MULTIPLIER : speed;
    }

    // Oceanite : ruee plus puissante (dans l'eau comme hors de l'eau)
    @ModifyExpressionValue(method = "executeRidersJump", at = {
            @At(value = "CONSTANT", args = "floatValue=1.2"),
            @At(value = "CONSTANT", args = "floatValue=0.5")})
    private float betterbalance$oceaniteDashMomentum(float momentum) {
        return betterbalance$oceanite() ? momentum * OCEANITE_DASH_MULTIPLIER : momentum;
    }

    // Oceanite : recharge de la ruee plus courte
    @ModifyExpressionValue(method = {"executeRidersJump", "onSyncedDataUpdated"},
            at = @At(value = "CONSTANT", args = "intValue=" + VANILLA_DASH_COOLDOWN))
    private int betterbalance$oceaniteDashCooldown(int cooldown) {
        return betterbalance$oceanite() ? OCEANITE_DASH_COOLDOWN : cooldown;
    }

    // La ruee garde sa duree (5 ticks) malgre la recharge raccourcie
    @ModifyExpressionValue(method = "tick", at = @At(value = "CONSTANT", args = "intValue=" + VANILLA_DASH_END))
    private int betterbalance$oceaniteDashEnd(int end) {
        return betterbalance$oceanite() ? OCEANITE_DASH_COOLDOWN - (VANILLA_DASH_COOLDOWN - VANILLA_DASH_END) : end;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void betterbalance$mountArmorTick(CallbackInfo ci) {
        AbstractNautilus self = betterbalance$self();
        if (!(self.level() instanceof ServerLevel level)) return;

        // Oceanite : regeneration dans l'eau
        if (self.isInWater() && self.tickCount % OCEANITE_REGEN_INTERVAL == 0
                && self.getHealth() < self.getMaxHealth() && betterbalance$oceanite()) {
            self.heal(1.0F);
        }

        // Netherite : ruee bouillante, chaque cible n'est touchee qu'une fois par ruee
        if (!self.isDashing() || !betterbalance$netherite()) {
            betterbalance$boilingDashHits.clear();
            return;
        }
        LivingEntity rider = self.getControllingPassenger();
        DamageSource source = rider instanceof Player player
                ? level.damageSources().playerAttack(player) : level.damageSources().mobAttack(self);
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, self.getBoundingBox().inflate(1.0D),
                target -> target != self && target.isAlive() && !self.hasPassenger(target)
                        && (rider == null || !(target.isAlliedTo(rider) || rider.isAlliedTo(target))))) {
            if (!betterbalance$boilingDashHits.add(target.getId())) continue;
            Vec3 away = target.position().subtract(self.position()).normalize();
            target.push(away.x * BOILING_DASH_PUSH, 0.3D, away.z * BOILING_DASH_PUSH);
            target.hurtServer(level, source, BOILING_DASH_DAMAGE);
            level.sendParticles(BubbleColumnUpParticleOptions.HALF_POP, target.getX(), target.getY() + target.getBbHeight() / 2, target.getZ(),
                    20, 0.4D, 0.4D, 0.4D, 0.1D);
            level.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.LAVA_EXTINGUISH, SoundSource.NEUTRAL, 0.8F, 1.2F);
        }
    }
}
