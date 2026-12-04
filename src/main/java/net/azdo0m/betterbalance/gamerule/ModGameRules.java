package net.azdo0m.betterbalance.gamerule;

import net.azdo0m.betterbalance.BetterBalance;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;

// Regles de jeu du mod : /gamerule betterbalance:<nom> <valeur>
public class ModGameRules {
    public static void registerModGameRules() {
        BetterBalance.LOGGER.info("Registering Game Rules for " + BetterBalance.MOD_ID);
    }

    // Le bois de l'Overworld pose dans le Nether prend feu (NetherWoodBurnMixin)
    public static final GameRule<Boolean> NETHER_WOOD_BURNING = GameRuleBuilder.forBoolean(true)
            .category(GameRuleCategory.UPDATES)
            .buildAndRegister(Identifier.fromNamespaceAndPath(BetterBalance.MOD_ID, "nether_wood_burning"));
}
