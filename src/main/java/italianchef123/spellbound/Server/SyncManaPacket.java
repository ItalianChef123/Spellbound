package italianchef123.spellbound.Server;

import io.netty.buffer.Unpooled;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public class SyncManaPacket {
    public static final Identifier ID = new Identifier("spellbound", "sync_mana");

    public static void send(net.minecraft.server.network.ServerPlayerEntity player) {
        if (player instanceof ManaAccessor accessor) {
            PacketByteBuf buf = new PacketByteBuf(new PacketByteBuf(Unpooled.buffer()));
            buf.writeFloat(accessor.getMana());

            net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking.send(player, ID, buf);
        }
    }

    public static void receive(MinecraftClient client, PacketByteBuf buf) {
        float mana = buf.readFloat();
        client.execute(() -> {
            if (client.player instanceof ManaAccessor accessor) {
                accessor.setMana(mana);
            }
        });
    }
}
