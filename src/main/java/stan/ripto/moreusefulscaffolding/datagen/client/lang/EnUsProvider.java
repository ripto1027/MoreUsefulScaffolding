package stan.ripto.moreusefulscaffolding.datagen.client.lang;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;

public class EnUsProvider extends LanguageProvider {
    public EnUsProvider(PackOutput output) {
        super(output, MoreUsefulScaffolding.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addBlock(MusBlocks.SCAFF, "Enhanced Scaffolding");
        add("creativetabs.moreusefulscaffolding.name", "More Useful Scaffolding");
        add("key.moreusefulscaffolding.name", "Remove Enhanced Scaffolding");
        add("key.moreusefulscaffolding.category", "More Useful Scaffolding");
    }
}
