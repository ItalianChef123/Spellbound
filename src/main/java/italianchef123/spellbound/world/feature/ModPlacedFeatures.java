package italianchef123.spellbound.world.feature;

import italianchef123.spellbound.Spellbound;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.minecraft.world.gen.placementmodifier.*;

import java.util.List;

public class ModPlacedFeatures {
    public static final RegistryKey<PlacedFeature> DESERT_ROSE_PLACED = registerKey("desert_rose_placed");
    public static final RegistryKey<PlacedFeature> SNOW_DROP_PLACED = registerKey("snow_drop_placed");
    public static final RegistryKey<PlacedFeature> MARSH_MARIGOLD_PLACED = registerKey("marsh_marigold_placed");
    public static final RegistryKey<PlacedFeature> SORREL_PLACED = registerKey("sorrel_placed");
    public static final RegistryKey<PlacedFeature> ASPHODEL_PLACED = registerKey("asphodel_placed");
    public static final RegistryKey<PlacedFeature> LARKSPUR_PLACED = registerKey("larkspur_placed");
    public static final RegistryKey<PlacedFeature> WORMWOOD_PLACED = registerKey("wormwood_placed");
    public static final RegistryKey<PlacedFeature> GAZANIA_PLACED = registerKey("gazania_placed");
    public static final RegistryKey<PlacedFeature> CHRYSANTHEMUMS_PLACED = registerKey("chrysanthemums_placed");

    public static void bootstrap(Registerable<PlacedFeature> context) {
        var configuredFeatureRegistryEntryLookup = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

        register(context, DESERT_ROSE_PLACED,configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.DESERT_ROSE),
            List.of(RarityFilterPlacementModifier.of(4), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()));

        register(context, SNOW_DROP_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.SNOW_DROP),
            List.of(RarityFilterPlacementModifier.of(4), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()));

        register(context, MARSH_MARIGOLD_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.MARSH_MARIGOLD),
            List.of(CountPlacementModifier.of(6), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                BiomePlacementModifier.of()));

        register(context, SORREL_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.SORREL),
                List.of(RarityFilterPlacementModifier.of(4), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                        BiomePlacementModifier.of()));

        register(context, ASPHODEL_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.ASPHODEL),
                List.of(RarityFilterPlacementModifier.of(4), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                        BiomePlacementModifier.of()));

        register(context, LARKSPUR_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.LARKSPUR),
                List.of(RarityFilterPlacementModifier.of(4), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                        BiomePlacementModifier.of()));

        register(context, WORMWOOD_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.WORMWOOD),
                List.of(RarityFilterPlacementModifier.of(4), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                        BiomePlacementModifier.of()));

        register(context, GAZANIA_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.GAZANIA),
                List.of(RarityFilterPlacementModifier.of(4), SquarePlacementModifier.of(),PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                        BiomePlacementModifier.of()));

        register(context, CHRYSANTHEMUMS_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.CHRYSANTHEMUMS),
                List.of(RarityFilterPlacementModifier.of(4), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                        BiomePlacementModifier.of()));
    }

    public static List<PlacementModifier> makePatchPlacements(PlacementModifier countOrRarity) {
        return List.of(countOrRarity, SquarePlacementModifier.of(), PlacedFeatures.FOUR_ABOVE_AND_BELOW_RANGE, BiomePlacementModifier.of());
    }

    public static RegistryKey<PlacedFeature> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, new Identifier(Spellbound.MOD_ID, name));
    }

    private static void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
