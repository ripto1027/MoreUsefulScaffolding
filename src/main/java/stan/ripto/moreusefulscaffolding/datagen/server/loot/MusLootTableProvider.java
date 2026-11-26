package stan.ripto.moreusefulscaffolding.datagen.server.loot;

import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.registries.RegistryObject;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;

import java.util.List;
import java.util.Set;

public class MusLootTableProvider {
    public static LootTableProvider create(PackOutput output) {
        return new LootTableProvider(output, Set.of(), List.of(new LootTableProvider.SubProviderEntry(MusSubProvider::new, LootContextParamSets.BLOCK)));
    }

    public static class MusSubProvider extends BlockLootSubProvider {
        public MusSubProvider() {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags());
        }

        @Override
        protected void generate() {
            dropSelf(MusBlocks.SCAFF.get());
            dropSelf(MusBlocks.ANCHOR.get());
        }

        @SuppressWarnings("NullableProblems")
        @Override
        protected Iterable<Block> getKnownBlocks() {
            return MusBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
        }
    }
}
