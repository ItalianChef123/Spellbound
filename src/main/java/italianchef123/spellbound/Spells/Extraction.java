package italianchef123.spellbound.Spells;

import italianchef123.spellbound.Server.ManaManager;
import italianchef123.spellbound.blocks.flower.FlowerRegistry;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;

public class Extraction extends Spell {
    public Extraction(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (manaCost <= ManaManager.getMana(player)) {
            HitResult hitResult = player.raycast(5.0d, 1.0f, false);

            if (hitResult.getType() == HitResult.Type.BLOCK) {
                BlockPos blockPos = BlockPos.ofFloored(hitResult.getPos());
                BlockState blockState = player.getWorld().getBlockState(blockPos);
                Item essence = FlowerRegistry.get(blockState.getBlock());
                if (!(essence == null)) {
                    player.giveItemStack(new ItemStack(essence));
                    player.getWorld().setBlockState(blockPos, Blocks.AIR.getDefaultState());
                    if (!player.isCreative()) ManaManager.addMana(player, -manaCost);
                }
            }
        }
    }
}
