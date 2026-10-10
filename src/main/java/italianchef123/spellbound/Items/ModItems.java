package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spellbound;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.List;

public class ModItems {
    public static Wand BASIC_WAND = (Wand) registerItem("basic_wand", new Wand(new Item.Settings().rarity(Rarity.COMMON).maxCount(1), 1,5, 30));
    public static Wand APPRENTICE_WAND = (Wand) registerItem("apprentice_wand", new Wand(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(1), 2, 7, 30));
    public static Wand ARCANE_WAND  = (Wand) registerItem("arcane_wand", new Wand(new Item.Settings().rarity(Rarity.RARE).maxCount(1), 3, 9, 30));
    public static Wand RUNIC_WAND = (Wand) registerItem("runic_wand", new Wand(new Item.Settings().rarity(Rarity.RARE).maxCount(1), 4, 11, 30));
    public static Wand DRAGON_WAND = (Wand) registerItem("dragon_wand", new Wand(new Item.Settings().rarity(Rarity.EPIC).maxCount(1), 5, 13, -1));

    public static Scroll SCROLL = (Scroll) registerItem("scroll", new Scroll(new Item.Settings().rarity(Rarity.COMMON).maxCount(64)));

    public static Item EMPTY_MANA_CRYSTAL = registerItem("empty_mana_crystal", new EmptyManaCrystal(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(64)));
    public static Item FULL_MANA_CRYSTAL = registerItem("full_mana_crystal", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(64)));

    public static Item FROST_ESSENCE = registerItem("frost_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item VOID_ESSENCE = registerItem("void_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item BREEZE_ESSENCE = registerItem("breeze_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item DEATH_ESSENCE = registerItem("death_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item HEALING_ESSENCE = registerItem("healing_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item CRYSTAL_ESSENCE = registerItem("crystal_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item SOLAR_ESSENCE = registerItem("solar_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item EARTH_ESSENCE = registerItem("earth_essence",  new Item(new Item.Settings().rarity(Rarity.RARE).maxCount(16)));
    public static Item ENDER_ESSENCE = registerItem("ender_essence", new Item(new Item.Settings().rarity(Rarity.RARE).maxCount(16)));
    public static Item LIGHTNING_ESSENCE = registerItem("lightning_essence", new Item(new Item.Settings().rarity(Rarity.RARE).maxCount(16)));

    public static MaxManaLevelUpConsumable TEST_MANA_LEVELUP = (MaxManaLevelUpConsumable) registerItem("test_mana_levelup", new MaxManaLevelUpConsumable(new FabricItemSettings(), 500));
    public static ManaRegenLevelUpConsumable TEST_MANA_REGEN_LEVELUP = (ManaRegenLevelUpConsumable) registerItem("test_mana_regen_levelup", new ManaRegenLevelUpConsumable(new FabricItemSettings(), 100, 1));

    public static final List<Wand> WANDS = List.of(
        BASIC_WAND,
        APPRENTICE_WAND,
        ARCANE_WAND,
        RUNIC_WAND,
        DRAGON_WAND
    );

    public static void initialise() {
    }

    public static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Spellbound.MOD_ID, name), item);
    }

}
