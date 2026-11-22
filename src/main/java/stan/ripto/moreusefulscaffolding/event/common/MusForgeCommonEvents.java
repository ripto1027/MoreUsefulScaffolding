package stan.ripto.moreusefulscaffolding.event.common;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.cap.MusCapProvider;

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
}
