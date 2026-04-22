package italianchef123.spellbound.Spells;

import net.minecraft.entity.player.PlayerEntity;

public class Spell {
    public int manaCost;
    public String id;
    public String name;
    public Integer powerLevel;
    public Spell(int manaCost, String id, String name, Integer powerLevel) {
        this.manaCost = manaCost;
        this.id = id;
        this.name = name;
        this.powerLevel = powerLevel;
    }

    public void cast(PlayerEntity player) {}
}
