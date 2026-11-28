package stan.ripto.moreusefulscaffolding.datagen.server.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;

import java.util.concurrent.CompletableFuture;

public class MusBlockTagsProvider extends BlockTagsProvider {
    public MusBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MoreUsefulScaffolding.MODID, existingFileHelper);
    }

    @SuppressWarnings("NullableProblems")
    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.CLIMBABLE).add(MusBlocks.SCAFF.get());
        tag(BlockTags.WITHER_IMMUNE).add(
                MusBlocks.SCAFF.get(),
                MusBlocks.ANCHOR.get()
        );
    }
}
