package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.player.PlayerEntity;

public class Healing extends Spell{
    public Healing(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            player.setHealth(player.getHealth() + 5);
            if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
        }
    }
}
