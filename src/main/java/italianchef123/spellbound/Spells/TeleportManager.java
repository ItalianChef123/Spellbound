package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.TeleportDataSyncS2CPacket;
import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

import java.util.Map;
import java.util.WeakHashMap;

public class TeleportManager {
    private static final Map<ServerPlayerEntity, TeleportData> activeTeleports = new WeakHashMap<>();

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> activeTeleports.entrySet().removeIf(entry -> {
            ServerPlayerEntity player = entry.getKey();
            TeleportData data = entry.getValue();

            Identifier currentDim = player.getWorld().getRegistryKey().getValue();
            if (!currentDim.equals(data.dimension)) {
                return true;
            }

            // Cancel if player moved
            if (!player.getPos().equals(data.location)) {
                return true;
            }

            // Countdown
            data.ticksRemaining--;

            if (data.ticksRemaining <= 0) {
                PlayerTeleportData.addTeleportLocation(
                    (IEntityDataSaver) player,
                    data.location,
                    data.name,
                    player.getWorld()
                );

                TeleportDataSyncS2CPacket.send(player);

                return true;
            }

            return false;
        }));
    }

    public static void scheduleTeleport(ServerPlayerEntity player, Vec3d location, String name) {
        Identifier dimension = player.getWorld().getRegistryKey().getValue();
        TeleportData data = new TeleportData(location, name, dimension);
        activeTeleports.put(player, data);
    }

    private static class TeleportData {
        final Vec3d location;
        final String name;
        final Identifier dimension;
        int ticksRemaining = 100;

        TeleportData(Vec3d location, String name, Identifier dimension) {
            this.location = location;
            this.name = name;
            this.dimension = dimension;
        }
    }
}
