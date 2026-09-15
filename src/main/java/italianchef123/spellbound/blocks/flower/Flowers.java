package italianchef123.spellbound.blocks.flower;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.blocks.ModBlocks;
import net.minecraft.block.Blocks;



public class Flowers {
    public static void initialise() {
        FlowerRegistry.register(ModBlocks.SNOW_DROP, ModItems.FROST_ESSENCE);
        FlowerRegistry.register(ModBlocks.SORREL, ModItems.HEALING_ESSENCE);
        FlowerRegistry.register(ModBlocks.WORMWOOD, ModItems.VOID_ESSENCE);
        FlowerRegistry.register(ModBlocks.LARKSPUR, ModItems.BREEZE_ESSENCE);
        FlowerRegistry.register(ModBlocks.ASPHODEL, ModItems.DEATH_ESSENCE);
        FlowerRegistry.register(ModBlocks.CRYSTAL_FOUNTAIN, ModItems.CRYSTAL_ESSENCE);
        FlowerRegistry.register(ModBlocks.GAZANIA, ModItems.SOLAR_ESSENCE);
        FlowerRegistry.register(ModBlocks.CHRYSANTHEMUMS, ModItems.EARTH_ESSENCE);
        FlowerRegistry.register(Blocks.CHORUS_FLOWER, ModItems.ENDER_ESSENCE);
        FlowerRegistry.register(Blocks.POPPY, ModItems.LIGHTNING_ESSENCE);

    }
}
