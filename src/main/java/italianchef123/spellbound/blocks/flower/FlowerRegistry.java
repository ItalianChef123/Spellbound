package italianchef123.spellbound.blocks.flower;

import net.minecraft.block.Block;
import net.minecraft.item.Item;

import java.util.HashMap;
import java.util.Map;

public class FlowerRegistry {
    public static Map<Block, Item> FLOWER_TO_ESSENCE = new HashMap<>();

    public static void register(Block flower, Item essence) {
        FLOWER_TO_ESSENCE.put(flower, essence);
    }

    public static Item get(Block flowerBlock) {
        return FLOWER_TO_ESSENCE.get(flowerBlock);
    }

    public static Map<Block, Item> getAllFlowers() {
        return FLOWER_TO_ESSENCE;
    }
}
