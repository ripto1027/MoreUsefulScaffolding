package stan.ripto.moreusefulscaffolding.items;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.MusResources;

public class MusItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MoreUsefulScaffolding.MODID);

    public static final RegistryObject<ScaffBlockItem> SCAFF = ITEMS.register(MusResources.ENHANCED_SCAFFOLDING.normal(), ScaffBlockItem::new);
    public static final RegistryObject<AnchorBlockItem> ANCHOR = ITEMS.register(MusResources.ANCHORED_SCAFFOLDING.normal(), AnchorBlockItem::new);

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
