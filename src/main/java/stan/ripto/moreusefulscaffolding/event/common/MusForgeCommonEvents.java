package stan.ripto.moreusefulscaffolding.event.common;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.cap.MusCapProvider;
import stan.ripto.moreusefulscaffolding.util.ScaffoldingTasks;

@Mod.EventBusSubscriber(modid = MoreUsefulScaffolding.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MusForgeCommonEvents {
    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            event.addCapability(
                    ResourceLocation.fromNamespaceAndPath(
                            MoreUsefulScaffolding.MODID,
                            "down_data"
                    ),
                    new MusCapProvider()
            );
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.side.isServer()) {
            ScaffoldingTasks.tick(event.player.getUUID());
        }
    }
}
