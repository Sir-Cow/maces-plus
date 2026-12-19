package sircow.macesplus.event;

import net.minecraft.core.registries.Registries;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;
import sircow.macesplus.Constants;
import sircow.macesplus.gamerule.ModGameRules;

@Mod.EventBusSubscriber(modid = Constants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ForgeRegisterEventHandler {
    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(Registries.GAME_RULE, helper ->
                ModGameRules.getRules().forEach(helper::register)
        );
    }
}
