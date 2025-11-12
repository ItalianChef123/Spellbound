package italianchef123.spellbound.world.feature;

import com.terraformersmc.modmenu.util.mod.Mod;
import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.blocks.ModBlocks;
import italianchef123.spellbound.blocks.flower.MarshMarigold;
import italianchef123.spellbound.blocks.flower.SnowDrop;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.minecraft.world.gen.feature.VegetationPlacedFeatures;
import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;

import java.util.List;

public class ModPlacedFeatures {
    public static final RegistryKey<PlacedFeature> DESERT_ROSE_PLACED = registerKey("desert_rose_placed");
    public static final RegistryKey<PlacedFeature> SNOW_DROP_PLACED = registerKey("snow_drop_placed");
    public static final RegistryKey<PlacedFeature> MARSH_MARIGOLD_PLACED = registerKey("marsh_marigold_placed");

    public static void bootstrap(Registerable<PlacedFeature> context) {
        var configuredFeatureRegistryEntryLookup = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

        register(context, DESERT_ROSE_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.DESERT_ROSE),
            VegetationPlacedFeatures.treeModifiersWithWouldSurvive(RarityFilterPlacementModifier.of(4), ModBlocks.DESERT_ROSE));

        register(context, SNOW_DROP_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.SNOW_DROP),
                VegetationPlacedFeatures.treeModifiersWithWouldSurvive(RarityFilterPlacementModifier.of(4), ModBlocks.SNOW_DROP));

        register(context, MARSH_MARIGOLD_PLACED, configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.MARSH_MARIGOLD),
                VegetationPlacedFeatures.treeModifiersWithWouldSurvive(RarityFilterPlacementModifier.of(4), ModBlocks.MARSH_MARIGOLD));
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
