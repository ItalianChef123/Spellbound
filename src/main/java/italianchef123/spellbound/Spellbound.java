package italianchef123.spellbound;

import italianchef123.spellbound.Items.ItemGroup;
import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.Potions.ModPotions;
import italianchef123.spellbound.Potions.ModStatusEffects;
import italianchef123.spellbound.Server.*;
import italianchef123.spellbound.Spells.Spells;
import italianchef123.spellbound.Spells.TeleportManager;
import italianchef123.spellbound.blocks.entity.ModBlockEntities;
import italianchef123.spellbound.blocks.ModBlocks;
import italianchef123.spellbound.blocks.flower.Flowers;
import italianchef123.spellbound.entities.ModEntities;
import italianchef123.spellbound.entities.custom.ArcaneBulwarkEntity;
import italianchef123.spellbound.recipe.ModRecipes;
import italianchef123.spellbound.rendering.ManaBarRenderer;
import italianchef123.spellbound.util.ModCommands;
import italianchef123.spellbound.util.ModLootTableModifiers;
import italianchef123.spellbound.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Spellbound implements ModInitializer {
	public static final String MOD_ID = "spellbound";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static ManaBarRenderer manaBarRenderer = new ManaBarRenderer();


	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		ModItems.initialise();

		ModPotions.initialise();

		ModStatusEffects.initialise();

		manaBarRenderer.initialise();

		ModBlocks.initialize();

        ModServerNetworking.initialize();

		ModCommands.initialise();

		ModBlockEntities.registerBlockEntities();

		SpellboundTickHandler.initialise();

        ModWorldGeneration.generateModWorldGen();

        ItemGroup.initialise();

        Spells.initialise();
		Flowers.initialise();

        ModLootTableModifiers.modifyLootTables();

        TeleportRequestPacket.register();
        TeleportRequestPacket.init();
        TeleportManager.init();

        ModRecipes.registerRecipes();

		FabricDefaultAttributeRegistry.register(ModEntities.ARCANE_BULWARK, ArcaneBulwarkEntity.createArcaneBulwarkAttributes());

        LOGGER.info("Hello Fabric world!");
	}
}