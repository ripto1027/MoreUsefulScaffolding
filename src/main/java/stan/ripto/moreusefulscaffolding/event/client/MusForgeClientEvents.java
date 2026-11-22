package stan.ripto.moreusefulscaffolding.event.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.keybind.MusKeyMappings;
import stan.ripto.moreusefulscaffolding.network.DownTogglePacket;
import stan.ripto.moreusefulscaffolding.network.MusNetworks;

@Mod.EventBusSubscriber(
        modid = MoreUsefulScaffolding.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = Dist.CLIENT
)
public class MusForgeClientEvents {
    private static boolean down = false;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        boolean current = MusKeyMappings.MUS.isDown();
        if (down != current) {
            down = current;
            MusNetworks.CHANNEL.sendToServer(new DownTogglePacket(down));
        }
    }
}
