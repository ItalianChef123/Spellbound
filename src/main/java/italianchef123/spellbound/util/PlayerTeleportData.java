package italianchef123.spellbound.util;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import java.util.List;

public class PlayerTeleportData {
    private static final String TELEPORT_LIST_KEY = "teleport_locations";

    public static void addTeleportLocation(IEntityDataSaver saver, Vec3d pos) {
        NbtCompound data = saver.getPersistentData();
        System.out.println(data);

        NbtList list = data.getList(TELEPORT_LIST_KEY, 10);
        System.out.println(list);
        NbtCompound entry = new NbtCompound();
        entry.putDouble("x", pos.x);
        entry.putDouble("y", pos.y);
        entry.putDouble("z", pos.z);
        list.add(entry);

        data.put(TELEPORT_LIST_KEY, list);
    }

    public static List<Vec3d> getTeleportLocations(IEntityDataSaver saver) {
        NbtCompound data = saver.getPersistentData();
        System.out.println(data);
        NbtList list = data.getList(TELEPORT_LIST_KEY, 10);
        System.out.println(list);

        List<Vec3d> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            NbtCompound entry = list.getCompound(i);
            result.add(new Vec3d(
                entry.getDouble("x"),
                entry.getDouble("y"),
                entry.getDouble("z")
            ));
        }
        System.out.println(result);
        return result;
    }

    public static void clearTeleportLocations(IEntityDataSaver saver) {
        NbtCompound data = saver.getPersistentData();
        data.remove(TELEPORT_LIST_KEY);
    }
}
