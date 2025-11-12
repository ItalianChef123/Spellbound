package italianchef123.spellbound.blocks;

import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.blocks.flower.DesertRose;
import italianchef123.spellbound.blocks.flower.MarshMarigold;
import italianchef123.spellbound.blocks.flower.SnowDrop;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import javax.xml.namespace.QName;


public class ModBlocks {
    public static Block register(Block block, String name, boolean shouldRegisterItem) {
        Identifier id = Identifier.of(Spellbound.MOD_ID, name);


        if (shouldRegisterItem) {
            BlockItem blockItem = new BlockItem(block, new Item.Settings());
            Registry.register(Registries.ITEM, id, blockItem);
        }
        return Registry.register(Registries.BLOCK, id, block);
    }

    public static void initialize() {}
    public static final Block MAGIC_WORKBENCH = register(
            new MagicWorkbenchBlock(FabricBlockSettings.create().sounds(BlockSoundGroup.WOOD).luminance(9).hardness(25).requiresTool()),
            "magic_workbench",
            true
    );

    public static final Block GREENHOUSE = register(
        new GreenhouseBlock(FabricBlockSettings.create().sounds(BlockSoundGroup.GLASS).luminance(9).hardness(25).requiresTool()),
        "greenhouse",
        true
    );

    public static final Block DESERT_ROSE = register(
        new DesertRose(FabricBlockSettings.copyOf(Blocks.ALLIUM).nonOpaque().noCollision()), "desert_rose", true
    );
    public static final Block POTTED_DESERT_ROSE = register(new FlowerPotBlock(DESERT_ROSE, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()),
        "potted_desert_rose", false);


    public static final Block SNOW_DROP = register(
            new SnowDrop(FabricBlockSettings.copyOf(Blocks.ALLIUM).nonOpaque().noCollision()), "snow_drop", true
    );
    public static final Block POTTED_SNOW_DROP = register(new FlowerPotBlock(SNOW_DROP, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()),
    "potted_snow_rose", false);


    public static final Block MARSH_MARIGOLD = register(
            new MarshMarigold(FabricBlockSettings.copyOf(Blocks.ALLIUM).nonOpaque().noCollision()), "marsh_marigold", true
    );
    public static final Block POTTED_MARSH_MARIGOLD = register( new FlowerPotBlock(MARSH_MARIGOLD, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()),
            "potted_marsh_marigold", false);
}
