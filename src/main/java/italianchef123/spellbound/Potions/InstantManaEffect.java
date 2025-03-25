package italianchef123.spellbound.Potions;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.InstantStatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.jetbrains.annotations.Nullable;

public class InstantManaEffect extends InstantStatusEffect {
    public InstantManaEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0x2834B0);
    }

    @Override
    public void applyInstantEffect(ServerWorld world, @Nullable Entity source, @Nullable Entity attacker, LivingEntity target, int amplifier, double proximity) {
        if (target instanceof PlayerEntity player) {
            ManaManager.addMana(player, (amplifier + 1) * 15);
        }
    }

    @Override
    public boolean isInstant() {
        return super.isInstant();
    }
}
