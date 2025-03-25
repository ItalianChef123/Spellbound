package italianchef123.spellbound.Server;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class ModPayloads {
    public static void registerPayloads() {
        PayloadTypeRegistry.playC2S().register(ManaPayload.ID, ManaPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(ManaPayload.ID, ManaPayload.CODEC);
    }
}
