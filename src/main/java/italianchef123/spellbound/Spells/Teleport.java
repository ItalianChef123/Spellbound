package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import italianchef123.spellbound.screen.TeleportScreen;
import italianchef123.spellbound.screen.WaypointNamingScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;


public class Teleport extends Spell{

    public Teleport(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
        if (player.isSneaking()) {
            addTeleportLocation(player);
            System.out.println("adding location initial");
        } else {
            openTeleportScreen(player);
        }
    }

    private void addTeleportLocation(PlayerEntity player) {
        if (!(player instanceof ServerPlayerEntity serverPlayer)) return;
        if (ManaManager.getMana(player) == 100) {
            MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().setScreen(new WaypointNamingScreen(player, name -> TeleportManager.scheduleTeleport(serverPlayer, player.getPos(), name))));
        }
    }

    private void openTeleportScreen(PlayerEntity player) {
        if (player.getWorld().isClient && ManaManager.getMana(player) >= 50) {
            MinecraftClient client = MinecraftClient.getInstance();
            client.execute(() -> client.setScreen(new TeleportScreen(player)));
        }
    }
}
