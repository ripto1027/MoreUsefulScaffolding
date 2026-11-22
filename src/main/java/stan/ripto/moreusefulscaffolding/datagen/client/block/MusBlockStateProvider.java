package stan.ripto.moreusefulscaffolding.datagen.client.block;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;

public class MusBlockStateProvider extends BlockStateProvider {
    public MusBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MoreUsefulScaffolding.MODID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ModelFile stable = models()
                .withExistingParent("enhanced_scaffolding", ResourceLocation.parse("minecraft:block/scaffolding_stable"))
                .renderType("cutout")
                .texture("particle", ResourceLocation.parse("minecraft:block/scaffolding_top"))
                .texture("top", ResourceLocation.parse("minecraft:block/scaffolding_top"))
                .texture("side", ResourceLocation.parse("minecraft:block/scaffolding_side"))
                .texture("bottom", ResourceLocation.parse("minecraft:block/scaffolding_bottom"));

        ModelFile unstable = models()
                .withExistingParent("enhanced_scaffolding_unstable",  ResourceLocation.parse("minecraft:block/scaffolding_unstable"))
                .renderType("cutout")
                .texture("particle", ResourceLocation.parse("minecraft:block/scaffolding_top"))
                .texture("top", ResourceLocation.parse("minecraft:block/scaffolding_top"))
                .texture("side", ResourceLocation.parse("minecraft:block/scaffolding_side"))
                .texture("bottom", ResourceLocation.parse("minecraft:block/scaffolding_bottom"));

        getVariantBuilder(MusBlocks.SCAFF.get()).forAllStates(state ->
            ConfiguredModel.builder()
                    .modelFile(state.getValue(BlockStateProperties.BOTTOM) ? unstable : stable)
                    .build()
        );
    }
}
