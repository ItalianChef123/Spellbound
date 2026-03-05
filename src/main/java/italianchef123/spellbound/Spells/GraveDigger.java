package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GraveDigger extends Spell {
    public static final Map<UUID, Integer> CASTING_TICKS = new HashMap<>();

    public GraveDigger(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    private EntityHitResult getEntityLookingAt(PlayerEntity player) {
        Vec3d start = player.getCameraPosVec(1.0F);
        Vec3d direction = player.getRotationVec(1.0F).multiply(15);
        Vec3d end = start.add(direction);

        return ProjectileUtil.raycast(
            player, start, end,
            new Box(start, end),
            entity -> !entity.isSpectator() && entity.isAlive(),
            (double) 15 * (double) 15
        );
    }


    @Override
    public void cast(PlayerEntity player) {
        EntityHitResult hitResult = getEntityLookingAt(player);
        if (hitResult != null && hitResult.getEntity() instanceof PlayerEntity) {
            CASTING_TICKS.put(hitResult.getEntity().getUuid(), 0);
            if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
        }
    }
}
