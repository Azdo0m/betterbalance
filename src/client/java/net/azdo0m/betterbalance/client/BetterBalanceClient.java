package net.azdo0m.betterbalance.client;

import net.fabricmc.api.ClientModInitializer;

public class BetterBalanceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EquipmentTooltips.register();
    }
}
