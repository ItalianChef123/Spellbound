package italianchef123.spellbound.datagen;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelGenerator extends FabricModelProvider {
    public ModModelGenerator(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerTintableCross(ModBlocks.DESERT_ROSE, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.SNOW_DROP, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.MARSH_MARIGOLD, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.SORREL, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.ASPHODEL, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.LARKSPUR, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.WORMWOOD,BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.CRYSTAL_FOUNTAIN, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.GAZANIA, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.CHRYSANTHEMUMS, BlockStateModelGenerator.TintType.NOT_TINTED);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.SCROLL, Models.GENERATED);
        itemModelGenerator.register(ModItems.EMPTY_MANA_CRYSTAL, Models.GENERATED);
        itemModelGenerator.register(ModItems.FULL_MANA_CRYSTAL, Models.GENERATED);
        itemModelGenerator.register(ModItems.FROST_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DEATH_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.BREEZE_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.HEALING_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.VOID_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.CRYSTAL_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.SOLAR_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.EARTH_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.ENDER_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(ModItems.LIGHTNING_ESSENCE, Models.GENERATED);
    }
}
