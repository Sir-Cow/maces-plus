package sircow.macesplus.gamerule;

import net.minecraft.world.level.GameRules;
import sircow.macesplus.mixin.GameRulesAccessor;
import sircow.macesplus.mixin.GameRulesBooleanValueAccessor;

public final class ModGameRules {
    public static final GameRules.Key<GameRules.BooleanValue> MACE_PLAYER_KNOCKBACK = defineBoolean("macesplus.mace_player_knockback", GameRules.Category.PLAYER, false);

    private ModGameRules() {}

    public static void init() {}

    private static GameRules.Key<GameRules.BooleanValue> defineBoolean(String name, GameRules.Category category, boolean defaultValue) {
        return GameRulesAccessor.callRegister(name, category, GameRulesBooleanValueAccessor.invokeCreate(defaultValue));
    }
}
