package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

import java.util.List;
import java.util.Objects;

public class FrostBreath extends Spell {
    public FrostBreath(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (ManaManager.getMana(player) >= manaCost) {
            Vec3d origin = player.getPos().add(0, player.getStandingEyeHeight(), 0);
            Vec3d direction = player.getRotationVec(1.0F);
            spawnConeParticles(player.getWorld(), origin, direction, 35.0F, 54);

            if (!player.getWorld().isClient) {
                Box box = new Box(player.getPos(), player.getPos()).expand(5);
                List<Entity> entitiesNearby = player.getWorld().getOtherEntities(null, box, entity -> entity != null && entity.isAlive());
                if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
                for (Entity entity : entitiesNearby) {
                    Vec3d targetPos = entity.getPos();
                    Vec3d relativePos = targetPos.subtract(player.getPos()).normalize();
                    Vec3d damageDirection = player.getRotationVec(1.0F).normalize();
                    double dotProduct = damageDirection.dotProduct(relativePos);
                    double angle = Math.acos(dotProduct) * (180 / Math.PI);
                    int coneAngle = 35;

                    if (angle <= coneAngle) {
                        int currentFrozenTicks = entity.getFrozenTicks();

                        entity.setFrozenTicks(currentFrozenTicks + 20);

                        entity.damage(new DamageSources(Objects.requireNonNull(player.getServer()).getRegistryManager()).create(DamageTypes.FREEZE), 0.1f);
                    }
                }
            }
        }
    }

    private void spawnConeParticles(World world, Vec3d origin, Vec3d direction, float coneAngleDegrees, int count) {
        Random random = world.getRandom();

        direction = direction.normalize();

        double coneAngle = Math.toRadians(coneAngleDegrees);

        double minDistance = 1.0F;
        double maxDistance = 5.0F;

        for (int i = 0; i < count; i++) {
            double theta = coneAngle * (0.5 + random.nextDouble() * 0.5);
            double phi = 2 * Math.PI * random.nextDouble();

            double x = Math.sin(theta) * Math.cos(phi);
            double y = Math.sin(theta) * Math.sin(phi);
            double z = Math.cos(theta);

            Vec3d offset = new Vec3d(x, y, z);

            offset = rotateVectorToDirection(offset, direction);

            double distance = minDistance + (maxDistance - minDistance) * random.nextDouble();
            Vec3d particlePos = origin.add(offset.multiply(distance));

            Vec3d velocity = offset.multiply(0.05 + random.nextDouble() * 0.02);

            world.addParticle(ParticleTypes.SNOWFLAKE, particlePos.x, particlePos.y, particlePos.z, velocity.x, velocity.y, velocity.z);
        }
    }

    public static Vec3d rotateVectorToDirection(Vec3d vector, Vec3d direction) {
        direction = direction.normalize();
        Vec3d zAxis = new Vec3d(0, 0, 1);

        if (direction.equals(zAxis)) {
            return vector;
        } else if (direction.equals(zAxis.negate())) {
            return new Vec3d(vector.x, vector.y, -vector.z);
        }

        Vec3d axis = zAxis.crossProduct(direction).normalize();
        double angle = Math.acos(zAxis.dotProduct(direction));

        return rotateAroundAxis(vector, axis, angle);
    }

    public static Vec3d rotateAroundAxis(Vec3d v, Vec3d axis, double angle) {
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        double dot = axis.dotProduct(v);
        Vec3d cross = axis.crossProduct(v);

        return v.multiply(cos).add(cross.multiply(sin)).add(axis.multiply(dot * (1 - cos)));
    }
}
