package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spellbound;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static void initialise() {
        registerItem("basic_wand", new Wand(new Item.Settings().rarity(Rarity.COMMON)));
        registerItem("apprentice_wand", new Wand(new Item.Settings().rarity(Rarity.UNCOMMON)));
        registerItem("arcane_wand", new Wand(new Item.Settings().rarity(Rarity.RARE)));
        registerItem("runic_wand", new Wand(new Item.Settings().rarity(Rarity.RARE)));
        registerItem("dragon_wand", new Wand(new Item.Settings().rarity(Rarity.EPIC)));
    }

    public static void registerItem(String name, Item item) {
        Registry.register(Registries.ITEM, Identifier.of(Spellbound.MOD_ID, name), item);
    }
}
