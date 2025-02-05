package italianchef123.spellbound.Potions;

import italianchef123.spellbound.Spellbound;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;

public class InstantManaEffect extends StatusEffect {
    public InstantManaEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0x2834B0);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }

    @Override
    public void applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (entity.getWorld().isClient && entity instanceof PlayerEntity player) {
            Spellbound.manaBarRenderer.setMana(Spellbound.manaBarRenderer.getMana() + 20.0f);
        }
    }
}
