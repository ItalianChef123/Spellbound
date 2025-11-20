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
import italianchef123.spellbound.recipe.ModRecipes;
import italianchef123.spellbound.screen.screenhandlers.ModScreenHandlers;
import italianchef123.spellbound.rendering.ManaBarRenderer;
import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.ModCommands;
import italianchef123.spellbound.util.ModLootTableModifiers;
import italianchef123.spellbound.util.PlayerTeleportData;
import italianchef123.spellbound.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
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

		ServerPlayNetworking.registerGlobalReceiver(SyncManaPacket.ID, (server, player, handler, buf, responseSender) -> SyncManaPacket.receive(MinecraftClient.getInstance(), buf, responseSender));

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayerEntity player = handler.getPlayer();
			SyncManaPacket.send(player);
		});

		ModCommands.initialise();

		ModBlockEntities.registerBlockEntities();
		ModScreenHandlers.registerScreenHandlers();

		SpellboundTickHandler.initialise();

        ModWorldGeneration.generateModWorldGen();

        ItemGroup.initialise();

        Spells.initialise();

        ModLootTableModifiers.modifyLootTables();
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                if (player.getWorld().getTime() % 5 == 0) {
                    ManaManager.addMana(player, 1);
                }
            }
        });

        TeleportRequestPacket.register();
        TeleportRequestPacket.init();
        TeleportManager.init();
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            TeleportDataSyncS2CPacket.send(player);
        });
        ServerPlayNetworking.registerGlobalReceiver(TeleportDeleteC2SPacket.ID, (server, player, handler, buf, responseSender) -> {
            String name = buf.readString();
            server.execute(() -> {
                if (player instanceof IEntityDataSaver saver) {
                    PlayerTeleportData.removeTeleportLocation(saver, name, player);
                }
            });
        });
        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, origin, destination) -> TeleportDataSyncS2CPacket.send(player));

        ModRecipes.registerRecipes();

        ServerPlayNetworking.registerGlobalReceiver(MasteredAdvancementsS2CPacket.ID, (server, player, handler, buf, sender) -> {});

        ServerTickEvents.END_SERVER_TICK.register(server -> server.getPlayerManager().getPlayerList().forEach(player -> MasteredAdvancementsS2CPacket.send(player, (ServerWorld) player.getWorld())));


        LOGGER.info("Hello Fabric world!");
	}
}