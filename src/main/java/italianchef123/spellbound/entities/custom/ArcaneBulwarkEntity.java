package italianchef123.spellbound.entities.custom;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class ArcaneBulwarkEntity extends AnimalEntity {
    private final Map<ProjectileEntity, Integer> recentlyReflected = new HashMap<>();
    private int ticksRemaining = 100;
    private int reflectionsRemaining = 8;

    public ArcaneBulwarkEntity(EntityType<? extends AnimalEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    public void travel(Vec3d movementInput) {

    }

    @Override
    public boolean isInvulnerable() {
        return true;
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean collidesWith(Entity other) {
        return false;
    }

    @Override
    public boolean hasNoGravity() {
        return true;
    }

    @Override
    public Box getBoundingBox(EntityPose pose) {
        double x = this.getX();
        double y = this.getY();
        double z = this.getZ();
        return new Box(x, y, z, x + 0.1, y + 0.1, z + 0.1);
    }

    public static DefaultAttributeContainer.Builder createArcaneBulwarkAttributes() {
        return MobEntity.createMobAttributes()
            .add(EntityAttributes.GENERIC_MAX_HEALTH, 20.0)
            .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.0);
    }

    @Override
    public @Nullable PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    public void reflectProjectiles() {
        List<ProjectileEntity> projectiles = this.getWorld().getEntitiesByClass(ProjectileEntity.class, this.getBoundingBox().expand(3), e -> true);
        for (ProjectileEntity projectile : projectiles) {
            if (recentlyReflected.containsKey(projectile)) continue;

            Vec3d start = projectile.getPos().subtract(projectile.getVelocity());
            Vec3d end = projectile.getPos();

            Vec3d normal = getShieldNormal(start, end);
            if (normal != null) {
                reflectProjectile(projectile, normal);
                recentlyReflected.put(projectile, 20);
            }
        }
        Iterator<Map.Entry<ProjectileEntity, Integer>> iterator = recentlyReflected.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<ProjectileEntity, Integer> entry = iterator.next();
            int ticksLeft = entry.getValue() - 1;
            if (ticksLeft <= 0) {
                iterator.remove();
            } else {
                entry.setValue(ticksLeft);
            }
        }
    }

    private Vec3d getShieldNormal(Vec3d start, Vec3d end) {
        Box mainBox = new Box(
            this.getX() - 1.25, this.getY(), this.getZ() - 0.1,
            this.getX() + 1.25, this.getY() + 2.5, this.getZ() + 0.1
        );
        Box sideLeft = new Box(
            this.getX() - 1.5, this.getY(), this.getZ() - 0.3,
            this.getX() - 1.25, this.getY() + 2.5, this.getZ() + 0.3
        );
        Box sideRight = new Box(
            this.getX() + 1.25, this.getY(), this.getZ() - 0.3,
            this.getX() + 1.5, this.getY() + 2.5, this.getZ() + 0.3
        );

        if (mainBox.raycast(start, end).isPresent()) return new Vec3d(0, 0, -1);
        if (sideLeft.raycast(start, end).isPresent()) return new Vec3d(-0.5, 0, -0.866).normalize();
        if (sideRight.raycast(start, end).isPresent()) return new Vec3d(0.5, 0, -0.866).normalize();

        return null;
    }

    private void reflectProjectile(ProjectileEntity projectile, Vec3d normal) {
        Vec3d velocity = projectile.getVelocity();
        Vec3d reflected = velocity.subtract(normal.multiply(2 * velocity.dotProduct(normal)));

        if (projectile instanceof ExplosionlessFireball fireball) {
            double magnitude = Math.sqrt(Math.pow(reflected.x, 2) + Math.pow(reflected.y, 2) + Math.pow(reflected.z, 2));
            fireball.powerX = reflected.x / (magnitude * 10);
            fireball.powerY = reflected.y / (magnitude * 10);
            fireball.powerZ = reflected.z / (magnitude * 10);
        }

        projectile.setVelocity(reflected);
        projectile.setNoGravity(true);

        this.getWorld().playSound(
            null,
            projectile.getX(), projectile.getY(), projectile.getZ(),
            SoundEvents.ITEM_SHIELD_BLOCK,
            SoundCategory.BLOCKS,
            1.0f, 1.0f
        );

        this.getWorld().playSound(
            null,
            projectile.getX(), projectile.getY(), projectile.getZ(),
            SoundEvents.BLOCK_AMETHYST_BLOCK_HIT,
            SoundCategory.BLOCKS,
            1.0f, 1.0f
        );

        if (this.getWorld().isClient) {
            this.getWorld().addParticle(
                ParticleTypes.ENCHANTED_HIT,
                projectile.getX(), projectile.getY(), projectile.getZ(),
                0, 0, 0
            );
        }

        reflectionsRemaining--;
        if (reflectionsRemaining <= 0) {
            this.getWorld().playSound(null,
                this.getX(), this.getY(), this.getZ(),
                SoundEvents.BLOCK_GRASS_BREAK,
                SoundCategory.BLOCKS,
                1.0f, 1.0f);

            this.remove(RemovalReason.KILLED);
        }
    }

    @Override
    public void tick() {
        super.tick();

        reflectProjectiles();
        ticksRemaining--;
        if (ticksRemaining <= 0) {
            this.remove(RemovalReason.DISCARDED);
        }

        if (ticksRemaining == 99) {
            this.getWorld().playSound(null, this.getBlockPos(), SoundEvents.BLOCK_BEACON_AMBIENT, SoundCategory.PLAYERS, 1.0f, 0.8f);
        }
        if (!this.getWorld().isClient()) {
            ((ServerWorld) this.getWorld()).spawnParticles(
                ParticleTypes.ENCHANT,
                this.getX() + ((random.nextDouble() - 0.5) * 5),
                this.getY() + (random.nextDouble() * 2.5),
                this.getZ() + ((random.nextDouble() - 0.5) * 5),
                7,
                (random.nextDouble() - 0.5) * 0.1,
                random.nextDouble() * 0.05,
                (random.nextDouble() - 0.5) * 0.1,
                0.05
            );
        }
    }
}
