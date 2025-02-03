package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spellbound;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static void initialise() {

    }

    public static void registerItem(String name, Item item) {
        Registry.register(Registries.ITEM, Identifier.of(Spellbound.MOD_ID, name), item);
    }
}
