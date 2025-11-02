package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.TeleportDataSyncS2CPacket;
import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

import java.util.Map;
import java.util.WeakHashMap;

public class TeleportManager {
    private static final Map<ServerPlayerEntity, TeleportData> activeTeleports = new WeakHashMap<>();
    private static String waypointName;

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (Map.Entry<ServerPlayerEntity, TeleportData> entry : activeTeleports.entrySet()) {
                ServerPlayerEntity player = entry.getKey();
                TeleportData data = entry.getValue();

                if (data.ticksRemaining <= 0) {
                    continue;
                }

                if (!player.getPos().equals(data.location)) {
                    data.ticksRemaining = 0;
                    continue;
                }

                data.ticksRemaining--;

                if (data.ticksRemaining == 0) {
                    PlayerTeleportData.addTeleportLocation((IEntityDataSaver) player, data.location, waypointName);
                    TeleportDataSyncS2CPacket.send(player);
                }
            }
        });
    }

    public static void scheduleTeleport(ServerPlayerEntity player, Vec3d location, String name) {
        TeleportData data = activeTeleports.computeIfAbsent(player, p -> new TeleportData(location));
        waypointName = name;
        data.location = location;
        data.ticksRemaining = 100;
    }

    private static class TeleportData {
        Vec3d location;
        int ticksRemaining;

        TeleportData(Vec3d location) {
            this.location = location;
            this.ticksRemaining = 100;
        }
    }
}
