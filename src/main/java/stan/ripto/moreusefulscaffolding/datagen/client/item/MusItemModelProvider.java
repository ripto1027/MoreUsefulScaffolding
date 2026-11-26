package stan.ripto.moreusefulscaffolding.datagen.client.item;

import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.MusResources;

public class MusItemModelProvider extends ItemModelProvider {
    public MusItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MoreUsefulScaffolding.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        withExistingParent(MusResources.ENHANCED_SCAFFOLDING.normal(), modLoc("block/" + MusResources.ENHANCED_SCAFFOLDING.normal()));
        withExistingParent(MusResources.ANCHOR_SCAFFOLDING.normal(), modLoc("block/" + MusResources.ANCHOR_SCAFFOLDING.normal()));
    }
}
