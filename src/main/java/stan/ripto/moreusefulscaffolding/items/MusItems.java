package stan.ripto.moreusefulscaffolding.items;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;

public class MusItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MoreUsefulScaffolding.MODID);

    @SuppressWarnings("unused")
    public static final RegistryObject<ScaffBlockItem> SCAFF = ITEMS.register("enhanced_scaffolding", ScaffBlockItem::new);

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
