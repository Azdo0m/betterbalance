package net.azdo0m.betterbalance.mixin.effects;

import net.azdo0m.betterbalance.BetterBalance;
import net.azdo0m.betterbalance.effects.ModEquipment;
import net.azdo0m.betterbalance.item.ModArmor;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Bonus de vitesse des armures de cheval selon l'environnement :
// - netherite : dans le desert et les badlands (en plus de Vitesse des ames, geree par VirtualEnchantments) ;
// - Oceanite : sous la pluie et dans les marais / mangroves.
@Mixin(AbstractHorse.class)
public abstract class MountHorseMixin {

    @Unique private static final int CHECK_INTERVAL = 20; // 1 s
    @Unique private static final double SPEED_BONUS = 0.20D; // +20 % (doit correspondre a EquipmentTooltips)
    @Unique private static final Identifier NETHERITE_SPEED_ID = Identifier.fromNamespaceAndPath(BetterBalance.MOD_ID, "netherite_horse_desert_speed");
    @Unique private static final Identifier OCEANITE_SPEED_ID = Identifier.fromNamespaceAndPath(BetterBalance.MOD_ID, "oceanite_horse_wet_speed");

    @Inject(method = "tick", at = @At("TAIL"))
    private void betterbalance$mountArmorSpeed(CallbackInfo ci) {
        AbstractHorse self = (AbstractHorse) (Object) this;
        if (!(self.level() instanceof ServerLevel level) || self.tickCount % CHECK_INTERVAL != 0) return;
        AttributeInstance speed = self.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed == null) return;

        boolean netherite = false;
        boolean oceanite = false;
        if (ModEquipment.wearsBody(self, Items.NETHERITE_HORSE_ARMOR)) {
            Holder<Biome> biome = level.getBiome(self.blockPosition());
            netherite = biome.is(Biomes.DESERT) || biome.is(BiomeTags.IS_BADLANDS);
        } else if (ModEquipment.wearsBody(self, ModArmor.OCEANITE_HORSE_ARMOR)) {
            Holder<Biome> biome = level.getBiome(self.blockPosition());
            oceanite = self.isInWaterOrRain() && !self.isInWater() // pluie (l'eau est geree par Agilite aquatique)
                    || biome.is(Biomes.SWAMP) || biome.is(Biomes.MANGROVE_SWAMP);
        }
        betterbalance$toggle(speed, NETHERITE_SPEED_ID, netherite);
        betterbalance$toggle(speed, OCEANITE_SPEED_ID, oceanite);
    }

    @Unique
    private static void betterbalance$toggle(AttributeInstance speed, Identifier id, boolean active) {
        if (active && !speed.hasModifier(id)) {
            speed.addTransientModifier(new AttributeModifier(id, SPEED_BONUS, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        } else if (!active && speed.hasModifier(id)) {
            speed.removeModifier(id);
        }
    }
}
