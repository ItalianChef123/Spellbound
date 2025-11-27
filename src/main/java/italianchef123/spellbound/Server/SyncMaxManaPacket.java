package italianchef123.spellbound.Server;

import io.netty.buffer.Unpooled;
import italianchef123.spellbound.Spellbound;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public class SyncMaxManaPacket {
    public static final Identifier ID = Identifier.of(Spellbound.MOD_ID, "sync_max_mana");

    public static void send(ServerPlayerEntity player) {
        if (player instanceof ManaAccessor accessor) {
            PacketByteBuf buf = new PacketByteBuf(new PacketByteBuf(Unpooled.buffer()));
            buf.writeInt(accessor.getMaxMana());
            assert ID != null;
            ServerPlayNetworking.send(player, ID, buf);
        }
    }

    public static void receive(MinecraftClient client, PacketByteBuf buf) {
        int maxMana = buf.readInt();
        client.execute(() -> {
            if (client.player instanceof ManaAccessor accessor) {
                accessor.setMaxMana(maxMana);
            }
        });
    }
}
