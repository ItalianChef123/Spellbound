package italianchef123.spellbound;

import italianchef123.spellbound.Server.SyncManaPacket;
import italianchef123.spellbound.blocks.MagicWorkbenchScreen;
import italianchef123.spellbound.blocks.ModScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

@Environment(EnvType.CLIENT)
public class SpellboundClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(SyncManaPacket.ID, (client, handler, buf, responseSender) -> {
            SyncManaPacket.receive(client, buf, responseSender);
        });

        HandledScreens.register(ModScreenHandlers.MAGIC_WORKBENCH_SCREEN_HANDLER, MagicWorkbenchScreen::new);
    }
}
