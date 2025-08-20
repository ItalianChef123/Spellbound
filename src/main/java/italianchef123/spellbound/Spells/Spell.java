package italianchef123.spellbound.Spells;

import net.minecraft.entity.player.PlayerEntity;

public class Spell {
    int manaCost;
    public String id;
    public Integer powerLevel;
    public Spell(int manaCost, String id, Integer powerLevel) {
        this.manaCost = manaCost;
        this.id = id;
        this.powerLevel = powerLevel;
    }

    public void cast(PlayerEntity player) {}
}
