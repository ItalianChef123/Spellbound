package italianchef123.spellbound.recipe;

import com.google.gson.JsonObject;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

import java.util.List;

public class MagicWorkbenchRecipe implements Recipe<SimpleInventory> {
    private final List<Ingredient> recipeItems;
    private final ItemStack output;

    public MagicWorkbenchRecipe(List<Ingredient> ingredients, ItemStack itemStack) {
        this.output = itemStack;
        this.recipeItems = ingredients;
    }

    @Override
    public boolean matches(SimpleInventory inventory, World world) {
        if (world.isClient) return false;

        DefaultedList<ItemStack> remaining = DefaultedList.ofSize(inventory.size(), ItemStack.EMPTY);
        for (int i = 0; i < inventory.size(); i++) {
            remaining.set(i, inventory.getStack(i).copy());
        }

        for (Ingredient ingredient : recipeItems) {
            boolean matched = false;
            for (int i = 0; i < remaining.size(); i++) {
                if (ingredient.test(remaining.get(i))) {
                    remaining.set(i, remaining.get(i).copyWithCount(remaining.get(i).getCount() - 1));
                    matched = true;
                    break;
                }
            }
            if (!matched) return false;
        }

        return true;
    }


    @Override
    public ItemStack craft(SimpleInventory inventory, DynamicRegistryManager registryManager) {
        return output;
    }

    @Override
    public boolean fits(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getOutput(DynamicRegistryManager registryManager) {
        return output;
    }

    @Override
    public DefaultedList<Ingredient> getIngredients() {
        DefaultedList<Ingredient> list = DefaultedList.ofSize(this.recipeItems.size());
        list.addAll(recipeItems);
        return list;
    }

    @Override
    public Identifier getId() {
        return null;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    public static class Type implements RecipeType<MagicWorkbenchRecipe> {
        public static final Type INSTANCE = new Type();
        public static final String ID = "magic_workbench_recipe";
    }

    public static class Serializer implements RecipeSerializer<MagicWorkbenchRecipe> {
        public static final Serializer INSTANCE = new Serializer();
        public static final String ID = "magic_workbench";

        @Override
        public MagicWorkbenchRecipe read(Identifier id, JsonObject json) {
            List<Ingredient> ingredients = DefaultedList.of();

            if (!json.has("ingredients")) {
                throw new IllegalStateException("Missing 'ingredients' array in magic_workbench recipe " + id);
            }

            for (var element : json.getAsJsonArray("ingredients")) {
                ingredients.add(Ingredient.fromJson(element));
            }

            ItemStack output = RecipeUtils.outputFromJson(json.getAsJsonObject("output"));

            return new MagicWorkbenchRecipe(ingredients, output);
        }

        @Override
        public MagicWorkbenchRecipe read(Identifier id, PacketByteBuf buf) {
            DefaultedList<Ingredient> inputs = DefaultedList.ofSize(buf.readInt(), Ingredient.EMPTY);

            inputs.replaceAll(ignored -> Ingredient.fromPacket(buf));

            ItemStack output = buf.readItemStack();
            return new MagicWorkbenchRecipe(inputs, output);
        }

        @Override
        public void write(PacketByteBuf buf, MagicWorkbenchRecipe recipe) {
            buf.writeInt(recipe.getIngredients().size());

            for (Ingredient ingredient : recipe.getIngredients()) {
                ingredient.write(buf);
            }

            buf.writeItemStack(recipe.getOutput(null));
        }
    }
}
