package italianchef123.spellbound.world.feature;

import com.terraformersmc.modmenu.util.mod.Mod;
import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.blocks.ModBlocks;
import italianchef123.spellbound.blocks.flower.SnowDrop;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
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
