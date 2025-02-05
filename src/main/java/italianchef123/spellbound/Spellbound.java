package italianchef123.spellbound;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.Potions.ModPotions;
import italianchef123.spellbound.Potions.ModStatusEffects;
import italianchef123.spellbound.rendering.ManaBarRenderer;
import net.fabricmc.api.ModInitializer;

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
		manaBarRenderer.initialise();
		manaBarRenderer.setMana(75);

		ModItems.initialise();

		ModPotions.initialise();

		ModStatusEffects.initialise();

		LOGGER.info("Hello Fabric world!");
	}
}