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

import java.util.ArrayList;
import java.util.List;

public class MagicWorkbenchRecipe implements Recipe<SimpleInventory> {

    private final List<Ingredient> ingredients;
    private final String spellId;
    private final ItemStack output;

    public MagicWorkbenchRecipe(List<Ingredient> ingredients, ItemStack output, String spellId) {
        this.ingredients = ingredients;
        this.output = output;
        this.spellId = spellId;
    }

    public String getSpellId() {
        return spellId;
    }

    @Override
    public boolean matches(SimpleInventory inventory, net.minecraft.world.World world) {
        DefaultedList<ItemStack> remaining = DefaultedList.ofSize(inventory.size(), ItemStack.EMPTY);
        for (int i = 0; i < inventory.size(); i++) {
            remaining.set(i, inventory.getStack(i).copy());
        }

        for (Ingredient ingredient : ingredients) {
            boolean matched = false;
            for (ItemStack stack : remaining) {
                if (ingredient.test(stack)) {
                    stack.decrement(1);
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
        DefaultedList<Ingredient> list = DefaultedList.ofSize(ingredients.size(), Ingredient.EMPTY);
        for (int i = 0; i < ingredients.size(); i++) {
            list.set(i, ingredients.get(i));
        }
        return list;
    }

    @Override
    public Identifier getId() { return null; }

    @Override
    public RecipeSerializer<?> getSerializer() { return Serializer.INSTANCE; }

    @Override
    public RecipeType<?> getType() { return Type.INSTANCE; }
    public static class Type implements RecipeType<MagicWorkbenchRecipe> {
        public static final Type INSTANCE = new Type();
        public static final String ID = "magic_workbench_recipe";
    }

    public static class Serializer implements RecipeSerializer<MagicWorkbenchRecipe> {
        public static final Serializer INSTANCE = new Serializer();
        public static final String ID = "magic_workbench";

        @Override
        public MagicWorkbenchRecipe read(Identifier id, JsonObject json) {
            List<Ingredient> ingredients = new ArrayList<>();

            if (!json.has("ingredients")) throw new IllegalStateException("Missing ingredients in recipe " + id);
            for (var element : json.getAsJsonArray("ingredients")) {
                ingredients.add(Ingredient.fromJson(element));
            }

            if (!json.has("spellId")) throw new IllegalStateException("Missing spellId in recipe " + id);
            String spellId = json.get("spellId").getAsString();

            ItemStack output = net.minecraft.item.Items.BOOK.getDefaultStack();

            return new MagicWorkbenchRecipe(ingredients, output, spellId);
        }

        @Override
        public MagicWorkbenchRecipe read(Identifier id, PacketByteBuf buf) {
            int size = buf.readInt();
            List<Ingredient> ingredients = new ArrayList<>();
            for (int i = 0; i < size; i++) ingredients.add(Ingredient.fromPacket(buf));
            ItemStack output = buf.readItemStack();
            String spellId = buf.readString();
            return new MagicWorkbenchRecipe(ingredients, output, spellId);
        }

        @Override
        public void write(PacketByteBuf buf, MagicWorkbenchRecipe recipe) {
            buf.writeInt(recipe.getIngredients().size());
            for (Ingredient ingredient : recipe.getIngredients()) {
                ingredient.write(buf);
            }
            buf.writeItemStack(recipe.getOutput(null));
            buf.writeString(recipe.getSpellId());
        }
    }
}
