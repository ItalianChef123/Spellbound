package italianchef123.spellbound;

import italianchef123.spellbound.Items.Wand;
import italianchef123.spellbound.Server.ManaAcessor;
import italianchef123.spellbound.Server.ManaPayload;
import italianchef123.spellbound.blocks.MagicWorkbenchScreen;
import italianchef123.spellbound.blocks.ModScreenHandlers;
import italianchef123.spellbound.rendering.ManaBarRenderer;
import italianchef123.spellbound.rendering.RenderCurrentSpell;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.IdentifiedLayer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public class SpellboundClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(ModScreenHandlers.MAGIC_WORKBENCH_SCREEN_HANDLER, MagicWorkbenchScreen::new);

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

        ClientPlayNetworking.registerGlobalReceiver(ManaPayload.ID, (payload, context) -> MinecraftClient.getInstance().execute(() -> {
            if (context.player() instanceof ManaAcessor accessor) {
                accessor.setMana(payload.mana());
            }
        }));

        HudLayerRegistrationCallback.EVENT.register(layeredDrawer -> layeredDrawer.attachLayerBefore(IdentifiedLayer.CHAT, Identifier.of(Spellbound.MOD_ID, "mana_bar_renderer"), ManaBarRenderer::render));
        HudLayerRegistrationCallback.EVENT.register(layeredDrawer -> layeredDrawer.attachLayerBefore(IdentifiedLayer.CHAT, Identifier.of(Spellbound.MOD_ID, "current_spell_renderer"), RenderCurrentSpell::renderCurrentSpell));
    }
}
