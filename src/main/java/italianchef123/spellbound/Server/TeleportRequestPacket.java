package italianchef123.spellbound.Server;

import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.util.math.random.Random;
import java.util.*;

public class TeleportRequestPacket {
    public static final Identifier ID = new Identifier("spellbound", "teleport_request");
    private static final Map<ServerPlayerEntity, TeleportData> activeTeleports = new WeakHashMap<>();
    private static final List<DefaultParticleType> particles = List.of(ParticleTypes.ENCHANTED_HIT, ParticleTypes.GLOW, ParticleTypes.ELECTRIC_SPARK, ParticleTypes.END_ROD);

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> activeTeleports.entrySet().removeIf(entry -> {
            ServerPlayerEntity player = entry.getKey();
            TeleportData data = entry.getValue();

            Identifier currentDim = player.getWorld().getRegistryKey().getValue();
            if (!currentDim.equals(data.dimension)) return true;

            if (!player.getPos().equals(data.originalLocation)) {
                ServerWorld world = (ServerWorld) player.getWorld();
                Random rand = world.getRandom();
                int cancelParticles = 60;
                double radius = 2.0;

                for (int i = 0; i < cancelParticles; i++) {
                    double angle = 2 * Math.PI * i / cancelParticles;
                    double xOffset = Math.cos(angle) * radius;
                    double zOffset = Math.sin(angle) * radius;
                    world.spawnParticles(ParticleTypes.SMOKE, data.originalLocation.x + xOffset, data.originalLocation.y + 0.2 + rand.nextDouble(), data.originalLocation.z + zOffset, 1, 0.02, 0.02, 0.02, 0.01);
                }
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BLOCK_GLASS_BREAK, SoundCategory.PLAYERS, 1.0f, 1.0f);
                return true;
            }

            ServerWorld world = (ServerWorld) player.getWorld();
            Random rand = world.getRandom();
            int totalTicks = 200;
            double progress = 1.0 - (double) data.ticksRemaining / totalTicks;

            double radius = 1.2;
            int pointsPerRing = 40;

            double maxHeight = 3.0 * progress;
            for (double layer = 0; layer < maxHeight; layer += 0.25) {
                double y = player.getY() + layer;
                double rotation = layer * 1.5;
                for (int i = 0; i < pointsPerRing; i++) {
                    double angle = 2 * Math.PI * i / pointsPerRing + rotation;
                    double xOffset = Math.cos(angle) * radius;
                    double zOffset = Math.sin(angle) * radius;
                    DefaultParticleType particle = particles.get(rand.nextInt(particles.size()));
                    world.spawnParticles(particle, player.getX() + xOffset, y, player.getZ() + zOffset, 1, 0, 0, 0, 0.02);
                }
            }

            int contractTicks = 20;
            if (data.ticksRemaining <= contractTicks) {
                int contractPoints = 120;
                double maxContractRadius = 6.0;

                for (int i = 0; i < contractPoints; i++) {
                    double angle = 2 * Math.PI * i / contractPoints;
                    double startX = player.getX() + Math.cos(angle) * maxContractRadius;
                    double startZ = player.getZ() + Math.sin(angle) * maxContractRadius;
                    double startY = player.getY() + 1;

                    double velocityX = player.getX() - startX;
                    double velocityZ = player.getZ() - startZ;
                    double velocityY = 0;

                    DefaultParticleType particle = particles.get(rand.nextInt(particles.size()));
                    world.spawnParticles(particle, startX, startY, startZ, 1, velocityX / contractTicks, velocityY, velocityZ / contractTicks, 0.05);
                }
            }

            data.ticksRemaining--;

            if (data.ticksRemaining <= 0) {
                server.execute(() -> {
                    player.requestTeleport(data.location.x, data.location.y, data.location.z);
                    ServerWorld destWorld = (ServerWorld) player.getWorld();
                    Random rand2 = destWorld.getRandom();
                    double ringRadius = 2.5;
                    int ringPoints = 60;
                    for (int i = 0; i < ringPoints; i++) {
                        double angle = 2 * Math.PI * i / ringPoints;
                        double xOffset = Math.cos(angle) * ringRadius;
                        double zOffset = Math.sin(angle) * ringRadius;
                        DefaultParticleType particle = particles.get(rand2.nextInt(particles.size()));
                        destWorld.spawnParticles(particle, data.location.x + xOffset, data.location.y + 0.1, data.location.z + zOffset, 2, 0.05, 0.0, 0.05, 0.01);
                    }
                    destWorld.spawnParticles(ParticleTypes.GLOW, data.location.x, data.location.y + 0.2, data.location.z, 80, 0.5, 0.1, 0.5, 0.02);
                    destWorld.spawnParticles(ParticleTypes.END_ROD, data.location.x, data.location.y + 0.2, data.location.z, 40, 0.3, 0.1, 0.3, 0.01);
                    destWorld.spawnParticles(ParticleTypes.ENCHANT, data.location.x, data.location.y + 0.2, data.location.z, 100, 0.5, 0.1, 0.5, 0.05);
                });
                ManaManager.addMana(player, -50);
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
