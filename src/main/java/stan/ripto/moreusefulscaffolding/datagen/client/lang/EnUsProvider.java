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
        addBlock(MusBlocks.ANCHOR, "Anchored Scaffolding");
        add("creativetabs.moreusefulscaffolding.name", "More Useful Scaffolding");
        add("key.moreusefulscaffolding.name", "Remove the scaffolding block added by this mod");
        add("key.moreusefulscaffolding.category", "More Useful Scaffolding");
    }
}
