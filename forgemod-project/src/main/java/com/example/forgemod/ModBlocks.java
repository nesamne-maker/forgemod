package com.example.forgemod;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public final class ModBlocks {
    public static final Block RAINBOW_ORE = register("rainbow_ore",
        new ExperienceDroppingBlock(UniformIntProvider.create(4, 8), AbstractBlock.Settings.copy(Blocks.DIAMOND_ORE)));
    public static final Block MOLD = register("mold_block",
        new MoldBlock(AbstractBlock.Settings.copy(Blocks.DIRT).nonOpaque()));

    private static Block register(String id, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(ForgeMod.MOD_ID, id), block);
    }
    public static void register() {}
}
