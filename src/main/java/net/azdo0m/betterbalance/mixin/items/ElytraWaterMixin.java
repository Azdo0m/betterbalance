package net.azdo0m.betterbalance.mixin.items;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Elytres mouillees (eau ou pluie) : recharge de 30 s pendant laquelle on ne peut pas planer.
@Mixin(Player.class)
public abstract class ElytraWaterMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void betterbalance$disableElytraInWater(CallbackInfo ci) {
        Player player = (Player) (Object) this;

        if (!player.level().isClientSide()) {
            if (player.isInWater() || player.level().isRainingAt(player.blockPosition())) {
                ItemStack chestStack = player.getItemBySlot(EquipmentSlot.CHEST);
                if (chestStack.is(Items.ELYTRA)) {
                    player.getCooldowns().addCooldown(chestStack, 600); // 30s
                    if (player.isFallFlying()) {
                        player.stopFallFlying();
                    }
                }
            }
        }
    }

    // La recharge d'un objet ne bloque que son utilisation : on l'applique aussi au vol plane.
    // Les recharges sont synchronisees au client, donc le blocage marche des deux cotes.
    @ModifyReturnValue(method = "canGlide", at = @At("RETURN"))
    private boolean betterbalance$noGlideOnCooldown(boolean canGlide) {
        if (!canGlide) return false;
        Player player = (Player) (Object) this;
        ItemStack chestStack = player.getItemBySlot(EquipmentSlot.CHEST);
        return !(chestStack.is(Items.ELYTRA) && player.getCooldowns().isOnCooldown(chestStack));
    }
}
