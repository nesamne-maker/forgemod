package com.example.forgemod;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModEntities {
    public static final EntityType<QuestGiverEntity> QUEST_GIVER = Registry.register(
        Registries.ENTITY_TYPE, Identifier.of(ForgeMod.MOD_ID, "quest_giver"),
        EntityType.Builder.create(QuestGiverEntity::new, SpawnGroup.CREATURE)
            .dimensions(0.6f, 1.95f).build("quest_giver"));

    public static void register() {
        FabricDefaultAttributeRegistry.register(QUEST_GIVER, QuestGiverEntity.createNpcAttributes());
    }
}
