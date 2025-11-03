package italianchef123.spellbound.Server;

import italianchef123.spellbound.screen.TeleportScreen;
import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import io.netty.buffer.Unpooled;
import italianchef123.spellbound.util.Waypoint;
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
            PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());

            Identifier dimId = player.getWorld().getRegistryKey().getValue();
            List<Waypoint> locations = PlayerTeleportData.getTeleportLocations(saver, player.getWorld());

            buf.writeIdentifier(dimId);

            buf.writeInt(locations.size());
            for (Waypoint waypoint : locations) {
                buf.writeDouble(waypoint.pos().x);
                buf.writeDouble(waypoint.pos().y);
                buf.writeDouble(waypoint.pos().z);
                buf.writeString(waypoint.name());
            }

            ServerPlayNetworking.send(player, ID, buf);
        }
    }


    public static void receive(MinecraftClient client, PacketByteBuf buf, PacketSender responseSender) {
        Identifier dimId = buf.readIdentifier();

        int size = buf.readInt();
        List<Waypoint> locations = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            double x = buf.readDouble();
            double y = buf.readDouble();
            double z = buf.readDouble();
            String name = buf.readString(32767);
            locations.add(new Waypoint(name, new Vec3d(x, y, z)));
        }

        client.execute(() -> {
            if (client.player instanceof IEntityDataSaver saver) {
                PlayerTeleportData.clearTeleportLocations(saver, client.player.getWorld());
                for (Waypoint waypoint : locations) {
                    PlayerTeleportData.addTeleportLocation(saver, waypoint.pos(), waypoint.name(), client.player.getWorld());
                }
            }

            if (client.currentScreen instanceof TeleportScreen screen) {
                screen.init();
            }

            System.out.println("[Client] Synced " + locations.size() + " teleports for " + dimId);
        });
    }
}
