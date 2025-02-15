package italianchef123.spellbound.Spells;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;

public class SwiftStep extends Spell{
    public SwiftStep(int manaCost, String name) {
        super(manaCost, name);
    }

    @Override
    public void cast(PlayerEntity player) {
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 2));
    }
}
