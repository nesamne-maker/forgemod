package com.example.forgemod.client;

import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.util.Identifier;

public class QuestGiverRenderer extends BipedEntityRenderer<QuestGiverEntity, BipedEntityModel<QuestGiverEntity>> {
    public QuestGiverRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER)), 0.5f);
    }
    @Override
    public Identifier getTexture(QuestGiverEntity entity) {
        return Identifier.ofVanilla("textures/entity/player/wide/steve.png");
    }
}
