package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChainLightning extends Spell {
    public static Map<Integer, Float> conductingEntities = new HashMap<>();
    public static List<Entity> recentlyConductedEntities = new ArrayList<>();
    public static Map<Map<Integer, Integer>, Integer> conductingEntityPairs = new HashMap<>();

    public ChainLightning(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            for (Entity entity : getConductingEntities(player)) {
                conductingEntities.put(entity.getId(), 1.0f);
            }
            ManaManager.addMana(player, -manaCost);
        }
    }

    public static List<Entity> getConductingEntities(LivingEntity entity) {
        double radius = 7;
        Vec3d pos = entity.getPos();
        Box box = new Box(
            pos.x - radius, pos.y - radius, pos.z - radius,
            pos.x + radius, pos.y + radius, pos.z + radius
        );

        List<Entity> entities = entity.getWorld()
            .getOtherEntities(entity, box)
            .stream()
            .filter(e -> e instanceof LivingEntity && !(recentlyConductedEntities.contains(e)))
            .toList();

        List<Entity> entitiesWithinSphere = new ArrayList<>();
        for (Entity entity1 : entities) {
            double distance = getDistance(entity, entity1);
            if (distance <= radius) {
                entitiesWithinSphere.add(entity1);
            }
        }
        return entitiesWithinSphere;
    }

    private static double getDistance(Entity e1, Entity e2) {
        double x_dist = Math.abs(e1.getX() - e2.getX());
        double y_dist = Math.abs(e1.getY() - e2.getY());
        double z_dist = Math.abs(e1.getZ() - e2.getZ());

        return Math.sqrt(Math.pow(x_dist, 2) + Math.pow(y_dist, 2) + Math.pow(z_dist, 2));
    }
}
