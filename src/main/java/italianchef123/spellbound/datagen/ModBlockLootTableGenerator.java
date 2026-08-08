package italianchef123.spellbound.datagen;

import italianchef123.spellbound.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;

public class ModBlockLootTableGenerator extends FabricBlockLootTableProvider {
    public ModBlockLootTableGenerator(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.MAGIC_WORKBENCH);
        addDrop(ModBlocks.GREENHOUSE);

        addDrop(ModBlocks.ASPHODEL);
        addDrop(ModBlocks.DESERT_ROSE);
        addDrop(ModBlocks.SNOW_DROP);
        addDrop(ModBlocks.LARKSPUR);
        addDrop(ModBlocks.MARSH_MARIGOLD);
        addDrop(ModBlocks.SORREL);
        addDrop(ModBlocks.WORMWOOD);
        addDrop(ModBlocks.CRYSTAL_FOUNTAIN);
        addDrop(ModBlocks.CHRYSANTHEMUMS);
    }
}
