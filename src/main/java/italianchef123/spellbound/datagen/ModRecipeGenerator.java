package italianchef123.spellbound.datagen;

import italianchef123.spellbound.Items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;

import java.util.function.Consumer;

public class ModRecipeGenerator extends FabricRecipeProvider {
    public ModRecipeGenerator(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> consumer) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.EMPTY_MANA_CRYSTAL).pattern(" g ").pattern("aga").pattern(" g ")
            .input('g', Blocks.GLASS)
            .input('a', Items.AMETHYST_SHARD)
            .criterion(FabricRecipeProvider.hasItem(Items.AMETHYST_SHARD),
                FabricRecipeProvider.conditionsFromItem(Items.AMETHYST_SHARD))
            .offerTo(consumer);
    }
}
