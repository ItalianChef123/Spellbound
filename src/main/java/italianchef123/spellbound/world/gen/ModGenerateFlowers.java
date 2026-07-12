package italianchef123.spellbound.world.gen;

import italianchef123.spellbound.world.feature.ModPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;

public class ModGenerateFlowers {
    public static void generateFlowers(){
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.DESERT), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_ROSE_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.ICE_SPIKES, BiomeKeys.SNOWY_PLAINS), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.SNOW_DROP_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.MANGROVE_SWAMP), GenerationStep.Feature.VEGETAL_DECORATION,ModPlacedFeatures.MARSH_MARIGOLD_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.FLOWER_FOREST), GenerationStep.Feature.VEGETAL_DECORATION,ModPlacedFeatures.SORREL_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.STONY_PEAKS), GenerationStep.Feature.VEGETAL_DECORATION,ModPlacedFeatures.ASPHODEL_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.MEADOW), GenerationStep.Feature.VEGETAL_DECORATION,ModPlacedFeatures.LARKSPUR_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.STONY_SHORE), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.WORMWOOD_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.SAVANNA), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.GAZANIA_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.BIRCH_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.CHRYSANTHEMUMS_PLACED);
    }
}
