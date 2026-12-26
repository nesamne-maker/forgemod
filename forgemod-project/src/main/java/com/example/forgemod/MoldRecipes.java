package com.example.forgemod;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

public final class MoldRecipes {
    public record Recipe(Item input, int count, Item output) {}
    private static final Map<Item, Recipe> MAP = new HashMap<>();
    static {
        add(Items.DIRT, 8, ModItems.EARTH_SWORD);
        add(Items.COPPER_INGOT, 2, ModItems.COPPER_SWORD);
        add(Items.IRON_INGOT, 2, ModItems.IRON_SWORD);
        add(Items.GOLD_INGOT, 2, ModItems.GOLD_SWORD);
        add(Items.DIAMOND, 2, ModItems.DIAMOND_SWORD);
        add(ModItems.RAINBOW_GEM, 2, ModItems.RAINBOW_SWORD);
    }
    private static void add(Item in, int count, Item out) { MAP.put(in, new Recipe(in, count, out)); }
    public static Recipe get(Item item) { return MAP.get(item); }
    private MoldRecipes() {}
}
