package sircow.macesplus.event;

import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;
import sircow.macesplus.Constants;
import sircow.macesplus.gamerule.ModGameRules;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class NeoForgeRegisterEventHandler {
    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(Registries.GAME_RULE, helper ->
                ModGameRules.getRules().forEach(helper::register)
        );
    }
}
