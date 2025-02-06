package italianchef123.spellbound;

import italianchef123.spellbound.Server.SyncManaPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class SpellboundClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(SyncManaPacket.ID, (client, handler, buf, responseSender) -> {
            SyncManaPacket.receive(client, buf, responseSender);
        });
    }
}
