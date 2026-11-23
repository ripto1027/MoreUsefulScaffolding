package stan.ripto.moreusefulscaffolding.datagen.client.lang;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;

public class JaJpProvider extends LanguageProvider {
    public JaJpProvider(PackOutput output) {
        super(output, MoreUsefulScaffolding.MODID, "ja_jp");
    }

    @Override
    protected void addTranslations() {
        addBlock(MusBlocks.SCAFF, "強化足場");
        add("creativetabs.moreusefulscaffolding.name", "More Useful Scaffolding");
        add("key.moreusefulscaffolding.name", "強化足場を壊す");
        add("key.moreusefulscaffolding.category", "More Useful Scaffolding");
    }
}
