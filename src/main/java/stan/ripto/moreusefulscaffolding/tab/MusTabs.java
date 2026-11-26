package stan.ripto.moreusefulscaffolding.tab;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.items.MusItems;

public class MusTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MoreUsefulScaffolding.MODID);

    public static void register(IEventBus bus) {
        TABS.register(
                MoreUsefulScaffolding.MODID,
                () -> CreativeModeTab.builder()
                        .title(Component.translatable("creativetabs.moreusefulscaffolding.name"))
                        .icon(() -> new ItemStack(MusItems.SCAFF.get()))
                        .displayItems((param, output) -> {
                            output.accept(MusItems.SCAFF.get());
                            output.accept(MusItems.ANCHOR.get());
                        })
                        .build()
        );

        TABS.register(bus);
    }
}
