package italianchef123.spellbound.blocks.flower;

import net.minecraft.block.FlowerBlock;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.Item;

public class ModFlower extends FlowerBlock {
    public ModFlower(StatusEffect suspiciousStewEffect, int effectDuration, Settings settings) {
        super(suspiciousStewEffect, effectDuration, settings);
    }
    public Item getEssence() {
        return null;
    }
}
