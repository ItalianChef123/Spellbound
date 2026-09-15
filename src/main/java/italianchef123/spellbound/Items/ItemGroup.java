package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.blocks.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ItemGroup {
    public static final RegistryKey<net.minecraft.item.ItemGroup> SPELLBOUND_ITEM_GROUP_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), new Identifier(Spellbound.MOD_ID, "item_group"));
    public static final net.minecraft.item.ItemGroup SPELLBOUND_ITEM_GROUP = FabricItemGroup.builder()
        .icon(() -> new ItemStack(ModItems.DRAGON_WAND))
        .displayName(Text.translatable("itemGroup.spellbound"))
        .build();

    public static void initialise() {
        Registry.register(Registries.ITEM_GROUP, SPELLBOUND_ITEM_GROUP_KEY, SPELLBOUND_ITEM_GROUP);

        ItemGroupEvents.modifyEntriesEvent(SPELLBOUND_ITEM_GROUP_KEY).register(itemGroup -> {
            itemGroup.add(ModItems.BASIC_WAND);
            itemGroup.add(ModItems.APPRENTICE_WAND);
            itemGroup.add(ModItems.ARCANE_WAND);
            itemGroup.add(ModItems.RUNIC_WAND);
            itemGroup.add(ModItems.DRAGON_WAND);

            itemGroup.add(ModItems.SCROLL);

            itemGroup.add(ModItems.EMPTY_MANA_CRYSTAL);
            itemGroup.add(ModItems.FULL_MANA_CRYSTAL);

            itemGroup.add(ModItems.FROST_ESSENCE);
            itemGroup.add(ModItems.VOID_ESSENCE);
            itemGroup.add(ModItems.BREEZE_ESSENCE);
            itemGroup.add(ModItems.DEATH_ESSENCE);
            itemGroup.add(ModItems.HEALING_ESSENCE);
            itemGroup.add(ModItems.CRYSTAL_ESSENCE);
            itemGroup.add(ModItems.SOLAR_ESSENCE);
            itemGroup.add(ModItems.EARTH_ESSENCE);
            itemGroup.add(ModItems.ENDER_ESSENCE);
            itemGroup.add(ModItems.LIGHTNING_ESSENCE);


            itemGroup.add(ModBlocks.MAGIC_WORKBENCH);
            itemGroup.add(ModBlocks.GREENHOUSE);

            itemGroup.add(ModBlocks.DESERT_ROSE);
            itemGroup.add(ModBlocks.SNOW_DROP);
            itemGroup.add(ModBlocks.MARSH_MARIGOLD);
            itemGroup.add(ModBlocks.SORREL);
            itemGroup.add(ModBlocks.ASPHODEL);
            itemGroup.add(ModBlocks.LARKSPUR);
            itemGroup.add(ModBlocks.WORMWOOD);
            itemGroup.add(ModBlocks.CRYSTAL_FOUNTAIN);
            itemGroup.add(ModBlocks.GAZANIA);
            itemGroup.add(ModBlocks.CHRYSANTHEMUMS);


            itemGroup.add(ModItems.TEST_MANA_LEVELUP);
            itemGroup.add(ModItems.TEST_MANA_REGEN_LEVELUP);
        });
    }
}
