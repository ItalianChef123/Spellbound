package italianchef123.spellbound.Server;

public class SyncManaPacket {
    public static void send(net.minecraft.server.network.ServerPlayerEntity player) {
        if (player instanceof ManaAcessor accessor) {
            ManaPayload payload = new ManaPayload(player.getBlockPos(), accessor.getMana());
            net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking.send(player, payload);
        }
    }
}
