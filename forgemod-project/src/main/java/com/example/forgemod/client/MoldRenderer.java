package com.example.forgemod.client;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

public class MoldRenderer implements BlockEntityRenderer<MoldBlockEntity> {
    private final ItemRenderer itemRenderer;

    public MoldRenderer(BlockEntityRendererFactory.Context ctx) { this.itemRenderer = ctx.getItemRenderer(); }

    @Override
    public void render(MoldBlockEntity be, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vcp, int light, int overlay) {
        World world = be.getWorld();
        if (world == null || be.getProgress() < 0 || be.getProgress() >= MoldBlockEntity.DURATION) return;
        float t = be.getProgress() + tickDelta;
        float p = Math.min(t / MoldBlockEntity.DURATION, 1f);
        int lightAbove = WorldRenderer.getLightmapCoordinates(world, be.getPos().up());
        matrices.push();
        matrices.translate(0.5, 0.65 + p * 0.5, 0.5);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(t * 12f));
        float scale = 0.6f + p * 0.6f;
        matrices.scale(scale, scale, scale);
        itemRenderer.renderItem(be.getDisplayStack(), ModelTransformationMode.GROUND,
            lightAbove, OverlayTexture.DEFAULT_UV, matrices, vcp, world, 0);
        matrices.pop();
    }
}
