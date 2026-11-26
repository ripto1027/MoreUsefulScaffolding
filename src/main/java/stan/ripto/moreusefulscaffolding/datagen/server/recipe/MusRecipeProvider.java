package stan.ripto.moreusefulscaffolding.datagen.server.recipe;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import stan.ripto.moreusefulscaffolding.items.MusItems;

import java.util.function.Consumer;

public class MusRecipeProvider extends RecipeProvider {
    public MusRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @SuppressWarnings("NullableProblems")
    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> writer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MusItems.SCAFF.get(), 6)
                .define('#', Items.SCAFFOLDING)
                .define('$', Items.OBSIDIAN)
                .pattern("#$#")
                .pattern("# #")
                .pattern("# #")
                .unlockedBy(getHasName(Items.SCAFFOLDING), has(Items.SCAFFOLDING))
                .save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MusItems.ANCHOR.get(), 4)
                .define('A', Items.OBSIDIAN)
                .define('B', Items.GOLD_INGOT)
                .define('C', Items.FEATHER)
                .pattern("ABA")
                .pattern("BCB")
                .pattern("ABA")
                .unlockedBy(getHasName(Items.OBSIDIAN), has(Items.OBSIDIAN))
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                .save(writer);
    }
}
