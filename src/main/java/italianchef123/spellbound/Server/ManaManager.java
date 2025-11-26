package italianchef123.spellbound.Server;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;

public class ManaManager {
    public static void setMaxMana(PlayerEntity player, int maxMana) {
        if (player instanceof ManaAcessor accessor) {
            System.out.println("[Spellbound] ManaManager.setMaxMana called for " + player.getName().getString() + " to " + maxMana);
            accessor.setMaxMana(maxMana);

            if (player instanceof ServerPlayerEntity serverPlayer) {
                System.out.println("[Spellbound] Sending SyncMaxManaPacket to client");
                SyncMaxManaPacket.send(serverPlayer);
            }
        }
    }

    public static int getMaxMana(PlayerEntity player) {
        if (player instanceof ManaAcessor accessor) {
            return accessor.getMaxMana();
        }
        return 100;
    }

    public static float getMana(PlayerEntity player) {
        if (player instanceof ManaAcessor accessor) {
            return accessor.getMana();
        }
        return 100.0f;
    }

    public static void setMana(PlayerEntity player, float mana) {
        if (player instanceof ManaAcessor accessor) {
            accessor.setMana(mana);

            if (player instanceof ServerPlayerEntity serverPlayer) {
                SyncManaPacket.send(serverPlayer);
            }
        }
    }

    public static void addMana(PlayerEntity player, float amount) {
        setMana(player, getMana(player) + amount);
    }
}
