package italianchef123.spellbound.Server;

import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.ints.IntList;
import italianchef123.spellbound.Spellbound;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public class SyncManaRegenPacket {
    public static final Identifier ID = Identifier.of(Spellbound.MOD_ID, "sync_mana_regen");

    public static void send(ServerPlayerEntity player) {
        if (player instanceof ManaAccessor accessor) {
            PacketByteBuf buf = new PacketByteBuf(new PacketByteBuf(Unpooled.buffer()));
            buf.writeIntList(accessor.getManaRegen());
            assert ID != null;
            ServerPlayNetworking.send(player, ID, buf);
        }
    }

    public static void receive(MinecraftClient client, PacketByteBuf buf) {
        IntList regenList = buf.readIntList();
        int manaRegenAmount = regenList.getInt(0);
        int manaRegenFrequency = regenList.getInt(1);
        client.execute(() -> {
            if (client.player instanceof ManaAccessor accessor) {
                accessor.setManaRegen(manaRegenAmount, manaRegenFrequency);
            }
        });
    }
}
