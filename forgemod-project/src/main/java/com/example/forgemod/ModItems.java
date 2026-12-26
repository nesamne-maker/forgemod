package com.example.forgemod;

import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item RAINBOW_GEM = register("rainbow_gem", new Item(new Item.Settings()));
    public static final Item RAINBOW_ORE = register("rainbow_ore", new BlockItem(ModBlocks.RAINBOW_ORE, new Item.Settings()));

    public static final Item EARTH_SWORD   = sword("earth_sword",   ToolMaterials.WOOD,      AbilitySword.Ability.EARTH);
    public static final Item COPPER_SWORD  = sword("copper_sword",  ToolMaterials.STONE,     AbilitySword.Ability.COPPER);
    public static final Item IRON_SWORD    = sword("iron_sword",    ToolMaterials.IRON,      AbilitySword.Ability.IRON);
    public static final Item GOLD_SWORD    = sword("gold_sword",    ToolMaterials.GOLD,      AbilitySword.Ability.GOLD);
    public static final Item DIAMOND_SWORD = sword("diamond_sword", ToolMaterials.DIAMOND,   AbilitySword.Ability.DIAMOND);
    public static final Item RAINBOW_SWORD = sword("rainbow_sword", ToolMaterials.NETHERITE, AbilitySword.Ability.RAINBOW);

    public static final Item QUEST_GIVER_SPAWN_EGG = register("quest_giver_spawn_egg",
        new SpawnEggItem(ModEntities.QUEST_GIVER, 0x8B5A2B, 0xFFD700, new Item.Settings()));

    private static Item sword(String id, ToolMaterial material, AbilitySword.Ability ability) {
        return register(id, new AbilitySword(material, ability, new Item.Settings()
            .attributeModifiers(SwordItem.createAttributeModifiers(material, 3, -2.4f))));
    }
    private static Item register(String id, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(ForgeMod.MOD_ID, id), item);
    }
    public static void register() {}
}
