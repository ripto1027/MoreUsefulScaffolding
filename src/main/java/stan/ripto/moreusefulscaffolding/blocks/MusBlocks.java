package stan.ripto.moreusefulscaffolding.blocks;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.MusResources;

public class MusBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MoreUsefulScaffolding.MODID);

    public static final RegistryObject<ScaffBlock> SCAFF = BLOCKS.register(MusResources.ENHANCED_SCAFFOLDING.normal(), ScaffBlock::new);
    public static final RegistryObject<AnchorBlock> ANCHOR = BLOCKS.register(MusResources.ANCHORED_SCAFFOLDING.normal(), AnchorBlock::new);

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
