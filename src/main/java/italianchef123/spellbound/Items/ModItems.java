package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spellbound;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static Wand BASIC_WAND = (Wand) registerItem("basic_wand", new Wand(new Item.Settings().rarity(Rarity.COMMON).maxCount(1), 1,5));
    public static Wand APPRENTICE_WAND = (Wand) registerItem("apprentice_wand", new Wand(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(1), 2, 7));
    public static Wand ARCANE_WAND  = (Wand) registerItem("arcane_wand", new Wand(new Item.Settings().rarity(Rarity.RARE).maxCount(1), 3, 9));
    public static Wand RUNIC_WAND = (Wand) registerItem("runic_wand", new Wand(new Item.Settings().rarity(Rarity.RARE).maxCount(1), 4, 11));
    public static Wand DRAGON_WAND = (Wand) registerItem("dragon_wand", new Wand(new Item.Settings().rarity(Rarity.EPIC).maxCount(1), 5, 13));

    public static Scroll SCROLL = (Scroll) registerItem("scroll", new Scroll(new Item.Settings().rarity(Rarity.COMMON).maxCount(64)));

    public static Item APPRENTICE_WAND_UPGRADE_TEMPLATE = registerItem("apprentice_wand_upgrade_template", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(64)));
    public static Item ARCANE_WAND_UPGRADE_TEMPLATE = registerItem("arcane_wand_upgrade_template", new Item(new Item.Settings().rarity(Rarity.RARE).maxCount(64)));
    public static Item RUNIC_WAND_UPGRADE_TEMPLATE = registerItem("runic_wand_upgrade_template", new Item(new Item.Settings().rarity(Rarity.RARE).maxCount(64)));
    public static Item DRAGON_WAND_UPGRADE_TEMPLATE = registerItem("dragon_wand_upgrade_template", new Item(new Item.Settings().rarity(Rarity.EPIC).maxCount(64)));

    public static Item EMPTY_MANA_CRYSTAL = registerItem("empty_mana_crystal", new EmptyManaCrystal(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(64)));
    public static Item FULL_MANA_CRYSTAL = registerItem("full_mana_crystal", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(64)));

    public static Item FROST_ESSENCE = registerItem("frost_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item VOID_ESSENCE = registerItem("void_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item BREEZE_ESSENCE = registerItem("breeze_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item DEATH_ESSENCE = registerItem("death_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));
    public static Item HEALING_ESSENCE = registerItem("healing_essence", new Item(new Item.Settings().rarity(Rarity.UNCOMMON).maxCount(16)));


    public static MaxManaLevelUpConsumable TEST_MANA_LEVELUP = (MaxManaLevelUpConsumable) registerItem("test_mana_levelup", new MaxManaLevelUpConsumable(new FabricItemSettings(), 500));
    public static ManaRegenLevelUpConsumable TEST_MANA_REGEN_LEVELUP = (ManaRegenLevelUpConsumable) registerItem("test_mana_regen_levelup", new ManaRegenLevelUpConsumable(new FabricItemSettings(), 100, 1));

    public static void initialise() {
    }

    public static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Spellbound.MOD_ID, name), item);
    }

}
