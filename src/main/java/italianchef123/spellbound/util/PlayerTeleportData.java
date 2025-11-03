package italianchef123.spellbound.util;

import italianchef123.spellbound.Server.TeleportDataSyncS2CPacket;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class PlayerTeleportData {
    private static final String TELEPORT_LIST_KEY = "teleport_locations";

    public static void addTeleportLocation(IEntityDataSaver saver, Vec3d pos, String name, World world) {
        NbtCompound data = saver.getPersistentData();
        NbtCompound allTeleports = data.getCompound(TELEPORT_LIST_KEY);

        String dimId = world.getRegistryKey().getValue().toString(); // e.g. minecraft:the_nether
        NbtList dimList = allTeleports.getList(dimId, 10);

        NbtCompound entry = new NbtCompound();
        entry.putString("name", name);
        entry.putDouble("x", pos.x);
        entry.putDouble("y", pos.y);
        entry.putDouble("z", pos.z);

        dimList.add(entry);
        allTeleports.put(dimId, dimList);
        data.put(TELEPORT_LIST_KEY, allTeleports);
    }

    public static List<Waypoint> getTeleportLocations(IEntityDataSaver saver, World world) {
        NbtCompound data = saver.getPersistentData();
        NbtCompound allTeleports = data.getCompound(TELEPORT_LIST_KEY);

        String dimId = world.getRegistryKey().getValue().toString();
        NbtList dimList = allTeleports.getList(dimId, 10);

        List<Waypoint> result = new ArrayList<>();
        for (int i = 0; i < dimList.size(); i++) {
            NbtCompound entry = dimList.getCompound(i);
            String name = entry.getString("name");
            Vec3d pos = new Vec3d(
                entry.getDouble("x"),
                entry.getDouble("y"),
                entry.getDouble("z")
            );
            result.add(new Waypoint(name, pos));
        }
        return result;
    }

    public static void removeTeleportLocation(IEntityDataSaver saver, String name, PlayerEntity player) {
        NbtCompound data = saver.getPersistentData();
        NbtCompound allTeleports = data.getCompound(TELEPORT_LIST_KEY);

        String dimId = player.getWorld().getRegistryKey().getValue().toString();
        NbtList dimList = allTeleports.getList(dimId, 10);

        boolean removed = false;
        for (int i = 0; i < dimList.size(); i++) {
            NbtCompound entry = dimList.getCompound(i);
            if (entry.getString("name").equals(name)) {
                dimList.remove(i);
                removed = true;
                break;
            }
        }

        if (removed) {
            allTeleports.put(dimId, dimList);
            data.put(TELEPORT_LIST_KEY, allTeleports);
            saver.setPersistentData(data);

            if (player instanceof ServerPlayerEntity serverPlayer) {
                TeleportDataSyncS2CPacket.send(serverPlayer);
            }

            System.out.println("[Server] Removed teleport '" + name + "' from " + dimId);
        } else {
            System.out.println("[Server] No teleport found with name '" + name + "' in " + dimId);
        }
    }


    public static void clearTeleportLocations(IEntityDataSaver saver, World world) {
        NbtCompound data = saver.getPersistentData();
        NbtCompound allTeleports = data.getCompound(TELEPORT_LIST_KEY);

        String dimId = world.getRegistryKey().getValue().toString();
        allTeleports.remove(dimId);
        data.put(TELEPORT_LIST_KEY, allTeleports);
    }
}
