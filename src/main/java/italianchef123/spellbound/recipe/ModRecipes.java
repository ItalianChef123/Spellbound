package italianchef123.spellbound.recipe;

import italianchef123.spellbound.Spellbound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModRecipes {
    public static void registerRecipes() {
        Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(Spellbound.MOD_ID, MagicWorkbenchRecipe.Serializer.ID),
            MagicWorkbenchRecipe.Serializer.INSTANCE);
        Registry.register(Registries.RECIPE_TYPE, new Identifier(Spellbound.MOD_ID, MagicWorkbenchRecipe.Type.ID),
            MagicWorkbenchRecipe.Type.INSTANCE);
    }
}
