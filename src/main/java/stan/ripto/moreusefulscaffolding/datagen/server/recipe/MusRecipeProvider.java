package stan.ripto.moreusefulscaffolding.datagen.server.recipe;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;

import java.util.function.Consumer;

public class MusRecipeProvider extends RecipeProvider {
    public MusRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @SuppressWarnings("NullableProblems")
    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> writer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MusBlocks.SCAFF.get(), 6)
                .group("enhanced_scaffolding")
                .define('#', Items.SCAFFOLDING)
                .define('$', Items.OBSIDIAN)
                .pattern("#$#")
                .pattern("# #")
                .pattern("# #")
                .unlockedBy(getHasName(Items.SCAFFOLDING), has(Items.SCAFFOLDING))
                .save(writer);
    }
}
