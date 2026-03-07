package italianchef123.spellbound.entities.custom;

import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ExplosionlessFireball extends FireballEntity {
    public ExplosionlessFireball(EntityType<? extends FireballEntity> type, World world) {
        super(type, world);
    }

    public ExplosionlessFireball(World world, LivingEntity owner, double directionX, double directionY, double directionZ) {
        super(world, owner, directionX, directionY, directionZ, 0);
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);

        if (!this.getWorld().isClient) {
            BlockPos pos = BlockPos.ofFloored(hitResult.getPos());

            if (this.getWorld().getBlockState(pos).isAir()) {
                this.getWorld().setBlockState(pos, Blocks.FIRE.getDefaultState());
            }

            for (BlockPos offsetPos : BlockPos.iterateOutwards(pos, 3, 3, 3)) {
                if (this.getWorld().getBlockState(offsetPos).isAir() && this.random.nextFloat() < 0.3f) {
                    this.getWorld().setBlockState(offsetPos, Blocks.FIRE.getDefaultState());
                }
            }

            this.discard();
        }
    }
}
