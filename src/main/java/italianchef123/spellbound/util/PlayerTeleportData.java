package italianchef123.spellbound.util;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import java.util.List;

public class PlayerTeleportData {
    private static final String TELEPORT_LIST_KEY = "teleport_locations";

    public static void addTeleportLocation(IEntityDataSaver saver, Vec3d pos, String name) {
        NbtCompound data = saver.getPersistentData();

        NbtList list = data.getList(TELEPORT_LIST_KEY, 10);
        NbtCompound entry = new NbtCompound();
        entry.putString("name", name);
        entry.putDouble("x", pos.x);
        entry.putDouble("y", pos.y);
        entry.putDouble("z", pos.z);
        list.add(entry);

        data.put(TELEPORT_LIST_KEY, list);
    }

    public static List<Waypoint> getTeleportLocations(IEntityDataSaver saver) {
        NbtCompound data = saver.getPersistentData();
        NbtList list = data.getList(TELEPORT_LIST_KEY, 10);

        List<Waypoint> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            NbtCompound entry = list.getCompound(i);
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

    public static void clearTeleportLocations(IEntityDataSaver saver) {
        NbtCompound data = saver.getPersistentData();
        data.remove(TELEPORT_LIST_KEY);
    }
}
