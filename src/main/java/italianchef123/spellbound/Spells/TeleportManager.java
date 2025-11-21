package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import italianchef123.spellbound.Server.TeleportDataSyncS2CPacket;
import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.random.Random;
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

            if (!player.getPos().equals(data.location)) {
                if (player.getWorld() instanceof ServerWorld world) {
                    Random rand = world.getRandom();
                    int cancelParticles = 60;
                    double radius = 2.0;
                    for (int i = 0; i < cancelParticles; i++) {
                        double angle = 2 * Math.PI * i / cancelParticles;
                        double xOffset = Math.cos(angle) * radius;
                        double zOffset = Math.sin(angle) * radius;
                        world.spawnParticles(ParticleTypes.SMOKE, data.location.x + xOffset, data.location.y + 0.2 + rand.nextDouble(), data.location.z + zOffset, 1, 0.02, 0.02, 0.02, 0.01);
                    }
                    world.playSound(null, data.location.x, data.location.y, data.location.z, SoundEvents.BLOCK_GLASS_BREAK, SoundCategory.PLAYERS, 1.0f, 1.0f);
                }
                return true;
            }

            if (player.getWorld() instanceof ServerWorld world) {
                double radius = 2.0;
                int pointsPerRing = 40;
                double y = player.getY();

                for (int i = 0; i < pointsPerRing; i++) {
                    double angle = 2 * Math.PI * i / pointsPerRing;
                    double xOffset = Math.cos(angle) * radius;
                    double zOffset = Math.sin(angle) * radius;
                    world.spawnParticles(ParticleTypes.ENCHANTED_HIT, player.getX() + xOffset, y + 1.0, player.getZ() + zOffset, 1, -xOffset*0.05, 0, -zOffset*0.05, 0.01);
                }

                world.spawnParticles(ParticleTypes.GLOW, player.getX(), y + 1.0, player.getZ(), 10, 0.3, 0.3, 0.3, 0.02);
                world.spawnParticles(ParticleTypes.END_ROD, player.getX(), y + 1.0, player.getZ(), 8, 0.2, 0.2, 0.2, 0.01);
            }

            data.ticksRemaining--;

            if (data.ticksRemaining <= 0) {
                if (player.getWorld() instanceof ServerWorld world) {
                    double radius = 2.5;
                    int ringPoints = 60;
                    for (int i = 0; i < ringPoints; i++) {
                        double angle = 2 * Math.PI * i / ringPoints;
                        double xOffset = Math.cos(angle) * radius;
                        double zOffset = Math.sin(angle) * radius;
                        world.spawnParticles(ParticleTypes.ENCHANTED_HIT, data.location.x + xOffset, data.location.y + 0.1, data.location.z + zOffset, 2, 0.05, 0.05, 0.05, 0.02);
                    }
                    world.spawnParticles(ParticleTypes.GLOW, data.location.x, data.location.y + 0.5, data.location.z, 50, 0.5, 0.5, 0.5, 0.05);
                    world.spawnParticles(ParticleTypes.END_ROD, data.location.x, data.location.y + 0.5, data.location.z, 40, 0.3, 0.3, 0.3, 0.02);
                }

                PlayerTeleportData.addTeleportLocation((IEntityDataSaver) player, data.location, data.name, player.getWorld());
                ManaManager.addMana(player, -100);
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

        if (player.getWorld() instanceof ServerWorld world) {
            int ringPoints = 60;
            double ringRadius = 2.0;
            for (int i = 0; i < ringPoints; i++) {
                double angle = 2 * Math.PI * i / ringPoints;
                double xOffset = Math.cos(angle) * ringRadius;
                double zOffset = Math.sin(angle) * ringRadius;
                world.spawnParticles(ParticleTypes.ENCHANTED_HIT, location.x + xOffset, location.y + 0.1, location.z + zOffset, 2, 0.05, 0.05, 0.05, 0.02);
            }

            world.spawnParticles(ParticleTypes.GLOW, location.x, location.y + 0.5, location.z, 50, 0.5, 0.5, 0.5, 0.05);
            world.spawnParticles(ParticleTypes.END_ROD, location.x, location.y + 0.5, location.z, 40, 0.3, 0.3, 0.3, 0.02);
        }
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
