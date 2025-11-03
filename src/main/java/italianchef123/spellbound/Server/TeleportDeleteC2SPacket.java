package italianchef123.spellbound.Server;

import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public class TeleportDeleteC2SPacket {
    public static final Identifier ID = new Identifier("spellbound", "teleport_delete");

    public static void sendToServer(String name) {
        PacketByteBuf buf = new PacketByteBuf(io.netty.buffer.Unpooled.buffer());
        buf.writeString(name);
        net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(ID, buf);
    }

    public static void register() {
        ServerPlayNetworking.registerGlobalReceiver(ID, (server, player, handler, buf, responseSender) -> {
            String name = buf.readString();
            server.execute(() -> {
                if (player instanceof IEntityDataSaver saver) {
                    PlayerTeleportData.removeTeleportLocation(saver, name, player);
                }
            });
        });
    }
}
