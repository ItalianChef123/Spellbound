package italianchef123.spellbound.Spells;

import net.minecraft.entity.player.PlayerEntity;

public class Spell {
    int manaCost;
    public String name;
    public Spell(int manaCost, String name) {
        this.manaCost = manaCost;
        this.name = name;
    }

    public void cast(PlayerEntity player) {}
}
