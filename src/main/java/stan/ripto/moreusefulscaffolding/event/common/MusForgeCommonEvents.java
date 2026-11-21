package stan.ripto.moreusefulscaffolding.event.common;

import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;

@Mod.EventBusSubscriber(modid = MoreUsefulScaffolding.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MusForgeCommonEvents {
    @SubscribeEvent
    public static void onRightClick(PlayerInteractEvent.RightClickBlock event) {

    }
}
