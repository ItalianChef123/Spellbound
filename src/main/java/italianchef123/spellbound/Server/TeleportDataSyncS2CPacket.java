package italianchef123.spellbound.Server;

import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.List;

public class TeleportDataSyncS2CPacket {
    public static final Identifier ID = new Identifier("spellbound", "sync_teleport_data");

    public static void send(ServerPlayerEntity player) {
        if (player instanceof IEntityDataSaver saver) {
            List<Vec3d> locations = PlayerTeleportData.getTeleportLocations(saver);
            PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
            buf.writeInt(locations.size());
            for (Vec3d pos : locations) {
                buf.writeDouble(pos.x);
                buf.writeDouble(pos.y);
                buf.writeDouble(pos.z);
            }
            ServerPlayNetworking.send(player, ID, buf);
        }
    }

    public static void receive(MinecraftClient client, PacketByteBuf buf, PacketSender responseSender) {
        int size = buf.readInt();
        List<Vec3d> locations = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            double x = buf.readDouble();
            double y = buf.readDouble();
            double z = buf.readDouble();
            locations.add(new Vec3d(x, y, z));
        }

        client.execute(() -> {
            if (client.player instanceof IEntityDataSaver saver) {
                PlayerTeleportData.clearTeleportLocations(saver);
                for (Vec3d loc : locations) {
                    PlayerTeleportData.addTeleportLocation(saver, loc);
                }
                System.out.println("Synced teleport locations: " + locations);
            }
        });
    }
}
