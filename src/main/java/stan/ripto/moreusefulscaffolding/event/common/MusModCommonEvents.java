package stan.ripto.moreusefulscaffolding.event.common;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.datagen.client.block.MusBlockStateProvider;
import stan.ripto.moreusefulscaffolding.datagen.client.item.MusItemModelProvider;
import stan.ripto.moreusefulscaffolding.datagen.client.lang.EnUsProvider;
import stan.ripto.moreusefulscaffolding.datagen.client.lang.JaJpProvider;
import stan.ripto.moreusefulscaffolding.datagen.server.loot.MusLootTableProvider;
import stan.ripto.moreusefulscaffolding.datagen.server.recipe.MusRecipeProvider;
import stan.ripto.moreusefulscaffolding.datagen.server.tag.MusBlockTagsProvider;
import stan.ripto.moreusefulscaffolding.network.MusNetworks;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = MoreUsefulScaffolding.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class MusModCommonEvents {
    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();

        gen.addProvider(event.includeClient(), new MusBlockStateProvider(output, existingFileHelper));
        gen.addProvider(event.includeClient(), new MusItemModelProvider(output, existingFileHelper));
        gen.addProvider(event.includeClient(), new EnUsProvider(output));
        gen.addProvider(event.includeClient(), new JaJpProvider(output));

        gen.addProvider(event.includeServer(), MusLootTableProvider.create(output));
        gen.addProvider(event.includeServer(), new MusBlockTagsProvider(output, provider, existingFileHelper));
        gen.addProvider(event.includeServer(), new MusRecipeProvider(output));
    }

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(MusNetworks::register);
    }
}
