package com.thlion.vanilla_upgrade.utils;

import com.thlion.vanilla_upgrade.VanillaUpgradeMod;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import org.jetbrains.annotations.NotNull;

public class UpgradeGameRules {
    public static GameRule<@NotNull Boolean> ENDER_MAN_GRIEFING;
    public static GameRule<@NotNull Boolean> ENDER_DRAGON_GRIEFING;
    public static GameRule<@NotNull Boolean> ALLOW_ENTERING_END_USING_PORTALS;
    public static GameRule<@NotNull Boolean> ALLOW_EATING_WHEN_FULL;
    public static GameRule<@NotNull Boolean> BETTER_KEEP_INVENTORY;

    public static void register() {
        ENDER_MAN_GRIEFING = registerBoolean("enderman_griefing", GameRuleCategory.MOBS, true);
        ENDER_DRAGON_GRIEFING = registerBoolean("ender_dragon_griefing", GameRuleCategory.MOBS, true);

        ALLOW_ENTERING_END_USING_PORTALS = registerBoolean("allow_entering_end_using_portals", GameRuleCategory.MISC, true);
        ALLOW_EATING_WHEN_FULL = registerBoolean("allow_eating_when_full", GameRuleCategory.PLAYER, true);
        BETTER_KEEP_INVENTORY = registerBoolean("better_keep_inventory", GameRuleCategory.PLAYER, false);
    }

    @SuppressWarnings("SameParameterValue")
    private static @NotNull GameRule<@NotNull Boolean> registerBoolean(String identifier, GameRuleCategory category, boolean defaultValue) {
        return GameRuleBuilder.forBoolean(defaultValue)
            .category(category)
            .buildAndRegister(VanillaUpgradeMod.makeIdentifier(identifier));
    }
}
