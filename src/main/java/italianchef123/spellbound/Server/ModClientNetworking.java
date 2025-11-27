package italianchef123.spellbound.Server;

import italianchef123.spellbound.Items.Wand;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class ModClientNetworking {
    public static void initialise() {
        ClientPlayNetworking.registerGlobalReceiver(SyncManaPacket.ID, (client, handler, buf, responseSender) -> SyncManaPacket.receive(client, buf));
        ClientPlayNetworking.registerGlobalReceiver(
            TeleportDataSyncS2CPacket.ID,
            (client, handler, buf, responseSender) -> TeleportDataSyncS2CPacket.receive(client, buf, responseSender)
        );
        assert SyncMaxManaPacket.ID != null;
        ClientPlayNetworking.registerGlobalReceiver(
            SyncMaxManaPacket.ID,
            (client, handler, buf, responseSender) -> SyncMaxManaPacket.receive(client, buf)
        );
        assert SyncManaRegenPacket.ID != null;
        ClientPlayNetworking.registerGlobalReceiver(
            SyncManaRegenPacket.ID,
            (client, handler, buf, responseSender) -> SyncManaRegenPacket.receive(client, buf)
        );

        ClientPlayNetworking.registerGlobalReceiver(
            MasteredAdvancementsS2CPacket.ID,
            (client, handler, buf, responseSender) -> MasteredAdvancementsS2CPacket.receive(client, buf)
        );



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
    }
}
