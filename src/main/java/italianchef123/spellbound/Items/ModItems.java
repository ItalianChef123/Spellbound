package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spellbound;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static Wand BASIC_WAND = registerItem("basic_wand", new Wand(new Item.Settings().rarity(Rarity.COMMON).maxCount(1), 1));
    public static Wand APPRENTICE_WAND = registerItem("apprentice_wand", new Wand(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(1), 2));
    public static Wand ARCANE_WAND  = registerItem("arcane_wand", new Wand(new Item.Settings().rarity(Rarity.RARE).maxCount(1), 3));
    public static Wand RUNIC_WAND = registerItem("runic_wand", new Wand(new Item.Settings().rarity(Rarity.RARE).maxCount(1), 4));
    public static Wand DRAGON_WAND = registerItem("dragon_wand", new Wand(new Item.Settings().rarity(Rarity.EPIC).maxCount(1), 5));

    public static void initialise() {
    }

    public static Wand registerItem(String name, Item item) {
        return (Wand) Registry.register(Registries.ITEM, Identifier.of(Spellbound.MOD_ID, name), item);
    }
}
