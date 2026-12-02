package net.azdo0m.betterbalance.effects;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

// Effets d'equipement geres hors mixins.
public final class ModEquipmentEffects {
    private ModEquipmentEffects() {}

    private static final int CHECK_INTERVAL = 20; // 1 s
    private static final int CONDUIT_DURATION = 60; // > intervalle pour ne pas clignoter

    public static void registerModEquipmentEffects() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> VirtualEnchantments.setServerRegistries(server.registryAccess()));
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> VirtualEnchantments.setServerRegistries(null));

        // Armure complete en Oceanite : Puissance de conduit dans l'eau
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % CHECK_INTERVAL != 0) return;
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (player.isInWater() && ModEquipment.hasFullOceanite(player)) {
                    player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, CONDUIT_DURATION, 0, true, false, true));
                }
            }
        });
    }
}
