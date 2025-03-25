package italianchef123.spellbound.Spells;

import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.EnumSet;

public class GraveDigger extends Spell {
    public GraveDigger(int manaCost, String name, Integer powerLevel) {
        super(manaCost, name, powerLevel);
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
            Vec3d pos = hitResult.getEntity().getPos();
            if (hitResult.getEntity().getWorld() instanceof ServerWorld serverWorld) {
                hitResult.getEntity().teleport(serverWorld, pos.x, pos.y - 3, pos.z, EnumSet.noneOf(PositionFlag.class), 0.0f, 0.0f, false);
            }
            player.getWorld().setBlockState(hitResult.getEntity().getBlockPos().add(0, 3, 0), Blocks.COARSE_DIRT.getDefaultState());
        }
    }
}
