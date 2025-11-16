package italianchef123.spellbound.recipe;

import com.google.gson.JsonObject;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class RecipeUtils {
    public static ItemStack outputFromJson(JsonObject json) {
        Identifier itemId = new Identifier(json.get("item").getAsString());
        int count = json.has("count") ? json.get("count").getAsInt() : 1;

        return new ItemStack(Registries.ITEM.get(itemId), count);
    }
}
