package net.azdo0m.betterbalance;

import net.azdo0m.betterbalance.effects.EquipmentTooltips;
import net.fabricmc.api.ClientModInitializer;

public class BetterBalanceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EquipmentTooltips.register();
    }
}
