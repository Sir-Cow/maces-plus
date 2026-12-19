package sircow.macesplus;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import sircow.macesplus.gamerule.ModGameRules;

public class FabricMacesPlus implements ModInitializer {
    @Override
    public void onInitialize() {
        CommonClass.init();
        ModGameRules.getRules().forEach((id, rule) -> Registry.register(BuiltInRegistries.GAME_RULE, id, rule));
    }
}
