package stan.ripto.moreusefulscaffolding.event.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.keybind.MusKeyMappings;

@Mod.EventBusSubscriber(
        modid = MoreUsefulScaffolding.MODID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class MusModClientEvents {
    @SubscribeEvent
    public static void onRegisterKeyMapping(RegisterKeyMappingsEvent event) {
        event.register(MusKeyMappings.MUS);
    }
}
