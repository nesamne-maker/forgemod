package com.example.forgemod;

import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModBlockEntities {
    public static final BlockEntityType<MoldBlockEntity> MOLD = Registry.register(
        Registries.BLOCK_ENTITY_TYPE, Identifier.of(ForgeMod.MOD_ID, "mold"),
        BlockEntityType.Builder.create(MoldBlockEntity::new, ModBlocks.MOLD).build());
    public static void register() {}
}
