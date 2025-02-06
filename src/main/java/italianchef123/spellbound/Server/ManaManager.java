package italianchef123.spellbound.Server;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;

public class ManaManager {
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
