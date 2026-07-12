package italianchef123.spellbound.world.feature;

import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.blocks.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

public class ModConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> DESERT_ROSE = registerKey("desert_rose");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SNOW_DROP = registerKey("snow_drop");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MARSH_MARIGOLD = registerKey("marsh_marigold");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SORREL = registerKey("sorrel");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ASPHODEL = registerKey("asphodel");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARKSPUR = registerKey("larkspur");
    public static final RegistryKey<ConfiguredFeature<?, ?>> WORMWOOD = registerKey("wormwood");
    public static final RegistryKey<ConfiguredFeature<?, ?>> GAZANIA = registerKey("gazania");
    public static final RegistryKey<ConfiguredFeature<?, ?>> CHRYSANTHEMUMS = registerKey("chrysanthemums");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        register(context, DESERT_ROSE, Feature.FLOWER, new RandomPatchFeatureConfig(
            4, 20, 5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.DESERT_ROSE)))
        ));
        register(context, SNOW_DROP, Feature.FLOWER, new RandomPatchFeatureConfig(
                4, 20, 5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.SNOW_DROP)))
        ));
        register(context, MARSH_MARIGOLD, Feature.FLOWER, new RandomPatchFeatureConfig(
                4, 20, 5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.MARSH_MARIGOLD)))
        ));
        register(context, SORREL, Feature.FLOWER, new RandomPatchFeatureConfig(
                4, 20, 5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.SORREL)))
        ));
        register(context, ASPHODEL, Feature.FLOWER, new RandomPatchFeatureConfig(
                4,20,5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.ASPHODEL)))
        ));
        register(context, LARKSPUR, Feature.FLOWER, new RandomPatchFeatureConfig(
                4,20,5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.LARKSPUR)))
        ));
        register(context, WORMWOOD, Feature.FLOWER, new RandomPatchFeatureConfig(
                4,20,5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.WORMWOOD)))
        ));
        register(context, GAZANIA, Feature.FLOWER, new RandomPatchFeatureConfig(
                4,20,5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.GAZANIA)))
        ));
        register(context, CHRYSANTHEMUMS, Feature.FLOWER, new RandomPatchFeatureConfig(
                4,20,5, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.CHRYSANTHEMUMS)))
        ));
    }
        private static RandomPatchFeatureConfig createRandomPatchFeatureConfig(Block block, int tries) {
        return ConfiguredFeatures.createRandomPatchFeatureConfig(tries, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
            new SimpleBlockFeatureConfig(BlockStateProvider.of(block))));
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, new Identifier(Spellbound.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
