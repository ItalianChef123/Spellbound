package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.util.math.Vec3d;

public class Fireball extends Spell{
    public Fireball(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            Vec3d spawnPos = player.getEyePos().add(player.getRotationVec(1.0F).multiply(2));
            FireballEntity fireball = new FireballEntity(player.getWorld(), player, player.getRotationVec(1.0F).x, player.getRotationVec(1.0F).y, player.getRotationVec(1.0F).z, 3);
            fireball.setPos(spawnPos.x, spawnPos.y, spawnPos.z);
            player.getWorld().spawnEntity(fireball);
            ManaManager.addMana(player, -manaCost);
        }
    }
}
