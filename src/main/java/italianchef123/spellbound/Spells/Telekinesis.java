package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import italianchef123.spellbound.Server.SpellboundTickHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Telekinesis extends Spell {
    public Telekinesis(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        HitResult raycastResult = player.raycast(5.0d, 1.0F, false);

        if (raycastResult.getType() == HitResult.Type.BLOCK) {
            BlockPos blockPos = BlockPos.ofFloored(raycastResult.getPos());
            BlockState block = player.getWorld().getBlockState(blockPos);

            if (!block.isAir() && !block.getBlock().equals(Blocks.BEDROCK) && !block.isTransparent(player.getWorld(), blockPos) && !block.getBlock().equals(Blocks.SPAWNER)) {
                float hardness = block.getHardness(player.getWorld(), blockPos);

                if (hardness >= 0 && ManaManager.getMana(player) >= 1 + hardness * 5) {
                    FallingBlockEntity throwableBlock = FallingBlockEntity.spawnFromBlock(player.getWorld(), blockPos, block);
                    throwableBlock.setHurtEntities(hardness * 2, (int) (hardness * 2));
                    throwableBlock.addVelocity(0, 0.1, 0);

                    Vec3d launchDirection = player.getRotationVec(1.0F).normalize().multiply(1);
                    SpellboundTickHandler.telekinesisBlocks.put(throwableBlock, new SpellboundTickHandler.TelekinesisEntry(7, launchDirection));

                    ManaManager.addMana(player, -(hardness * 5));
                    if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
                }
            }
        }
    }
}
