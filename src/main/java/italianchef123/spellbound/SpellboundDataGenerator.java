package italianchef123.spellbound;

import italianchef123.spellbound.datagen.ModAdvancementGenerator;
import italianchef123.spellbound.datagen.ModModelGenerator;
import italianchef123.spellbound.datagen.ModRecipeGenerator;
import italianchef123.spellbound.datagen.ModWorldGenerator;
import italianchef123.spellbound.world.feature.ModConfiguredFeatures;
import italianchef123.spellbound.world.feature.ModPlacedFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class SpellboundDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(ModRecipeGenerator::new);
        pack.addProvider(ModWorldGenerator::new);
        pack.addProvider(ModAdvancementGenerator::new);
        pack.addProvider(ModModelGenerator::new);
	}

    @Override
    public void buildRegistry(RegistryBuilder registryBuilder) {
        registryBuilder.addRegistry(RegistryKeys.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap);
        registryBuilder.addRegistry(RegistryKeys.PLACED_FEATURE, ModPlacedFeatures::bootstrap);
    }
}
