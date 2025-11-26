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
        if (player instanceof ManaAcessor accessor) {
            PacketByteBuf buf = new PacketByteBuf(new PacketByteBuf(Unpooled.buffer()));
            buf.writeInt(accessor.getMaxMana());
            System.out.println("[Spellbound] SyncMaxManaPacket sending maxMana=" + accessor.getMaxMana() + " to " + player.getName().getString());
            assert ID != null;
            ServerPlayNetworking.send(player, ID, buf);
        }
    }

    public static void receive(MinecraftClient client, PacketByteBuf buf) {
        int maxMana = buf.readInt();
        System.out.println("[Spellbound][Client] Received SyncMaxManaPacket: maxMana=" + maxMana);
        client.execute(() -> {
            if (client.player instanceof ManaAcessor accessor) {
                accessor.setMaxMana(maxMana);
                System.out.println("[Spellbound][Client] Set client maxMana to " + accessor.getMaxMana());
            }
        });
    }
}
