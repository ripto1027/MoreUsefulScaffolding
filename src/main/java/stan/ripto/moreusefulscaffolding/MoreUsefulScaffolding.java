package stan.ripto.moreusefulscaffolding;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;
import stan.ripto.moreusefulscaffolding.items.MusItems;
import stan.ripto.moreusefulscaffolding.tab.MusTabs;

@Mod(MoreUsefulScaffolding.MODID)
public class MoreUsefulScaffolding {
    public static final String MODID = "moreusefulscaffolding";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MoreUsefulScaffolding(FMLJavaModLoadingContext context) {
        LOGGER.info("Loading MoreUsefulScaffolding");
        IEventBus modBus = context.getModEventBus();
        MusBlocks.register(modBus);
        MusItems.register(modBus);
        MusTabs.register(modBus);
    }
}
