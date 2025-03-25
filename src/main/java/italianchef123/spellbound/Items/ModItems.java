package italianchef123.spellbound.Items;

import italianchef123.spellbound.ModDataComponents;
import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.Spells.Spells;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.ArrayList;
import java.util.function.Function;

public class ModItems {
    public static Wand BASIC_WAND = (Wand) registerItem("basic_wand", settings -> new Wand(settings, 1), new Item.Settings().rarity(Rarity.COMMON).maxCount(1).component(ModDataComponents.SPELL_INDEX, 0).component(ModDataComponents.STORED_SPELLS, new ArrayList<>()));
    public static Wand APPRENTICE_WAND = (Wand) registerItem("apprentice_wand", settings -> new Wand(settings, 1), new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(1).component(ModDataComponents.SPELL_INDEX, 0).component(ModDataComponents.STORED_SPELLS, new ArrayList<>()));
    public static Wand ARCANE_WAND  = (Wand) registerItem("arcane_wand", settings -> new Wand(settings, 1), new Item.Settings().rarity(Rarity.RARE).maxCount(1).component(ModDataComponents.SPELL_INDEX, 0).component(ModDataComponents.STORED_SPELLS, new ArrayList<>()));
    public static Wand RUNIC_WAND = (Wand) registerItem("runic_wand", settings -> new Wand(settings, 1), new Item.Settings().rarity(Rarity.RARE).maxCount(1).component(ModDataComponents.SPELL_INDEX, 0).component(ModDataComponents.STORED_SPELLS, new ArrayList<>()));
    public static Wand DRAGON_WAND = (Wand) registerItem("dragon_wand", settings -> new Wand(settings, 1), new Item.Settings().rarity(Rarity.EPIC).maxCount(1).component(ModDataComponents.SPELL_INDEX, 0).component(ModDataComponents.STORED_SPELLS, new ArrayList<>()));

    public static Scroll FIREBALL_SCROLL = (Scroll) registerItem("fireball_scroll", settings -> new Scroll(settings, Spells.fireball), new Item.Settings().rarity(Rarity.COMMON));

    public static void initialise() {
    }

    public static Item registerItem(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Spellbound.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }
}
