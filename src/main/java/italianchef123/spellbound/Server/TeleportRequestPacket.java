package italianchef123.spellbound.Server;

import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

import java.util.Map;
import java.util.WeakHashMap;

public class TeleportRequestPacket {
    public static final Identifier ID = new Identifier("spellbound", "teleport_request");
    private static final Map<ServerPlayerEntity, TeleportData> activeTeleports = new WeakHashMap<>();


    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> activeTeleports.entrySet().removeIf(entry -> {
            ServerPlayerEntity player = entry.getKey();
            TeleportData data = entry.getValue();

            Identifier currentDim = player.getWorld().getRegistryKey().getValue();
            if (!currentDim.equals(data.dimension)) {
                return true;
            }

            if (!player.getPos().equals(data.originalLocation)) {
                return true;
            }

            data.ticksRemaining--;

            if (data.ticksRemaining <= 0) {
                server.execute(() -> player.requestTeleport(data.location.x, data.location.y, data.location.z));
                return true;
            }

            return false;
        }));
    }

    public static void sendToServer(Vec3d pos) {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeDouble(pos.x);
        buf.writeDouble(pos.y);
        buf.writeDouble(pos.z);

        ClientPlayNetworking.send(ID, buf);
    }

    public static void register() {
        ServerPlayNetworking.registerGlobalReceiver(ID, (server, player, handler, buf, responseSender) -> {
            double x = buf.readDouble();
            double y = buf.readDouble();
            double z = buf.readDouble();

            server.execute(() -> {
                Vec3d target = new Vec3d(x, y, z);
                Vec3d original = player.getPos();
                Identifier dimension = player.getWorld().getRegistryKey().getValue();

                activeTeleports.put(player, new TeleportData(target, original, dimension, 200));
            });
        });
    }

    private static class TeleportData {
        final Vec3d originalLocation;
        final Vec3d location;
        final Identifier dimension;
        int ticksRemaining;

        TeleportData(Vec3d location, Vec3d originalLocation, Identifier dimension, int ticksRemaining) {
            this.location = location;
            this.originalLocation = originalLocation;
            this.dimension = dimension;
            this.ticksRemaining = ticksRemaining;
        }
    }
}
