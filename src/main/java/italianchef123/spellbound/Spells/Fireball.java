package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import italianchef123.spellbound.entities.custom.ExplosionlessFireball;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public class Fireball extends Spell{
    public Fireball(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            Vec3d spawnPos = player.getEyePos().add(player.getRotationVec(1.0F).multiply(2));
            ExplosionlessFireball fireball = new ExplosionlessFireball(player.getWorld(), player, player.getRotationVec(1.0F).x, player.getRotationVec(1.0F).y, player.getRotationVec(1.0F).z);
            fireball.setPos(spawnPos.x, spawnPos.y, spawnPos.z);
            fireball.setVelocity(player, player.getPitch(), player.getYaw(), 0.0F, 1.5F, 1.0F);
            player.getWorld().spawnEntity(fireball);
            if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
        }
    }
}
