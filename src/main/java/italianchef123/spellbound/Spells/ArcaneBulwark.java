package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import italianchef123.spellbound.entities.ModEntities;
import italianchef123.spellbound.entities.custom.ArcaneBulwarkEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

public class ArcaneBulwark extends Spell{
    public ArcaneBulwark(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            double maxDistance = 5.0;

            Vec3d start = player.getCameraPosVec(1.0F);
            Vec3d direction = player.getRotationVec(1.0F);
            Vec3d rayEnd = start.add(direction.multiply(maxDistance));

            BlockHitResult hit = player.getWorld().raycast(new RaycastContext(
                start, rayEnd, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, player
            ));

            Vec3d spawnPos;

            if (hit.getType() == HitResult.Type.BLOCK) {
                spawnPos = hit.getPos();
            } else {
                BlockPos.Mutable pos = new BlockPos.Mutable(
                    rayEnd.x,
                    rayEnd.y,
                    rayEnd.z
                );

                while (pos.getY() > player.getWorld().getBottomY() && player.getWorld().getBlockState(pos).isAir()) {
                    pos.move(Direction.DOWN);
                }

                spawnPos = Vec3d.ofCenter(pos).add(0, 0.5, 0);
            }

            ArcaneBulwarkEntity arcaneBulwark = new ArcaneBulwarkEntity(ModEntities.ARCANE_BULWARK, player.getWorld());
            arcaneBulwark.setPos(spawnPos.x, spawnPos.y, spawnPos.z);
            arcaneBulwark.refreshPositionAndAngles(
                spawnPos.x,
                spawnPos.y,
                spawnPos.z,
                player.getYaw(),
                0f
            );
            player.getWorld().spawnEntity(arcaneBulwark);
            player.getWorld().playSound(null, player.getBlockPos(), SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.PLAYERS, 1.0f, 0.7f);

            if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
        }
    }
}
