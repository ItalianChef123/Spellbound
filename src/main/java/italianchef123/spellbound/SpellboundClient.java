package italianchef123.spellbound;

import italianchef123.spellbound.Server.*;
import italianchef123.spellbound.blocks.ModBlocks;
import italianchef123.spellbound.screen.screenhandlers.ModScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;

@Environment(EnvType.CLIENT)
public class SpellboundClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModClientNetworking.initialise();

        ModScreenHandlers.registerScreenHandlers();

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.DESERT_ROSE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_DESERT_ROSE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.SNOW_DROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_SNOW_DROP, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MARSH_MARIGOLD, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_MARSH_MARIGOLD, RenderLayer.getCutout());
    }
}
