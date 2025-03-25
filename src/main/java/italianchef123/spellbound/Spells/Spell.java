package italianchef123.spellbound.Spells;


import net.minecraft.entity.player.PlayerEntity;

public class Spell {

    int manaCost;
    public String name;
    public Integer powerLevel;
    public Spell(int manaCost, String name, Integer powerLevel) {
        this.manaCost = manaCost;
        this.name = name;
        this.powerLevel = powerLevel;
    }

    public void cast(PlayerEntity player) {}
}
