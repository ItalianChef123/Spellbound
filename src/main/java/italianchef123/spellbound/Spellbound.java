package italianchef123.spellbound;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.Potions.ModPotions;
import italianchef123.spellbound.Potions.ModStatusEffects;
import italianchef123.spellbound.Server.ManaAcessor;
import italianchef123.spellbound.Server.ManaPayload;
import italianchef123.spellbound.Server.ModPayloads;
import italianchef123.spellbound.blocks.ModBlockEntities;
import italianchef123.spellbound.blocks.ModBlocks;
import italianchef123.spellbound.blocks.ModScreenHandlers;
import italianchef123.spellbound.rendering.ManaBarRenderer;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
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

		ModCommands.initialise();

		ModBlockEntities.registerBlockEntities();
		ModScreenHandlers.registerScreenHandlers();

		ModPayloads.registerPayloads();

		ServerPlayNetworking.registerGlobalReceiver(ManaPayload.ID, (payload, context) -> MinecraftClient.getInstance().execute(() -> {
            if (MinecraftClient.getInstance().player instanceof ManaAcessor accessor) {
                accessor.setMana(payload.mana());
            }
        }));

		LOGGER.info("Hello Fabric world!");
	}
}