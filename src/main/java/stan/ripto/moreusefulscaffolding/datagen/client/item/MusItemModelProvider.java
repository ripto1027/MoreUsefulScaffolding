package stan.ripto.moreusefulscaffolding.datagen.client.item;

import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;

public class MusItemModelProvider extends ItemModelProvider {
    public MusItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MoreUsefulScaffolding.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        withExistingParent("enhanced_scaffolding", modLoc("block/enhanced_scaffolding"));
    }
}
