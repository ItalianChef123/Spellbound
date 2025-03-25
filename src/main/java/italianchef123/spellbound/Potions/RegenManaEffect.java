package italianchef123.spellbound.Potions;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class RegenManaEffect extends StatusEffect {
    public RegenManaEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0x4287F5);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
        if (entity instanceof PlayerEntity) {
            ManaManager.addMana((PlayerEntity) entity, (float) ((amplifier+1) * 0.05));
        }

        return super.applyUpdateEffect(world, entity, amplifier);
    }
}
