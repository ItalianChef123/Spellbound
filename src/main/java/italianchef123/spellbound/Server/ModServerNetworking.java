package italianchef123.spellbound.Server;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.Items.Wand;
import italianchef123.spellbound.util.IEntityDataSaver;
import italianchef123.spellbound.util.PlayerTeleportData;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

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
    }
}
