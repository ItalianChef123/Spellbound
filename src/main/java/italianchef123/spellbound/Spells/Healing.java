package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.player.PlayerEntity;

public class Healing extends Spell{
    public Healing(int manaCost, String name) {
        super(manaCost, name, 1);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            player.setHealth(player.getHealth() + 5);
            ManaManager.addMana(player, -manaCost);
        }
    }
}
