package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;

public class SwiftStep extends Spell{
    public SwiftStep(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 2));
            if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
        }
    }
}
