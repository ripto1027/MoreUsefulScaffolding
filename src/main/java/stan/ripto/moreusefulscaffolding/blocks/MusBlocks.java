package stan.ripto.moreusefulscaffolding.blocks;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;

public class MusBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MoreUsefulScaffolding.MODID);

    public static final RegistryObject<ScaffBlock> SCAFF = BLOCKS.register("enhanced_scaffolding", ScaffBlock::new);

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
