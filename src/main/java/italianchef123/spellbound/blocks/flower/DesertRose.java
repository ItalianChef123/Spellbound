package italianchef123.spellbound.blocks.flower;

import italianchef123.spellbound.Potions.ModStatusEffects;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class DesertRose extends FlowerBlock {
    public DesertRose(Settings settings) {
        super(ModStatusEffects.manaRegenerationEffect, 5, settings);
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isOf(Blocks.SAND) ||
            floor.isOf(Blocks.RED_SAND) ||
            floor.isOf(Blocks.GRASS_BLOCK) ||
            floor.isOf(Blocks.DIRT);
    }
}
