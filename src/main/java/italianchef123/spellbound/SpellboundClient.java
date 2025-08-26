package italianchef123.spellbound;

import italianchef123.spellbound.Items.Wand;
import italianchef123.spellbound.Server.SyncManaPacket;
import italianchef123.spellbound.blocks.screen.GreenhouseScreen;
import italianchef123.spellbound.blocks.screen.MagicWorkbenchScreen;
import italianchef123.spellbound.blocks.ModBlocks;
import italianchef123.spellbound.blocks.screenhandlers.ModScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderLayer;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public class SpellboundClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(SyncManaPacket.ID, (client, handler, buf, responseSender) -> SyncManaPacket.receive(client, buf, responseSender));

        HandledScreens.register(ModScreenHandlers.MAGIC_WORKBENCH_SCREEN_HANDLER, MagicWorkbenchScreen::new);
        HandledScreens.register(ModScreenHandlers.GREENHOUSE_SCREEN_HANDLER, GreenhouseScreen::new);

        KeyBinding INCREMENT_SPELL = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.spellbound.increment_spell",
            GLFW.GLFW_KEY_K,
            "category.spellbound"
        ));
        KeyBinding DECREMENT_SPELL = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.spellbound.decrement_spell",
            GLFW.GLFW_KEY_J,
            "category.spellbound"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(minecraftClient -> {
            while (INCREMENT_SPELL.wasPressed()) {
                assert minecraftClient.player != null;
                Wand.incrementIndex(minecraftClient.player.getMainHandStack());
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(minecraftClient -> {
            while (DECREMENT_SPELL.wasPressed()) {
                assert minecraftClient.player != null;
                Wand.decrementIndex(minecraftClient.player.getMainHandStack());
            }
        });

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MANA_FLOWER, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_MANA_FLOWER, RenderLayer.getCutout());
    }
}
