package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireballEntity;

public class Fireball extends Spell{
    public Fireball(int manaCost, String name) {
        super(manaCost, name);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            FireballEntity fireball = new FireballEntity(player.getWorld(), player, player.getRotationVec(1.0F).x, player.getRotationVec(1.0F).y, player.getRotationVec(1.0F).z, 1);
            fireball.setPos(player.getX(), player.getY(), player.getZ());
            player.getWorld().spawnEntity(fireball);
            ManaManager.addMana(player, -manaCost);
        }
    }
}
