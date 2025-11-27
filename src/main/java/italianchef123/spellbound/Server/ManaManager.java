package italianchef123.spellbound.Server;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;


public class ManaManager {
    public static void setManaRegen(PlayerEntity player, int manaRegenAmount, int manaRegenFrequency) {
        if (player instanceof ManaAccessor accessor) {
            accessor.setManaRegen(manaRegenAmount, manaRegenFrequency);

            if (player instanceof ServerPlayerEntity serverPlayer) {
                SyncManaRegenPacket.send(serverPlayer);
            }
        }
    }

    public static IntList getManaRegen(PlayerEntity player) {
        if (player instanceof ManaAccessor accessor) {
            return accessor.getManaRegen();
        }
        return new IntArrayList(new int[]{1, 5});
    }

    public static void setMaxMana(PlayerEntity player, int maxMana) {
        if (player instanceof ManaAccessor accessor) {
            accessor.setMaxMana(maxMana);

            if (player instanceof ServerPlayerEntity serverPlayer) {
                SyncMaxManaPacket.send(serverPlayer);
            }
        }
    }

    public static int getMaxMana(PlayerEntity player) {
        if (player instanceof ManaAccessor accessor) {
            return accessor.getMaxMana();
        }
        return 100;
    }

    public static float getMana(PlayerEntity player) {
        if (player instanceof ManaAccessor accessor) {
            return accessor.getMana();
        }
        return 100.0f;
    }

    public static void setMana(PlayerEntity player, float mana) {
        if (player instanceof ManaAccessor accessor) {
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
