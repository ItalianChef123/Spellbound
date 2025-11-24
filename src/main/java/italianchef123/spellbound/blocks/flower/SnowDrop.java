package italianchef123.spellbound.blocks.flower;

import italianchef123.spellbound.Items.ModItems;
import italianchef123.spellbound.Potions.ModStatusEffects;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class SnowDrop extends ModFlower {
    public SnowDrop(Settings settings) {
        super(ModStatusEffects.manaRegenerationEffect, 5, settings);
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isOf(Blocks.SNOW_BLOCK) ||
                floor.isOf(Blocks.GRASS_BLOCK);
    }


    public Item getEssence() {
        return ModItems.FROST_ESSENCE;
    }
}

