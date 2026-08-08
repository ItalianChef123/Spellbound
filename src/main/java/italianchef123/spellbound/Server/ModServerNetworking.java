package italianchef123.spellbound.Server;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.Items.Wand;
import italianchef123.spellbound.Spells.ChainLightning;
import italianchef123.spellbound.Spells.GraveDigger;
import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Vector3f;

import java.util.*;

import static italianchef123.spellbound.Spells.ChainLightning.conductingEntities;
import static italianchef123.spellbound.Spells.ChainLightning.conductingEntityPairs;

public class ModServerNetworking {
    public static void initialize() {
        ServerPlayNetworking.registerGlobalReceiver(SyncManaPacket.ID, (server, player, handler, buf, responseSender) -> SyncManaPacket.receive(MinecraftClient.getInstance(), buf));
        assert SyncMaxManaPacket.ID != null;
        ServerPlayNetworking.registerGlobalReceiver(SyncMaxManaPacket.ID, (server, player, handler, buf, responseSender) -> SyncMaxManaPacket.receive(MinecraftClient.getInstance(), buf));

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            SyncManaPacket.send(player);
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            SyncMaxManaPacket.send(player);
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            SyncManaRegenPacket.send(player);
        });


        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                int regenInterval = ManaManager.getManaRegen(player).getInt(1);
                if (player.getWorld().getTime() % regenInterval != 0) continue;

                boolean holdingWand = player.getMainHandStack().getItem() == ModItems.BASIC_WAND
                    || player.getMainHandStack().getItem() == ModItems.APPRENTICE_WAND
                    || player.getMainHandStack().getItem() == ModItems.ARCANE_WAND
                    || player.getMainHandStack().getItem() == ModItems.RUNIC_WAND
                    || player.getMainHandStack().getItem() == ModItems.DRAGON_WAND;

                if (!holdingWand || !Wand.isPlayerUsing(player)) {
                    ManaManager.addMana(player, ManaManager.getManaRegen(player).getInt(0));
                }
            }

            Wand.tickUsage();
        });


        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            TeleportDataSyncS2CPacket.send(player);
        });

        ServerPlayNetworking.registerGlobalReceiver(TeleportDeleteC2SPacket.ID, (server, player, handler, buf, responseSender) -> {
            String name = buf.readString();
            server.execute(() -> {
                if (player instanceof IEntityDataSaver saver) {
                    PlayerTeleportData.removeTeleportLocation(saver, name, player);
                }
            });
        });
        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, origin, destination) -> TeleportDataSyncS2CPacket.send(player));

        ServerPlayNetworking.registerGlobalReceiver(MasteredAdvancementsS2CPacket.ID, (server, player, handler, buf, sender) -> {});

        ServerTickEvents.END_SERVER_TICK.register(server -> server.getPlayerManager().getPlayerList().forEach(player -> MasteredAdvancementsS2CPacket.send(player, (ServerWorld) player.getWorld())));

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            List<UUID> castingEntities = new ArrayList<>(GraveDigger.CASTING_TICKS.keySet());

            for (UUID uuid : castingEntities) {
                ServerPlayerEntity player = null;

                for (ServerWorld world : server.getWorlds()) {
                    Entity entity = world.getEntity(uuid);
                    if (entity instanceof ServerPlayerEntity) {
                        player = (ServerPlayerEntity) entity;
                        break;
                    }
                }

                if (player == null) {
                    GraveDigger.CASTING_TICKS.remove(uuid);
                    continue;
                }

                int ticks = GraveDigger.CASTING_TICKS.get(uuid) + 1;
                GraveDigger.CASTING_TICKS.put(uuid, ticks);
                Random random = new Random();
                World world = player.getWorld();

                if (ticks == 1) {
                    world.playSound(null, player.getBlockPos(), SoundEvents.ITEM_BOOK_PAGE_TURN, SoundCategory.PLAYERS, 0.8f, 0.7f);
                }
                else if (ticks <= 10) {
                    if (ticks % 2 == 0) {
                        world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_GRASS_STEP, SoundCategory.BLOCKS, 0.3f, 0.4f);
                    }
                    ((ServerWorld) world).spawnParticles(
                        new DustParticleEffect(new Vector3f(0.45f, 0.32f, 0.18f), 0.5f),
                        player.getX() + random.nextDouble() - 0.5,
                        player.getY() + 0.1 + random.nextDouble() * 0.3,
                        player.getZ() + random.nextDouble() - 0.5,
                        7,
                        (random.nextDouble() - 0.5) * 0.1,
                        random.nextDouble() * 0.05,
                        (random.nextDouble() - 0.5) * 0.1,
                        0.05
                    );
                }
                else {
                    world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_GRAVEL_FALL, SoundCategory.BLOCKS, 0.6f, 0.35f);

                    Vec3d pos = player.getPos();
                    player.teleport(pos.x, pos.y - 3, pos.z);

                    world.setBlockState(player.getBlockPos().add(0, 3, 0), Blocks.COARSE_DIRT.getDefaultState());

                    GraveDigger.CASTING_TICKS.remove(uuid);
                }
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            boolean conducted = false;

            Map<Integer, Float> toAdd = new HashMap<>();
            List<Integer> toRemove = new ArrayList<>();

            for (int entityID : conductingEntities.keySet()) {
                DamageSource magic = new DamageSources(Objects.requireNonNull(server).getRegistryManager()).create(DamageTypes.MAGIC);
                Entity entity = server.getOverworld().getEntityById(entityID);
                if (entity != null) {
                    entity.damage(magic, (6.0f * conductingEntities.get(entityID)));
                    if (entity.isOnGround()) {
                        entity.addVelocity(new Vec3d(0, 0.5, 0));
                    }
                }

                if (entity instanceof LivingEntity livingEntity) {
                    for (Entity entity1 : ChainLightning.getConductingEntities(livingEntity)) {
                        toAdd.put(entity1.getId(), conductingEntities.get(entityID) - 0.05f);
                        Map<Integer, Integer> entities = new HashMap<>();
                        entities.put(entityID, entity1.getId());
                        synchronized (conductingEntityPairs) {
                            conductingEntityPairs.put(entities, 5);
                        }
                    }
                }

                ChainLightning.recentlyConductedEntities.add(entity);
                toRemove.add(entityID);

                conducted = true;
            }

            conductingEntities.putAll(toAdd);
            for (int remove : toRemove) {
                conductingEntities.remove(remove);
            }

            synchronized (conductingEntityPairs) {
                Map<Map<Integer, Integer>, Integer> toAddPairs = new HashMap<>();

                for (Map<Integer, Integer> entities : conductingEntityPairs.keySet()) {
                    int ticksRemaining = conductingEntityPairs.get(entities) - 1;

                    int entity1ID = 0;
                    int entity2ID = 0;

                    for (int entityID1 : entities.keySet()) {
                        entity1ID = entityID1;
                        entity2ID = entities.get(entityID1);
                    }

                    Entity entity1 = server.getOverworld().getEntityById(entity1ID);
                    Entity entity2 = server.getOverworld().getEntityById(entity2ID);

                    if (ticksRemaining > 0 && entity1 != null && entity2 != null && entity1.isAlive() && entity2.isAlive()) {
                        toAddPairs.put(entities, ticksRemaining);
                    }
                }

                conductingEntityPairs.clear();
                conductingEntityPairs.putAll(toAddPairs);
            }

            if (!conducted) {
                ChainLightning.recentlyConductedEntities.clear();
            }
        });
    }
}
