package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.Spells.Spells;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static Wand BASIC_WAND = (Wand) registerItem("basic_wand", new Wand(new Item.Settings().rarity(Rarity.COMMON).maxCount(1), 1));
    public static Wand APPRENTICE_WAND = (Wand) registerItem("apprentice_wand", new Wand(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(1), 2));
    public static Wand ARCANE_WAND  = (Wand) registerItem("arcane_wand", new Wand(new Item.Settings().rarity(Rarity.RARE).maxCount(1), 3));
    public static Wand RUNIC_WAND = (Wand) registerItem("runic_wand", new Wand(new Item.Settings().rarity(Rarity.RARE).maxCount(1), 4));
    public static Wand DRAGON_WAND = (Wand) registerItem("dragon_wand", new Wand(new Item.Settings().rarity(Rarity.EPIC).maxCount(1), 5));

    public static Scroll FIREBALL_SCROLL = (Scroll) registerItem("fireball_scroll", new Scroll(new Item.Settings().rarity(Rarity.COMMON), Spells.fireball));

    public static void initialise() {
    }

    public static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Spellbound.MOD_ID, name), item);
    }

}
