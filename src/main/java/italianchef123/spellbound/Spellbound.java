package italianchef123.spellbound;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.rendering.ManaBarRenderer;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Spellbound implements ModInitializer {
	public static final String MOD_ID = "spellbound";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ManaBarRenderer manaBarRenderer = new ManaBarRenderer();
		manaBarRenderer.initialise();
		manaBarRenderer.setMana(75);

		ModItems.initialise();

		// ClientTickEvents.END_CLIENT_TICK.register(minecraftClient -> manaBarRenderer.setMana((float) ( manaBarRenderer.getMana() + 0.05)));

		LOGGER.info("Hello Fabric world!");
	}
}