package com.example.forgemod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.BlockRenderLayer;

public class ForgeModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MOLD, RenderLayer.getCutout());
        BlockEntityRendererFactories.register(ModBlockEntities.MOLD, MoldRenderer::new);
        EntityRendererRegistry.register(ModEntities.QUEST_GIVER, QuestGiverRenderer::new);
    }
}
